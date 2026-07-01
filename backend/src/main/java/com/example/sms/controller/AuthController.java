package com.example.sms.controller;

import com.example.sms.dto.LoginRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AuthController.java
 * -----------------------------------------------------
 * A SIMPLE, BEGINNER-FRIENDLY authentication controller.
 *
 * IMPORTANT (for learning purposes):
 * This is a basic/hardcoded login system meant to teach
 * the CONCEPT of authentication in a full-stack app. It is
 * NOT secure enough for a real production system. A real
 * app would use Spring Security + hashed passwords (e.g.
 * BCrypt) + JWT tokens. Here, we keep things simple:
 *
 *  - The valid username/password is hardcoded.
 *  - On success, we generate a random "token" string and
 *    store it in memory (a Map). The frontend stores this
 *    token and could send it on future requests.
 * -----------------------------------------------------
 */
@RestController
@CrossOrigin(origins = "*")
public class AuthController {

    // Hardcoded credentials (for demo/learning purposes only!)
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "admin123";

    // A simple in-memory "session store" mapping token -> username.
    // In a real app, this would be replaced by proper session/JWT handling.
    private final Map<String, String> activeTokens = new ConcurrentHashMap<>();

    /**
     * POST /login
     * Checks the given username/password against the
     * hardcoded credentials. If they match, returns a
     * success response with a generated token.
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        Map<String, Object> response = new HashMap<>();

        if (VALID_USERNAME.equals(request.getUsername()) && VALID_PASSWORD.equals(request.getPassword())) {
            String token = UUID.randomUUID().toString();
            activeTokens.put(token, request.getUsername());

            response.put("success", true);
            response.put("message", "Login successful");
            response.put("token", token);
            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Invalid username or password");
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED); // 401
    }

    /**
     * POST /logout
     * Removes the token from the active session store.
     */
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(@RequestBody Map<String, String> body) {
        String token = body.get("token");
        activeTokens.remove(token);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Logged out successfully");
        return ResponseEntity.ok(response);
    }
}
