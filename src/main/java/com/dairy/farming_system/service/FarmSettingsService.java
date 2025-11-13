package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.FarmSettings;
import com.dairy.farming_system.repository.FarmSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FarmSettingsService {

    @Autowired
    private FarmSettingsRepository farmSettingsRepository;

    public FarmSettings getSettings() {
        Optional<FarmSettings> settings = farmSettingsRepository.findById(1L);
        if (settings.isPresent()) {
            return settings.get();
        } else {
            // Return default settings if none exist
            FarmSettings defaultSettings = new FarmSettings();
            defaultSettings.setId(1L);
            defaultSettings.setFarmName("Green Valley Farm");
            defaultSettings.setFarmLocation("123 Country Road, Farmville");
            defaultSettings.setMilkUnit("Liters (L)");
            defaultSettings.setNotificationsEnabled(true);
            return farmSettingsRepository.save(defaultSettings);
        }
    }

    public FarmSettings saveSettings(FarmSettings settings) {
        settings.setId(1L); // Ensure we always have only one settings record
        return farmSettingsRepository.save(settings);
    }
}