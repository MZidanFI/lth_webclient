package com.pengguna.pengguna.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.pengguna.pengguna.model.Pengguna;

public interface PenggunaRepository extends MongoRepository<Pengguna, String> {

}
