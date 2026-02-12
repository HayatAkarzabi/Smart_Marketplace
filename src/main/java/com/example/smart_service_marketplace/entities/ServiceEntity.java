package com.example.smart_service_marketplace.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "provider_id", nullable = false)
    private Users provider;

    private Double averageRating;

    private LocalDateTime createdAt;

    // Un service a plusieurs bookings
    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL)
    private List<Booking> bookings;

    // Un service a plusieurs reviews
    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL)
    private List<Review> reviews;
}
