package com.example.oauth2googledemo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/token")
public class TokenController {

    @GetMapping("/info")
    public Map<String, Object> getTokenInfo(
            @AuthenticationPrincipal OAuth2User principal,
            @RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient authorizedClient) {
        
        Map<String, Object> response = new HashMap<>();
        
        if (principal != null && authorizedClient != null) {
            OAuth2AccessToken accessToken = authorizedClient.getAccessToken();
            
            response.put("tokenType", accessToken.getTokenType().getValue());
            response.put("accessToken", accessToken.getTokenValue());
            response.put("expiresAt", accessToken.getExpiresAt());
            response.put("scopes", accessToken.getScopes());
            response.put("issuedAt", accessToken.getIssuedAt());
            
            // Add user info
            response.put("user", Map.of(
                "name", principal.getAttribute("name"),
                "email", principal.getAttribute("email"),
                "picture", principal.getAttribute("picture")
            ));
            
            // Add refresh token if available
            if (authorizedClient.getRefreshToken() != null) {
                response.put("refreshToken", authorizedClient.getRefreshToken().getTokenValue());
            }
        }
        
        return response;
    }
    
    @GetMapping("/bearer")
    public Map<String, String> getBearerToken(
            @RegisteredOAuth2AuthorizedClient("google") OAuth2AuthorizedClient authorizedClient) {
        
        Map<String, String> response = new HashMap<>();
        
        if (authorizedClient != null) {
            OAuth2AccessToken accessToken = authorizedClient.getAccessToken();
            String bearerToken = "Bearer " + accessToken.getTokenValue();
            response.put("Authorization", bearerToken);
            response.put("accessToken", accessToken.getTokenValue());
            response.put("tokenType", accessToken.getTokenType().getValue());
        }
        
        return response;
    }
}
