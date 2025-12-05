package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore; 

@Data
@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;
    private Double pricePerNight;
    private String type; 

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    @JsonIgnore 
    private Hotel hotel;
}