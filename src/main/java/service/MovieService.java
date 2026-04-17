package service;

import entity.Movie;

import java.util.List;

public interface MovieService {

    void saveMovie(Movie movie);
    Movie movieFindById(Long id);
    List<Movie> movieFindAll();
    void updateMovie(Long id, Movie movie);
    void deleteMovie(Long id);
    List<Movie> movieFindByGenre(String genre);
    List<Movie> movieFindByRatingGreaterThan(double rating);
    List<Movie> movieFindByTitleContains(String keyword);


}
