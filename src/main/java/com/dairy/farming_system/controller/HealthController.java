package com.dairy.farming_system.controller;

import com.dairy.farming_system.entity.HealthRecord;
import com.dairy.farming_system.entity.Cow;
import com.dairy.farming_system.service.CowService;
import com.dairy.farming_system.service.HealthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/health")
public class HealthController {

    @Autowired
    private HealthService healthService;

    @Autowired
    private CowService cowService;

    @GetMapping("/records")
    public String showHealthRecords(Model model,
                                  @RequestParam(value = "cowId", required = false) Long cowId,
                                  @RequestParam(value = "status", required = false) String status,
                                  @RequestParam(value = "date", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        try {
            List<HealthRecord> records;
            if (cowId != null) {
                records = healthService.getHealthRecordsByCow(cowId);
            } else if (status != null && !status.isEmpty()) {
                records = healthService.getHealthRecordsByStatus(status);
            } else if (date != null) {
                records = healthService.getHealthRecordsByDate(date);
            } else {
                records = healthService.getRecentHealthRecords();
            }
            
            model.addAttribute("records", records != null ? records : List.of());
            model.addAttribute("cows", cowService.getAllCows());
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            model.addAttribute("selectedCowId", cowId);
            model.addAttribute("selectedStatus", status);
            model.addAttribute("selectedDate", date);
            model.addAttribute("title", "Health Records");
            return "health/records";
            
        } catch (Exception e) {
            model.addAttribute("error", "Error loading health records: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    @GetMapping("/add")
    public String showAddForm(Model model,
                            @RequestParam(value = "cowId", required = false) Long cowId) {
        try {
            HealthRecord healthRecord = new HealthRecord();
            healthRecord.setDate(LocalDate.now());
            healthRecord.setStatus(HealthRecord.HealthStatus.HEALTHY);
            
            // If cowId is provided, set the cow object
            if (cowId != null) {
                Optional<Cow> cow = cowService.getCowById(cowId);
                if (cow.isPresent()) {
                    healthRecord.setCow(cow.get());
                }
            }
            
            model.addAttribute("healthRecord", healthRecord);
            populateFormModel(model, "Add Health Record");
            return "health/form";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading form: " + e.getMessage());
            return "redirect:/health/records";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Optional<HealthRecord> healthRecord = healthService.getHealthRecordById(id);
            if (healthRecord.isPresent()) {
                model.addAttribute("healthRecord", healthRecord.get());
                populateFormModel(model, "Edit Health Record");
                return "health/form";
            } else {
                return "redirect:/health/records?error=Health record not found with ID: " + id;
            }
        } catch (Exception e) {
            return "redirect:/health/records?error=" + e.getMessage();
        }
    }

    @PostMapping("/save")
    public String saveHealthRecord(@Valid @ModelAttribute HealthRecord healthRecord,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        try {
            if (result.hasErrors()) {
                populateFormModel(model, healthRecord.getId() != null ? "Edit Health Record" : "Add Health Record");
                return "health/form";
            }

            // Validate required fields
            if (healthRecord.getCow() == null || healthRecord.getCow().getId() == null) {
                result.rejectValue("cow", "error.healthRecord", "Cow is required");
                populateFormModel(model, healthRecord.getId() != null ? "Edit Health Record" : "Add Health Record");
                return "health/form";
            }

            if (healthRecord.getDate() == null) {
                result.rejectValue("date", "error.healthRecord", "Date is required");
                populateFormModel(model, healthRecord.getId() != null ? "Edit Health Record" : "Add Health Record");
                return "health/form";
            }

            if (healthRecord.getStatus() == null) {
                result.rejectValue("status", "error.healthRecord", "Status is required");
                populateFormModel(model, healthRecord.getId() != null ? "Edit Health Record" : "Add Health Record");
                return "health/form";
            }

            // Validate cow exists
            Optional<Cow> cow = cowService.getCowById(healthRecord.getCow().getId());
            if (cow.isEmpty()) {
                result.rejectValue("cow", "error.healthRecord", "Selected cow does not exist");
                populateFormModel(model, healthRecord.getId() != null ? "Edit Health Record" : "Add Health Record");
                return "health/form";
            }

            healthRecord.setCow(cow.get());
            HealthRecord savedRecord = healthService.saveHealthRecord(healthRecord);
            
            String successMessage = healthRecord.getId() != null ? 
                "Health record updated successfully!" : 
                "Health record added successfully for " + cow.get().getName();
            
            redirectAttributes.addFlashAttribute("success", successMessage);
            return "redirect:/health/records";
            
        } catch (Exception e) {
            model.addAttribute("error", "Error saving health record: " + e.getMessage());
            populateFormModel(model, healthRecord.getId() != null ? "Edit Health Record" : "Add Health Record");
            return "health/form";
        }
    }

    @GetMapping("/view/{id}")
    public String viewHealthRecord(@PathVariable Long id, Model model) {
        try {
            Optional<HealthRecord> healthRecord = healthService.getHealthRecordById(id);
            if (healthRecord.isPresent()) {
                model.addAttribute("record", healthRecord.get());
                model.addAttribute("title", "Health Record Details");
                return "health/view";
            } else {
                return "redirect:/health/records?error=Health record not found with ID: " + id;
            }
        } catch (Exception e) {
            return "redirect:/health/records?error=" + e.getMessage();
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteHealthRecord(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            if (id == null) {
                redirectAttributes.addFlashAttribute("error", "Invalid health record ID");
                return "redirect:/health/records";
            }
            
            Optional<HealthRecord> healthRecord = healthService.getHealthRecordById(id);
            if (healthRecord.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Health record not found with ID: " + id);
                return "redirect:/health/records";
            }
            
            healthService.deleteHealthRecord(id);
            redirectAttributes.addFlashAttribute("success", "Health record deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting health record: " + e.getMessage());
        }
        return "redirect:/health/records";
    }

    @PostMapping("/mark-recovered/{id}")
    public String markAsRecovered(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            if (id == null) {
                redirectAttributes.addFlashAttribute("error", "Invalid health record ID");
                return "redirect:/health/records";
            }
            
            Optional<HealthRecord> healthRecord = healthService.getHealthRecordById(id);
            if (healthRecord.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Health record not found with ID: " + id);
                return "redirect:/health/records";
            }
            
            HealthRecord record = healthRecord.get();
            record.markAsRecovered();
            healthService.saveHealthRecord(record);
            
            redirectAttributes.addFlashAttribute("success", 
                record.getCow().getName() + " marked as recovered!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error marking as recovered: " + e.getMessage());
        }
        return "redirect:/health/records";
    }

    @GetMapping("/sick-cows")
    public String showSickCows(Model model) {
        try {
            List<HealthRecord> sickRecords = healthService.getHealthRecordsByStatus("SICK");
            model.addAttribute("records", sickRecords != null ? sickRecords : List.of());
            model.addAttribute("title", "Sick Cows");
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            return "health/records";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading sick cows: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    @GetMapping("/under-treatment")
    public String showCowsUnderTreatment(Model model) {
        try {
            List<HealthRecord> treatmentRecords = healthService.getHealthRecordsByStatus("UNDER_TREATMENT");
            model.addAttribute("records", treatmentRecords != null ? treatmentRecords : List.of());
            model.addAttribute("title", "Cows Under Treatment");
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            return "health/records";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading cows under treatment: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    @GetMapping("/critical-cows")
    public String showCriticalCows(Model model) {
        try {
            List<HealthRecord> criticalRecords = healthService.getHealthRecordsByStatus("CRITICAL");
            model.addAttribute("records", criticalRecords != null ? criticalRecords : List.of());
            model.addAttribute("title", "Critical Condition Cows");
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            return "health/records";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading critical cows: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    @GetMapping("/quarantined")
    public String showQuarantinedCows(Model model) {
        try {
            List<HealthRecord> quarantinedRecords = healthService.getHealthRecordsByStatus("QUARANTINED");
            model.addAttribute("records", quarantinedRecords != null ? quarantinedRecords : List.of());
            model.addAttribute("title", "Quarantined Cows");
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            return "health/records";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading quarantined cows: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    @GetMapping("/checkup-due")
    public String showCheckupDue(Model model) {
        try {
            List<HealthRecord> allRecords = healthService.getAllHealthRecords();
            List<HealthRecord> checkupDue = allRecords.stream()
                .filter(record -> record.isCheckupDue())
                .toList();
            
            model.addAttribute("records", checkupDue);
            model.addAttribute("title", "Checkup Due");
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            return "health/records";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading checkup due records: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    @GetMapping("/recent")
    public String showRecentHealthRecords(Model model) {
        try {
            List<HealthRecord> recentRecords = healthService.getRecentHealthRecords();
            model.addAttribute("records", recentRecords != null ? recentRecords : List.of());
            model.addAttribute("title", "Recent Health Records");
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            return "health/records";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading recent health records: " + e.getMessage());
            model.addAttribute("records", List.of());
            return "health/records";
        }
    }

    // Helper method to populate form model
    private void populateFormModel(Model model, String title) {
        try {
            model.addAttribute("cows", cowService.getAllCows());
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            model.addAttribute("commonConditions", getCommonConditions());
            model.addAttribute("title", title);
            model.addAttribute("today", LocalDate.now());
        } catch (Exception e) {
            model.addAttribute("cows", List.of());
            model.addAttribute("healthStatuses", HealthRecord.HealthStatus.values());
            model.addAttribute("commonConditions", getCommonConditions());
            model.addAttribute("title", title);
            model.addAttribute("today", LocalDate.now());
        }
    }

    // Helper method for common health conditions
    private List<String> getCommonConditions() {
        return List.of(
            "Mastitis",
            "Foot Rot",
            "Milk Fever",
            "Ketosis",
            "Digestive Issues",
            "Respiratory Infection",
            "Injury",
            "Parasites",
            "Vaccination",
            "Routine Checkup",
            "Other"
        );
    }
}