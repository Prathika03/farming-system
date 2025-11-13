package com.dairy.farming_system.service;

import com.dairy.farming_system.entity.Farmer;
import com.dairy.farming_system.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private FarmerRepository farmerRepository;

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        // Allow login with either email or username
        Farmer farmer = farmerRepository.findByEmailOrUsername(identifier)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with identifier: " + identifier));

        return User.builder()
                .username(farmer.getUsername())
                .password(farmer.getPassword())
                .authorities(getAuthorities(farmer))
                .build();
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Farmer farmer) {
        return Collections.singletonList(new SimpleGrantedAuthority(farmer.getRole().name()));
    }
}