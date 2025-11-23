package org.example.movieapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Director is required")
    private String director;

    @Min(value = 1888, message = "Release year seems invalid")
    private Integer releaseYear;

    private String genre;

    @DecimalMin(value = "0.0", inclusive = true, message = "IMDb rating must be >= 0.0")
    @DecimalMax(value = "10.0", inclusive = true, message = "IMDb rating must be <= 10.0")
    private Double imdbRating;

    public Movie(String title, String director, Integer releaseYear, String genre, Double imdbRating) {
           this.title = title;
           this.director = director;
           this.releaseYear = releaseYear;
           this.genre = genre;
           this.imdbRating = imdbRating;
    }

    public Movie() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "Title is required") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "Title is required") String title) {
        this.title = title;
    }

    public @NotBlank(message = "Director is required") String getDirector() {
        return director;
    }

    public void setDirector(@NotBlank(message = "Director is required") String director) {
        this.director = director;
    }

    public @Min(value = 1888, message = "Release year seems invalid") Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(@Min(value = 1888, message = "Release year seems invalid") Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public @DecimalMin(value = "0.0", inclusive = true, message = "IMDb rating must be >= 0.0") @DecimalMax(value = "10.0", inclusive = true, message = "IMDb rating must be <= 10.0") Double getImdbRating() {
        return imdbRating;
    }

    public void setImdbRating(@DecimalMin(value = "0.0", inclusive = true, message = "IMDb rating must be >= 0.0") @DecimalMax(value = "10.0", inclusive = true, message = "IMDb rating must be <= 10.0") Double imdbRating) {
        this.imdbRating = imdbRating;
    }
}
