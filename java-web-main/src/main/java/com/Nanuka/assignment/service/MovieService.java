package com.Nanuka.assignment.service;

import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class MovieService {

    @Cacheable("movies")
    public List<String> findFeaturedMovies() {
        return List.of("Inception", "Interstellar", "Avatar");
    }

    @CacheEvict(value = "movies", allEntries = true)
    public void refreshFeaturedMovies() {
    }
}
