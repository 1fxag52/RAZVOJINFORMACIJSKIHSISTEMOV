package com.example.potovanja.controller;

import com.example.potovanja.model.Trip;
import com.example.potovanja.repository.PotovanjeRepo;
import com.example.potovanja.repository.UserRepo;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
@CrossOrigin
public class TripController {

    private final PotovanjeRepo repo;
    private final UserRepo users;

    public TripController(PotovanjeRepo repo, UserRepo users) {
        this.repo = repo;
        this.users = users;
    }

    private boolean isAdmin(Integer userId) {
    if (userId == null) return false;
    return users.findById(userId).map(u -> u.getIsAdmin()).orElse(false);
}

    // READ (javno)
    @GetMapping
    public List<Trip> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {

        if (search == null && startDate == null) return repo.findAll();
        if (search != null && startDate == null) return repo.searchByText(search);
        if (search == null && startDate != null) return repo.filterByDate(startDate);
        return repo.searchAndFilter(search, startDate);
    }

    // CREATE (vsak prijavljen)
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Trip trip,
                                    @RequestHeader(value = "X-User-Id", required = false) Integer userId) {
        if (userId == null || users.findById(userId).isEmpty()) {
            return ResponseEntity.status(401).body("Prijavi se.");
        }
        return ResponseEntity.ok(repo.save(trip));
    }

    // UPDATE (samo admin)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id,
                                    @RequestBody Trip updated,
                                    @RequestHeader(value = "X-User-Id", required = false) Integer userId) {
        if (!isAdmin(userId)) return ResponseEntity.status(403).body("Samo admin lahko ureja.");

        return repo.findById(id)
                .map(existing -> {
                    existing.setLokacija(updated.getLokacija());
                    existing.setStart(updated.getStart());
                    existing.setKonec(updated.getKonec());
                    existing.setOpis(updated.getOpis());
                    return ResponseEntity.ok(repo.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE (samo admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id,
                                    @RequestHeader(value = "X-User-Id", required = false) Integer userId) {
        if (!isAdmin(userId)) return ResponseEntity.status(403).body("Samo admin lahko briše.");
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();

        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}