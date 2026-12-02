package com.example.potovanja.repository;

import com.example.potovanja.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface PotovanjeRepo extends JpaRepository<Trip, Integer> {

    // 1. Iskanje po besedilu (lokacija ali opis)
    @Query("SELECT t FROM Trip t WHERE LOWER(t.lokacija) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.opis) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Trip> searchByText(@Param("search") String search);

    // 2. Filtriranje po datumu (od izbranega datuma naprej)
    @Query("SELECT t FROM Trip t WHERE t.start >= :startDate")
    List<Trip> filterByDate(@Param("startDate") LocalDate startDate);

    // 3. Iskanje po besedilu IN filtriranje po datumu hkrati
    @Query("SELECT t FROM Trip t WHERE (LOWER(t.lokacija) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.opis) LIKE LOWER(CONCAT('%', :search, '%'))) AND t.start >= :startDate")
    List<Trip> searchAndFilter(@Param("search") String search, @Param("startDate") LocalDate startDate);
}