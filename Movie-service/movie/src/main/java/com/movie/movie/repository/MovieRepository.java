package com.movie.movie.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.movie.movie.model.Movie;

public interface MovieRepository extends MongoRepository<Movie, String> {

}
