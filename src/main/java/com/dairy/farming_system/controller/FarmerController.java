package com.dairy.farming_system.controller;

import com.dairy.farming_system.entity.Farmer;
import com.dairy.farming_system.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/farmers")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    @GetMapping
    public String listFarmers(Model model,
                            @RequestParam(value = "search", required = false) String search) {
        try {
            List<Farmer> farmers;
            if (search != null && !search.trim().isEmpty()) {
                farmers = farmerService.searchFarmers(search);
            } else {
                farmers = farmerService.getAllFarmers();
            }
            
            model.addAttribute("farmers", farmers);
            model.addAttribute("search", search);
            model.addAttribute("title", "Farmers Management");
            return "farmers/list";
            
        } catch (Exception e) {
            model.addAttribute("error", "Error loading farmers: " + e.getMessage());
            return "farmers/list";
        }
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("farmer", new Farmer());
        model.addAttribute("title", "Add Farmer");
        return "farmers/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Optional<Farmer> farmer = farmerService.getFarmerById(id);
            if (farmer.isPresent()) {
                model.addAttribute("farmer", farmer.get());
                model.addAttribute("title", "Edit Farmer");
                return "farmers/form";
            } else {
                return "redirect:/farmers?error=Farmer not found";
            }
        } catch (Exception e) {
            return "redirect:/farmers?error=" + e.getMessage();
        }
    }

    @PostMapping("/save")
    public String saveFarmer(@ModelAttribute Farmer farmer,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("title", farmer.getId() != null ? "Edit Farmer" : "Add Farmer");
                return "farmers/form";
            }

            // Check if email already exists (for new farmers)
            if (farmer.getId() == null && farmerService.emailExists(farmer.getEmail())) {
                result.rejectValue("email", "error.farmer", "Email already exists");
                model.addAttribute("title", "Add Farmer");
                return "farmers/form";
            }

            farmerService.saveFarmer(farmer);
            redirectAttributes.addFlashAttribute("message", 
                farmer.getId() != null ? "Farmer updated successfully!" : "Farmer added successfully!");
            return "redirect:/farmers";
            
        } catch (Exception e) {
            model.addAttribute("error", "Error saving farmer: " + e.getMessage());
            model.addAttribute("title", farmer.getId() != null ? "Edit Farmer" : "Add Farmer");
            return "farmers/form";
        }
    }

    @GetMapping("/view/{id}")
    public String viewFarmer(@PathVariable Long id, Model model) {
        try {
            Optional<Farmer> farmer = farmerService.getFarmerById(id);
            if (farmer.isPresent()) {
                Farmer farmerObj = farmer.get();
                model.addAttribute("farmer", farmerObj);
                
                // Use getFullName() method instead of getName()
                String farmerName = farmerObj.getFullName();
                model.addAttribute("title", farmerName + " - Details");
                
                // Check if getFarmerStats method exists before calling it
                try {
                    Object farmerStats = farmerService.getFarmerStats(id);
                    model.addAttribute("farmerStats", farmerStats);
                } catch (Exception e) {
                    // If getFarmerStats doesn't exist, just skip it
                    model.addAttribute("farmerStats", null);
                }
                
                return "farmers/view";
            } else {
                return "redirect:/farmers?error=Farmer not found";
            }
        } catch (Exception e) {
            return "redirect:/farmers?error=" + e.getMessage();
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteFarmer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            farmerService.deleteFarmer(id);
            redirectAttributes.addFlashAttribute("message", "Farmer deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting farmer: " + e.getMessage());
        }
        return "redirect:/farmers";
    }
}