package com.example.booking.service;

import com.example.booking.client.HotelClient;
import com.example.booking.entity.Booking;
import com.example.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final HotelClient hotelClient;

    public BookingService(BookingRepository bookingRepository, HotelClient hotelClient) {
        this.bookingRepository = bookingRepository;
        this.hotelClient = hotelClient;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking createBooking(Booking booking) {
        if (booking.getHotelId() == null || booking.getRoomId() == null) {
            throw new IllegalArgumentException("hotelId and roomId required");
        }

        Map<String,Object> resp = hotelClient.isRoomAvailable(
                booking.getHotelId(), booking.getRoomId(),
                booking.getCheckInDate(), booking.getCheckOutDate()
        );

        boolean available = false;
        if (resp != null && resp.containsKey("available")) {
            Object v = resp.get("available");
            available = (v instanceof Boolean) ? (Boolean)v : Boolean.parseBoolean(String.valueOf(v));
        }

        if (!available) throw new IllegalStateException("Room not available");

        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
