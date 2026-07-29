package com.pengguna.pengguna.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pengguna.pengguna.model.Pengguna;
import com.pengguna.pengguna.repository.PenggunaRepository;

@RestController
@RequestMapping("/user")
public class PenggunaController {
    @Autowired
    private PenggunaRepository ur;

    @GetMapping
    public List<Pengguna> findAll() {
        return ur.findAll();
    }

    @PostMapping
    public Pengguna createUser(@RequestBody Pengguna user) {
        return ur.save(user);
    }

    @GetMapping("/id")
    public Optional<Pengguna> findById(@RequestParam String id) {
        return ur.findById(id);
    }

}