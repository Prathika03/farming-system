package com.dairy.farming_system.config;

import com.dairy.farming_system.entity.Farmer;
import com.dairy.farming_system.entity.UserRole;
import com.dairy.farming_system.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
public class DataLoader implements CommandLineRunner {

    @Autowired
    private FarmerRepository farmerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        try {
            System.out.println("🚀 DataLoader started running...");
            
            // Check if admin user already exists
            if (farmerRepository.findByEmail("admin@dairy.com").isEmpty()) {
                System.out.println("📝 Creating admin user...");
                
                Farmer adminFarmer = new Farmer();
                adminFarmer.setFullName("Admin User");
                adminFarmer.setFirstName("Admin");
                adminFarmer.setLastName("User"); // ADD THIS LINE
                adminFarmer.setUsername("admin");
                adminFarmer.setFarmName("Main Dairy Farm");
                adminFarmer.setEmail("admin@dairy.com");
                adminFarmer.setPassword(passwordEncoder.encode("admin123"));
                adminFarmer.setPhoneNumber("+1234567890");
                adminFarmer.setFarmAddress("123 Farm Road, Countryside");
                adminFarmer.setRole(UserRole.ROLE_FARMER);
                
                farmerRepository.save(adminFarmer);
                System.out.println("✅ Admin user created successfully!");
            } else {
                System.out.println("ℹ️ Admin user already exists, skipping creation.");
            }
            
            // Check if test farmer already exists
            if (farmerRepository.findByEmail("farmer@test.com").isEmpty()) {
                System.out.println("📝 Creating test farmer...");
                
                Farmer testFarmer = new Farmer();
                testFarmer.setFullName("Test Farmer");
                testFarmer.setFirstName("Test");
                testFarmer.setLastName("Farmer"); // ADD THIS LINE
                testFarmer.setUsername("testfarmer");
                testFarmer.setFarmName("Green Valley Dairy");
                testFarmer.setEmail("farmer@test.com");
                testFarmer.setPassword(passwordEncoder.encode("password123"));
                testFarmer.setPhoneNumber("+1987654321");
                testFarmer.setFarmAddress("456 Dairy Lane, Farmville");
                testFarmer.setRole(UserRole.ROLE_FARMER);
                
                farmerRepository.save(testFarmer);
                System.out.println("✅ Test farmer created successfully!");
            } else {
                System.out.println("ℹ️ Test farmer already exists, skipping creation.");
            }
            
            System.out.println("🎉 DataLoader completed successfully!");
            
        } catch (Exception e) {
            System.err.println("❌ DataLoader failed: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}