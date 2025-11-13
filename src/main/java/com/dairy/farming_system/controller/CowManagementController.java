package com.dairy.farming_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.*;

@Controller
@RequestMapping("/cows")
public class CowManagementController {

    // Remove this if you have a separate service, or keep for demo
    // @Autowired
    // private CowService cowService;

    @GetMapping("/manage")
    public String manageCows(Model model) {
        // Sample cow data - Added earTagNumber to match your screenshot
        List<Cow> cows = Arrays.asList(
            new Cow(1L, "C001", "Bella", "Holstein", 4, "Active", "2020-03-15"),
            new Cow(2L, "C002", "Daisy", "Jersey", 3, "Breeding", "2021-05-20"),
            new Cow(3L, "C003", "Molly", "Guernsey", 5, "Active", "2019-11-10")
        );
        model.addAttribute("cows", cows);
        return "cows/manage-cows";
    }

    // ADD COW METHODS
    @GetMapping("/add")
    public String showAddCowForm(Model model) {
        model.addAttribute("cow", new Cow());
        return "cows/add-cow";
    }

    @PostMapping("/save")
    public String saveCow(@ModelAttribute Cow cow, RedirectAttributes redirectAttributes) {
        try {
            // In real application, save to database:
            // cowService.saveCow(cow);
            
            // For demo, just show success message
            redirectAttributes.addFlashAttribute("successMessage", "Cow added successfully!");
            System.out.println("✅ Cow saved: " + cow.getName());
            return "redirect:/cows/manage";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error adding cow: " + e.getMessage());
            return "redirect:/cows/add";
        }
    }

    // VIEW COW METHOD
    @GetMapping("/view/{id}")
    public String viewCow(@PathVariable Long id, Model model) {
        try {
            // In real application, get from database:
            // Cow cow = cowService.getCowById(id);
            
            // For demo, create sample cow
            Cow cow = getSampleCowById(id);
            if (cow != null) {
                model.addAttribute("cow", cow);
                return "cows/view-cow";
            } else {
                return "redirect:/cows/manage?error=Cow not found";
            }
        } catch (Exception e) {
            return "redirect:/cows/manage?error=Cow not found";
        }
    }

    // EDIT COW METHODS
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            // In real application, get from database:
            // Cow cow = cowService.getCowById(id);
            
            // For demo, create sample cow
            Cow cow = getSampleCowById(id);
            if (cow != null) {
                model.addAttribute("cow", cow);
                return "cows/edit-cow";
            } else {
                return "redirect:/cows/manage?error=Cow not found";
            }
        } catch (Exception e) {
            return "redirect:/cows/manage?error=Cow not found";
        }
    }

    @PostMapping("/update")
    public String updateCow(@ModelAttribute Cow cow, RedirectAttributes redirectAttributes) {
        try {
            // In real application, update in database:
            // cowService.updateCow(cow);
            
            redirectAttributes.addFlashAttribute("successMessage", "Cow updated successfully!");
            System.out.println("✅ Cow updated: " + cow.getName());
            return "redirect:/cows/manage";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating cow: " + e.getMessage());
            return "redirect:/cows/edit/" + cow.getId();
        }
    }

    // DELETE COW METHOD
    @GetMapping("/delete/{id}")
    public String deleteCow(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            // In real application, delete from database:
            // cowService.deleteCow(id);
            
            redirectAttributes.addFlashAttribute("successMessage", "Cow deleted successfully!");
            System.out.println("🗑️ Cow deleted with ID: " + id);
            return "redirect:/cows/manage";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting cow: " + e.getMessage());
            return "redirect:/cows/manage";
        }
    }

    // EXISTING METHODS (keep these)
    @GetMapping("/milk-production")
    public String milkProduction(Model model) {
        // Sample milk production data
        List<MilkProduction> milkData = Arrays.asList(
            new MilkProduction("Bella", "2024-01-15", 25.5, "Morning"),
            new MilkProduction("Daisy", "2024-01-15", 18.2, "Morning"),
            new MilkProduction("Bella", "2024-01-14", 24.8, "Evening"),
            new MilkProduction("Daisy", "2024-01-14", 17.9, "Evening")
        );
        model.addAttribute("milkData", milkData);
        model.addAttribute("totalProduction", milkData.stream().mapToDouble(MilkProduction::getQuantity).sum());
        return "cows/milk-production";
    }

    @GetMapping("/health-records")
    public String healthRecords(Model model) {
        // Sample health records
        List<HealthRecord> healthRecords = Arrays.asList(
            new HealthRecord("Bella", "2024-01-10", "Routine Checkup", "Healthy", "Dr. Smith"),
            new HealthRecord("Daisy", "2024-01-12", "Vaccination", "Vaccinated - Rabies", "Dr. Johnson"),
            new HealthRecord("Molly", "2024-01-08", "Treatment", "Antibiotics for infection", "Dr. Wilson")
        );
        model.addAttribute("healthRecords", healthRecords);
        return "cows/health-records";
    }

    @GetMapping("/breeding")
    public String breedingInfo(Model model) {
        // Sample breeding information
        List<BreedingInfo> breedingInfo = Arrays.asList(
            new BreedingInfo("Bella", "2024-01-05", "2024-01-20", "Confirmed", "AI"),
            new BreedingInfo("Molly", "2024-01-12", "2024-01-27", "Pending", "Natural"),
            new BreedingInfo("Daisy", "2023-12-20", "2024-01-04", "Confirmed", "AI")
        );
        model.addAttribute("breedingInfo", breedingInfo);
        return "cows/breeding-info";
    }

    // HELPER METHOD TO GET SAMPLE COW BY ID
    private Cow getSampleCowById(Long id) {
        Map<Long, Cow> sampleCows = new HashMap<>();
        sampleCows.put(1L, new Cow(1L, "C001", "Bella", "Holstein", 4, "Active", "2020-03-15"));
        sampleCows.put(2L, new Cow(2L, "C002", "Daisy", "Jersey", 3, "Breeding", "2021-05-20"));
        sampleCows.put(3L, new Cow(3L, "C003", "Molly", "Guernsey", 5, "Active", "2019-11-10"));
        
        return sampleCows.get(id);
    }

    // DATA CLASSES (Updated Cow class with earTagNumber)
    public static class Cow {
        private Long id;
        private String earTagNumber; // Added this field
        private String name;
        private String breed;
        private int age;
        private String status;
        private String dateAdded;

        // Default constructor for form binding
        public Cow() {}

        public Cow(Long id, String earTagNumber, String name, String breed, int age, String status, String dateAdded) {
            this.id = id;
            this.earTagNumber = earTagNumber;
            this.name = name;
            this.breed = breed;
            this.age = age;
            this.status = status;
            this.dateAdded = dateAdded;
        }

        // Getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        
        public String getEarTagNumber() { return earTagNumber; }
        public void setEarTagNumber(String earTagNumber) { this.earTagNumber = earTagNumber; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getBreed() { return breed; }
        public void setBreed(String breed) { this.breed = breed; }
        
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
        public String getDateAdded() { return dateAdded; }
        public void setDateAdded(String dateAdded) { this.dateAdded = dateAdded; }
    }

    // Other data classes remain the same...
    public static class MilkProduction {
        private String cowName;
        private String date;
        private double quantity;
        private String session;

        public MilkProduction(String cowName, String date, double quantity, String session) {
            this.cowName = cowName;
            this.date = date;
            this.quantity = quantity;
            this.session = session;
        }

        // Getters
        public String getCowName() { return cowName; }
        public String getDate() { return date; }
        public double getQuantity() { return quantity; }
        public String getSession() { return session; }
    }

    public static class HealthRecord {
        private String cowName;
        private String date;
        private String checkupType;
        private String diagnosis;
        private String veterinarian;

        public HealthRecord(String cowName, String date, String checkupType, String diagnosis, String veterinarian) {
            this.cowName = cowName;
            this.date = date;
            this.checkupType = checkupType;
            this.diagnosis = diagnosis;
            this.veterinarian = veterinarian;
        }

        // Getters
        public String getCowName() { return cowName; }
        public String getDate() { return date; }
        public String getCheckupType() { return checkupType; }
        public String getDiagnosis() { return diagnosis; }
        public String getVeterinarian() { return veterinarian; }
    }

    public static class BreedingInfo {
        private String cowName;
        private String breedingDate;
        private String expectedCalving;
        private String status;
        private String method;

        public BreedingInfo(String cowName, String breedingDate, String expectedCalving, String status, String method) {
            this.cowName = cowName;
            this.breedingDate = breedingDate;
            this.expectedCalving = expectedCalving;
            this.status = status;
            this.method = method;
        }

        // Getters
        public String getCowName() { return cowName; }
        public String getBreedingDate() { return breedingDate; }
        public String getExpectedCalving() { return expectedCalving; }
        public String getStatus() { return status; }
        public String getMethod() { return method; }
    }
}