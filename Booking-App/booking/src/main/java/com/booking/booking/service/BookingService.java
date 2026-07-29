package com.booking.booking.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.booking.booking.model.Booking;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookingService {
    private WebClient webClient;

    public BookingService() {
        this.webClient = WebClient.create();
    }

    public Flux<String> getBookingService() {
        Mono<String> users = webClient.get()
                .uri("http://localhost:67/user")
                .retrieve()
                .bodyToMono(String.class);

        Mono<String> barang = webClient.get()
                .uri("http://localhost:68/movie")
                .retrieve()
                .bodyToMono(String.class);

        Mono<String> order = webClient.get()
                .uri("http://localhost:69/order")
                .retrieve()
                .bodyToMono(String.class);

        return Flux.merge(users, barang, order); // non-blocking merge
    }

    public Mono<String> createCombined(Booking request) {
        Mono<String> createUser = webClient.post()
                .uri("http://localhost:69/order")
                .bodyValue(Map.of("userEmail", request.getUserEmail(), "movieId", request.getMovieId()))
                .retrieve()
                .bodyToMono(String.class);

        Mono<String> createOrder = webClient.put()
                .uri("http://localhost:68/movie/update")
                .bodyValue(Map.of("id", request.getMovieId(), "status", "Booked"))
                .retrieve()
                .bodyToMono(String.class);

        // Jalankan paralel dan gabungkan hasil
        return Mono.zip(createUser, createOrder)
                .map(tuple -> "User: " + tuple.getT1() + ", Order Status: " + tuple.getT2());
    }
}