package com.example.igor.fish_log.application.domain.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Entity
@Table(name = "tb_fish_species")
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class FishSpecies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false,updatable = false)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "common_name",nullable = false, unique = true)
    private String commonName;

    @Column(name = "scientific_name",nullable = false,unique = true)
    private String scientificName;

    @Column(name = "description", columnDefinition = "TEXT",nullable = false)
    private String description;

    protected FishSpecies(){

    }

    @Builder
    public FishSpecies(Long id, String commonName, String scientificName, String description) {
        this.id = id;
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.description = description;
    }

    public void updateFishSpecie(String commonName, String scientificName, String description){
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.description = description;
    }
}
