package ra.session04.controller;

import org.springframework.web.bind.annotation.*;
import ra.session04.model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private List<Movie> movies = new ArrayList<>();

    public MovieController() {

        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
    }

    // Bài 1 - Lấy toàn bộ danh sách phim
    @GetMapping
    public List<Movie> getMovies() {
        return movies;
    }

    // Bài 3 - Lấy chi tiết phim theo ID
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {

        return movies.stream()
                .filter(movie -> movie.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    // Bài 3 - Lọc phim theo thể loại
    @GetMapping("/search")
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre) {

        return movies.stream()
                .filter(movie ->
                        movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}