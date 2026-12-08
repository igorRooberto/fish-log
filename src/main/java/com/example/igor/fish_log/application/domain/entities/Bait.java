package com.example.igor.fish_log.application.domain.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Entity
@Table(name = "tb_bait")
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Bait {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false,updatable = false)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "name",nullable = false,unique = true)
    private String name;

    @Column(name = "type",nullable = false)
    private String type;

    @Column(name = "description",nullable = false, columnDefinition = "TEXT")
    private String description;

    protected Bait(){}

    @Builder
    public Bait(Long id, String name, String type, String description) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.description = description;
    }

    public void updateBait(String name, String type, String description) {
        this.name = name;
        this.type = type;
        this.description = description;
    }
}
