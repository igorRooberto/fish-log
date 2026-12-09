package com.example.igor.fish_log.application.domain.entities;

import com.example.igor.fish_log.authorization.domain.entities.User;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_fishing_trip")
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class FishingTrip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "start_date_time",nullable = false)
    private LocalDateTime startDateTime;

    @Column(name = "end_date_time", nullable = false)
    private LocalDateTime endDateTime;

    @Column(name = "location",nullable = false)
    private String location;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @OneToMany(mappedBy = "fishingTrip",fetch = FetchType.LAZY)
    private List<Catch> catches = new ArrayList<>();

    protected FishingTrip() {
    }

    @Builder
    public FishingTrip(Long id, LocalDateTime startDateTime, LocalDateTime endDateTime, String location, String notes, User user, List<Catch> catches) {
        this.id = id;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.location = location;
        this.notes = notes;
        this.user = user;
        this.catches = catches;
    }

    public void updateFishingTrip(LocalDateTime startDateTime, LocalDateTime endDateTime, String location, String notes ){
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.location = location;
        this.notes = notes;
    }
}
