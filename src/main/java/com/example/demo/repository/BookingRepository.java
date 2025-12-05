package com.example.demo.repository;

import com.example.demo.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByGuestId(Long guestId); // Знайти всі бронювання конкретного гостя
    List<Booking> findByRoomHotelId(Long hotelId); // Знайти всі бронювання конкретного готелю
}