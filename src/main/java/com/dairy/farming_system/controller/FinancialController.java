package com.dairy.farming_system.controller;

import com.dairy.farming_system.entity.FinancialRecord;
import com.dairy.farming_system.service.FinancialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/financial")
public class FinancialController {

    @Autowired
    private FinancialService financialService;

    @GetMapping
    public String listFinancialRecords(Model model,
                                     @RequestParam(value = "page", defaultValue = "0") int page,
                                     @RequestParam(value = "size", defaultValue = "10") int size) {
        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by("transactionDate").descending());
            Page<FinancialRecord> financialPage = financialService.getAllFinancialRecords(pageable);
            
            model.addAttribute("financialRecords", financialPage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", financialPage.getTotalPages());
            model.addAttribute("totalItems", financialPage.getTotalElements());
            model.addAttribute("title", "Financial Records");
            
            // Add financial summary
            model.addAttribute("totalIncome", financialService.getTotalIncome());
            model.addAttribute("totalExpenses", financialService.getTotalExpenses());
            model.addAttribute("netProfit", financialService.getNetProfit());
            
            return "financial/list";
            
        } catch (Exception e) {
            model.addAttribute("error", "Error loading financial records: " + e.getMessage());
            model.addAttribute("financialRecords", List.of());
            return "financial/list";
        }
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        FinancialRecord financialRecord = new FinancialRecord();
        financialRecord.setTransactionDate(LocalDate.now());
        
        model.addAttribute("financialRecord", financialRecord);
        populateFinancialFormModel(model, "Add Financial Record");
        return "financial/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Optional<FinancialRecord> financialRecord = financialService.getFinancialRecordById(id);
            if (financialRecord.isPresent()) {
                model.addAttribute("financialRecord", financialRecord.get());
                populateFinancialFormModel(model, "Edit Financial Record");
                return "financial/form";
            } else {
                return "redirect:/financial?error=Record not found";
            }
        } catch (Exception e) {
            return "redirect:/financial?error=" + e.getMessage();
        }
    }

    @PostMapping("/save")
    public String saveFinancialRecord(@Valid @ModelAttribute("financialRecord") FinancialRecord financialRecord,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        try {
            if (result.hasErrors()) {
                populateFinancialFormModel(model, financialRecord.getId() != null ? "Edit Financial Record" : "Add Financial Record");
                return "financial/form";
            }

            FinancialRecord savedRecord = financialService.saveFinancialRecord(financialRecord);
            String message = financialRecord.getId() != null ? 
                "Financial record updated successfully!" : "Financial record added successfully!";
            
            redirectAttributes.addFlashAttribute("success", message);
            return "redirect:/financial";
            
        } catch (Exception e) {
            model.addAttribute("error", "Error saving financial record: " + e.getMessage());
            populateFinancialFormModel(model, financialRecord.getId() != null ? "Edit Financial Record" : "Add Financial Record");
            return "financial/form";
        }
    }

    @GetMapping("/view/{id}")
    public String viewFinancialRecord(@PathVariable Long id, Model model) {
        try {
            Optional<FinancialRecord> financialRecord = financialService.getFinancialRecordById(id);
            if (financialRecord.isPresent()) {
                model.addAttribute("financialRecord", financialRecord.get());
                model.addAttribute("title", "Financial Record Details");
                return "financial/view";
            } else {
                return "redirect:/financial?error=Record not found";
            }
        } catch (Exception e) {
            return "redirect:/financial?error=" + e.getMessage();
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteFinancialRecord(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            financialService.deleteFinancialRecord(id);
            redirectAttributes.addFlashAttribute("success", "Financial record deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting financial record: " + e.getMessage());
        }
        return "redirect:/financial";
    }

    @GetMapping("/stats")
    public String showFinancialStats(Model model) {
        try {
            model.addAttribute("totalIncome", financialService.getTotalIncome());
            model.addAttribute("totalExpenses", financialService.getTotalExpenses());
            model.addAttribute("netProfit", financialService.getNetProfit());
            model.addAttribute("title", "Financial Statistics");
            return "financial/stats";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading financial statistics: " + e.getMessage());
            return "financial/stats";
        }
    }

    // Helper method to populate form model
    private void populateFinancialFormModel(Model model, String title) {
        model.addAttribute("transactionTypes", Arrays.asList(FinancialRecord.TransactionType.values()));
        model.addAttribute("paymentMethods", Arrays.asList(FinancialRecord.PaymentMethod.values()));
        model.addAttribute("title", title);
        model.addAttribute("today", LocalDate.now());
    }
}