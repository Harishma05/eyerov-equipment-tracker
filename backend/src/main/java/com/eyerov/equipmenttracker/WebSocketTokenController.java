package com.eyerov.equipmenttracker;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WebSocketTokenController {

    private final WebSocketTokenService tokenService;

    public WebSocketTokenController(WebSocketTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/websocket-token")
    public TokenResponse generateToken() {
        return new TokenResponse(tokenService.generateToken());
    }

    public record TokenResponse(String token) {}
}