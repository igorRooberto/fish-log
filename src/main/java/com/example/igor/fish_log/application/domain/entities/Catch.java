package com.example.igor.fish_log.application.domain.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_catch")
@Getter
public class Catch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false,updatable = false)
    private Long id;

    @Column(name = "weight",nullable = false)
    private BigDecimal weight;

    @Column(name = "length",nullable = false)
    private BigDecimal length;

    @Column(name = "caught_at",nullable = false)
    private LocalDateTime caughtAt;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fishing_trip_id",nullable = false)
    private FishingTrip fishingTrip;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fish_species_id",nullable = false)
    private FishSpecies fishSpecies;

    protected Catch(){}

    @Builder
    public Catch(Long id, BigDecimal weight, BigDecimal length, LocalDateTime caughtAt, String notes, FishingTrip fishingTrip, FishSpecies fishSpecies) {
        this.id = id;
        this.weight = weight;
        this.length = length;
        this.caughtAt = caughtAt;
        this.notes = notes;
        this.fishingTrip = fishingTrip;
        this.fishSpecies = fishSpecies;
    }

    public void updateCatch(
            BigDecimal weight,
            BigDecimal length,
            LocalDateTime caughtAt,
            String notes,
            FishingTrip fishingTrip,
            FishSpecies fishSpecies
    ) {
        this.weight = weight;
        this.length = length;
        this.caughtAt = caughtAt;
        this.notes = notes;
        this.fishingTrip = fishingTrip;
        this.fishSpecies = fishSpecies;
    }
}
