package com.booking.booking.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.booking.booking.model.Pengguna;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PenggunaService {
    private final WebClient client = WebClient.create("http://localhost:67");

    public Flux<Pengguna> getPengguna() {
        return client.get().uri("/user")
                .retrieve()
                .bodyToFlux(Pengguna.class);
    }

    public Mono<Pengguna> createPengguna(Pengguna user) {
        return client.post()
                .uri("/user")
                .bodyValue(user)
                .retrieve()
                .bodyToMono(Pengguna.class);
    }
}