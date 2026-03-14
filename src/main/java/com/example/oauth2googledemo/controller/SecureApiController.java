package com.example.oauth2googledemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/secure")
public class SecureApiController {

    @GetMapping("/profile")
    @PreAuthorize("hasAuthority('SCOPE_profile')")
    public Map<String, Object> getSecureProfile(@AuthenticationPrincipal OAuth2User principal) {
        Map<String, Object> response = new HashMap<>();
        
        if (principal != null) {
            response.put("message", "Access granted! This is a secured endpoint.");
            response.put("user", Map.of(
                "name", principal.getAttribute("name"),
                "email", principal.getAttribute("email"),
                "picture", principal.getAttribute("picture")
            ));
            response.put("timestamp", LocalDateTime.now());
            response.put("authorities", principal.getAuthorities());
        }
        
        return response;
    }

    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('SCOPE_email')")
    public Map<String, Object> getAdminData(@AuthenticationPrincipal OAuth2User principal) {
        Map<String, Object> response = new HashMap<>();
        
        response.put("message", "Admin access granted!");
        response.put("data", Map.of(
            "serverTime", LocalDateTime.now(),
            "userEmail", principal.getAttribute("email"),
            "accessLevel", "Admin"
        ));
        
        return response;
    }

    @GetMapping("/public")
    public Map<String, Object> getPublicInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "This is a public endpoint - no authentication required");
        response.put("timestamp", LocalDateTime.now());
        return response;
    }
}
