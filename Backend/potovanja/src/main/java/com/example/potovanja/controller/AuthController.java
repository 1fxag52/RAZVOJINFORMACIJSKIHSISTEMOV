package com.example.potovanja.controller;

import com.example.potovanja.model.User;
import com.example.potovanja.repository.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserRepo users;

    public AuthController(UserRepo users) {
        this.users = users;
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        return users.findByUsername(username)
                .filter(u -> u.getPassword().equals(password))
                .<ResponseEntity<?>>map(u -> ResponseEntity.ok(Map.of(
                        "id", u.getId(),
                        "username", u.getUsername(),
                        "admin", u.getIsAdmin()
                )))
                .orElse(ResponseEntity.status(401).body(Map.of("error", "Napačno uporabniško ime ali geslo.")));
    }

    // REGISTER (vedno navaden user)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        if (username == null || password == null || username.isBlank() || password.length() < 4) {
            return ResponseEntity.badRequest().body(Map.of("error", "Neveljavno ime ali geslo (min 4 znaki)."));
        }
        if (users.existsByUsername(username)) {
            return ResponseEntity.status(409).body(Map.of("error", "Uporabniško ime je že zasedeno."));
        }

        User u = users.save(new User(username, password, false));
        return ResponseEntity.ok(Map.of(
                "id", u.getId(),
                "username", u.getUsername(),
                "admin", u.getIsAdmin()
        ));
    }

    // ME — frontend pošlje X-User-Id, backend vrne podatke
    @GetMapping("/me")
    public ResponseEntity<?> me(@RequestHeader(value = "X-User-Id", required = false) Integer id) {
        if (id == null) return ResponseEntity.status(401).build();

        return users.findById(id)
                .<ResponseEntity<?>>map(u -> ResponseEntity.ok(Map.of(
                        "id", u.getId(),
                        "username", u.getUsername(),
                        "admin", u.getIsAdmin()
                )))
                .orElse(ResponseEntity.status(401).build());
    }
}