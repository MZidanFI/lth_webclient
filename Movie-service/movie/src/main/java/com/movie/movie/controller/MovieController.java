package com.movie.movie.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.movie.movie.model.Movie;
import com.movie.movie.repository.MovieRepository;

@RestController
@RequestMapping("/movie")

public class MovieController {
    @Autowired
    private MovieRepository mr;

    @GetMapping
    public List<Movie> all() {
        return mr.findAll();
    }

    @GetMapping("/id")
    public Optional<Movie> getMovieById(@RequestParam String id) {
        return mr.findById(id);
    }

    @PostMapping
    public Movie create(@RequestBody Movie movie) {
        return mr.save(movie);
    }

    @PutMapping("/update")
    public @ResponseBody boolean updateById(@RequestBody Movie mv) {
        // tahap 1
        if (mr.existsById(mv.getId())) {
            @SuppressWarnings("null")
            // tahap 2
            // bentuk umum: ModelKaryawan mk2 = new ModelKaryawan();
            Movie mv2 = mr.findById(mv.getId()).get();
            mv2.setJudul(mv2.getJudul());
            mv2.setKodeJadwal(mv2.getKodeJadwal());
            mv2.setNomorKursi(mv2.getNomorKursi());
            mv2.setStatus(mv.getStatus());
            mr.save(mv2);
            return true;
        } else {
            return false;
        }
    }

}
