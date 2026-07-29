package com.booking.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.booking.booking.service.PenggunaService;
import com.booking.booking.model.Pengguna;

@RestController
public class PenggunaController {
    @Autowired
    PenggunaService us;

    @GetMapping("/all-user")
    public Flux<Pengguna> allUsers() {
        return us.getPengguna();
    }

    @PostMapping("/add-user")
    public Mono<Pengguna> addUser(@RequestBody Pengguna user) {
        return us.createPengguna(user);
    }
}