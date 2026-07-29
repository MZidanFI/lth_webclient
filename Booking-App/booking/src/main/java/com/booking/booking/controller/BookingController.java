package com.booking.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.booking.booking.service.BookingService;
import com.booking.booking.model.Booking;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class BookingController {
    @Autowired
    private BookingService bs;

    @GetMapping("/getOrder")
    public Flux<String> getAllData() {
        return bs.getBookingService();
    }

    @PostMapping("/addOrder")
    public Mono<String> createCombinedData(@RequestBody Booking request) {
        return bs.createCombined(request);
    }
}