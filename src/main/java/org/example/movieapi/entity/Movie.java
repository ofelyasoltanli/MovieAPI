package org.example.movieapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name = "movies")
@Data
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Director is required")
    private String director;

    @Min(value = 1888, message = "Release year seems invalid")
    @NotNull(message = "Release year is required")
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


}
