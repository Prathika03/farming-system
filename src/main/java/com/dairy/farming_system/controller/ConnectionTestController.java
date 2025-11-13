package com.dairy.farming_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ConnectionTestController {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * Basic database connection test
     * Access via: http://localhost:8035/test-connection
     */
    @GetMapping("/test-connection")
    public Map<String, Object> testConnection() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // Test 1: Basic connection
            try (Connection connection = dataSource.getConnection()) {
                DatabaseMetaData metaData = connection.getMetaData();
                result.put("database_product", metaData.getDatabaseProductName());
                result.put("database_version", metaData.getDatabaseProductVersion());
                result.put("connection_url", metaData.getURL());
                result.put("username", metaData.getUserName());
                result.put("connection_class", connection.getClass().getSimpleName());
            }
            
            // Test 2: Execute simple query
            String mysqlVersion = jdbcTemplate.queryForObject("SELECT VERSION()", String.class);
            result.put("mysql_version", mysqlVersion);
            
            // Test 3: Check if our database exists
            Integer dbExists = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM information_schema.SCHEMATA WHERE SCHEMA_NAME = 'dairy_farming'", 
                Integer.class
            );
            result.put("database_exists", dbExists == 1);
            
            // Test 4: Try to create database if it doesn't exist
            if (dbExists == 0) {
                jdbcTemplate.execute("CREATE DATABASE IF NOT EXISTS dairy_farming");
                result.put("database_created", true);
            }
            
            // Test 5: Use the database
            jdbcTemplate.execute("USE dairy_farming");
            
            // Test 6: Check if our tables exist
            checkTables(result);
            
            result.put("status", "SUCCESS");
            result.put("message", "Database connection is working!");
            
        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "Connection failed: " + e.getMessage());
            result.put("error_type", e.getClass().getSimpleName());
            result.put("full_error", e.toString());
        }
        
        return result;
    }

    /**
     * Comprehensive system test
     * Access via: http://localhost:8035/test-full-setup
     */
    @GetMapping("/test-full-setup")
    public Map<String, Object> testFullSetup() {
        Map<String, Object> result = new HashMap<>();
        List<String> successes = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try {
            // Test 1: Database connection
            try (Connection conn = dataSource.getConnection()) {
                successes.add("✅ Database connection established");
                result.put("database_url", conn.getMetaData().getURL());
            } catch (Exception e) {
                errors.add("❌ Database connection failed: " + e.getMessage());
            }

            // Test 2: Basic query execution
            try {
                jdbcTemplate.queryForObject("SELECT 1", Integer.class);
                successes.add("✅ Basic SQL queries working");
            } catch (Exception e) {
                errors.add("❌ Basic SQL queries failed: " + e.getMessage());
            }

            // Test 3: Create test table
            try {
                jdbcTemplate.execute(
                    "CREATE TABLE IF NOT EXISTS test_connection (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "test_value VARCHAR(255), " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
                );
                successes.add("✅ Table creation working");
            } catch (Exception e) {
                errors.add("❌ Table creation failed: " + e.getMessage());
            }

            // Test 4: Insert data
            try {
                jdbcTemplate.update("INSERT INTO test_connection (test_value) VALUES (?)", "test_data_" + System.currentTimeMillis());
                successes.add("✅ Data insertion working");
            } catch (Exception e) {
                errors.add("❌ Data insertion failed: " + e.getMessage());
            }

            // Test 5: Read data
            try {
                Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM test_connection", Integer.class);
                successes.add("✅ Data retrieval working (count: " + count + ")");
            } catch (Exception e) {
                errors.add("❌ Data retrieval failed: " + e.getMessage());
            }

            // Test 6: Clean up
            try {
                jdbcTemplate.execute("DROP TABLE IF EXISTS test_connection");
                successes.add("✅ Cleanup operations working");
            } catch (Exception e) {
                errors.add("❌ Cleanup failed: " + e.getMessage());
            }

        } catch (Exception e) {
            errors.add("❌ Overall setup failed: " + e.getMessage());
        }

        result.put("overall_status", errors.isEmpty() ? "SUCCESS" : "PARTIAL");
        result.put("successes", successes);
        result.put("errors", errors);
        result.put("total_tests", successes.size() + errors.size());
        result.put("passed_tests", successes.size());
        result.put("failed_tests", errors.size());

        return result;
    }

    /**
     * Simple health check endpoint
     * Access via: http://localhost:8035/health
     */
    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        Map<String, String> health = new HashMap<>();
        
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            health.put("status", "UP");
            health.put("database", "CONNECTED");
            health.put("timestamp", java.time.LocalDateTime.now().toString());
        } catch (Exception e) {
            health.put("status", "DOWN");
            health.put("database", "DISCONNECTED");
            health.put("error", e.getMessage());
            health.put("timestamp", java.time.LocalDateTime.now().toString());
        }
        
        return health;
    }

    /**
     * HTML page for connection testing
     * Access via: http://localhost:8035/connection-test-page
     */
    @Controller
    public static class ConnectionTestPageController {
        
        @GetMapping("/connection-test-page")
        public String connectionTestPage(Model model) {
            model.addAttribute("appName", "Dairy Farming System");
            model.addAttribute("port", "8035");
            model.addAttribute("databaseUrl", "jdbc:mysql://localhost:3306/dairy_farming");
            model.addAttribute("username", "root");
            return "connection-test";
        }
    }

    // Helper method to check tables
    private void checkTables(Map<String, Object> result) {
        String[] tables = {"farmers", "cattle", "milk_production", "health_records", "vaccination_schedule"};
        Map<String, String> tableStatus = new HashMap<>();
        
        for (String table : tables) {
            try {
                jdbcTemplate.queryForObject("SELECT COUNT(*) FROM " + table, Integer.class);
                tableStatus.put(table, "EXISTS");
            } catch (Exception e) {
                tableStatus.put(table, "MISSING - " + e.getMessage());
            }
        }
        result.put("tables_status", tableStatus);
    }
}