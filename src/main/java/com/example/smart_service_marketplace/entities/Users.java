package com.example.smart_service_marketplace.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.print.Book;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Users {
    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Role role;
    private LocalDateTime createdAt;
    private AccountStatus status;
    @OneToMany
    @JoinColumn(name = "provider")
    private List<ServiceEntity> services ;
    @OneToMany
    @JoinColumn(name="client")
    private List<Booking> bookings;
}
