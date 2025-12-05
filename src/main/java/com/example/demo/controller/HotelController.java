package com.example.demo.controller;

import com.example.demo.model.Hotel;
import com.example.demo.model.Room;
import com.example.demo.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;


    @GetMapping
    public List<Hotel> getAllHotels() {
        return hotelService.getAllHotels();
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return hotelService.createHotel(hotel);
    }

    
    @PostMapping("/{hotelId}/rooms")
    @PreAuthorize("hasRole('ADMIN')")
    public Room addRoom(@PathVariable Long hotelId, @RequestBody Room room) {
        return hotelService.addRoomToHotel(hotelId, room);
    }
}