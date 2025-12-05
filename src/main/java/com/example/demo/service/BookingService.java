package com.example.demo.service;

import com.example.demo.dto.BookingRequest;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;
    private final UserRepository userRepository;


    public Booking createBooking(BookingRequest request, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

    
        Guest guest = user.getGuest();
        if (guest == null) {
            guest = new Guest();
            guest.setUser(user);
            guest.setEmail(user.getUsername()); 
            guest.setFullName("Guest " + user.getUsername());
            guest = guestRepository.save(guest);
        }

  
        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));


        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setGuest(guest);
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());

        long days = request.getCheckOutDate().toEpochDay() - request.getCheckInDate().toEpochDay();
        booking.setTotalPrice(days * room.getPricePerNight());

        return bookingRepository.save(booking);
    }

  
    public List<Booking> getAllBookdings() {
        return bookingRepository.findAll();
    }


    public void cancelBooking(Long bookingId) {
        bookingRepository.deleteById(bookingId);
    }
 
    public List<Booking> getBookingsByHotel(Long hotelId) {
        return bookingRepository.findByRoomHotelId(hotelId);
    }
}