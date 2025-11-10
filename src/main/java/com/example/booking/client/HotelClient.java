package com.example.booking.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "hotel-service")
public interface HotelClient {

    @GetMapping("/api/hotels/{hotelId}/rooms/{roomId}/available")
    Map<String, Object> isRoomAvailable(
            @PathVariable("hotelId") Long hotelId,
            @PathVariable("roomId") Long roomId,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to
    );
}
