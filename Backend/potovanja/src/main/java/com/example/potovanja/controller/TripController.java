package com.example.potovanja.controller;

import com.example.potovanja.model.Trip;
import com.example.potovanja.repository.PotovanjeRepo;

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

    public TripController(PotovanjeRepo repo) {
        this.repo = repo;
    }

        // READ all (z iskanjem in filtriranjem)
    @GetMapping
    public List<Trip> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        
        // Če ni nobenega parametra, vrni vse
        if (search == null && startDate == null) {
            return repo.findAll();
        }
        
        // Če je samo iskanje
        if (search != null && startDate == null) {
            return repo.searchByText(search);
        }
        
        // Če je samo datum
        if (search == null && startDate != null) {
            return repo.filterByDate(startDate);
        }
        
        // Če sta oba
        return repo.searchAndFilter(search, startDate);
    }

    // CREATE
    @PostMapping
    public Trip create(@RequestBody Trip trip) {
        return repo.save(trip);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Trip> update(@PathVariable Integer id, @RequestBody Trip updated) {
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

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}