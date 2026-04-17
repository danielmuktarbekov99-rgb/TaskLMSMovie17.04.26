package service.serviceimpl;

import config.HibernateConfig;
import entity.Movie;
import repository.MovieRepository;
import repository.repositoryimpl.MovieRepositoryImpl;
import service.MovieService;

import java.util.List;

public class MovieServiceImpl implements MovieService {
    MovieRepository movieRepository = new MovieRepositoryImpl();

    @Override
    public void saveMovie(Movie movie) {
        movieRepository.saveMovie(movie);

    }

    @Override
    public Movie movieFindById(Long id) {
        return movieRepository.movieFindById(id);
    }

    @Override
    public List<Movie> movieFindAll() {
        return movieRepository.movieFindAll();
    }

    @Override
    public void updateMovie(Long id, Movie movie) {
movieRepository.updateMovie(id, movie);
    }

    @Override
    public void deleteMovie(Long id) {
movieRepository.deleteMovie(id);
    }

    @Override
    public List<Movie> movieFindByGenre(String genre) {
        return movieRepository.movieFindByGenre(genre);

    }

    @Override
    public List<Movie> movieFindByRatingGreaterThan(double rating) {
        return movieRepository.movieFindByRatingGreaterThan(rating);
    }

    @Override
    public List<Movie> movieFindByTitleContains(String keyword) {
        return movieRepository.movieFindByTitleContains(keyword);
    }
}
