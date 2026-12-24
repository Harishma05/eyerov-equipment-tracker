package com.eyerov.equipmenttracker;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class WebSocketTokenService {

    private final SecureRandom random = new SecureRandom();

    private final ConcurrentHashMap<String, Instant> tokens =
            new ConcurrentHashMap<>();

    public String generateToken() {

        byte[] bytes = new byte[32];
        random.nextBytes(bytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);

        tokens.put(token, Instant.now().plusSeconds(60));

        return token;
    }

    public boolean validateAndConsume(String token) {

        if (token == null) {
            return false;
        }

        Instant expiry = tokens.remove(token);

        return expiry != null && Instant.now().isBefore(expiry);
    }
}
