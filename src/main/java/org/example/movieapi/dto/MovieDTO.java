package org.example.movieapi.dto;

import lombok.Data;

@Data
public class MovieDTO {
    private Long id;
    private String title;
    private String director;
    private Integer releaseYear;
    private String genre;
    private Double imdbRating;
}
