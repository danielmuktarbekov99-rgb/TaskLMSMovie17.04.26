package repository.repositoryimpl;

import config.HibernateConfig;
import entity.Movie;
import enums.Genre;
import jakarta.persistence.EntityManager;
import repository.MovieRepository;

import java.util.List;

public class MovieRepositoryImpl implements MovieRepository {
    EntityManager entityManager = HibernateConfig.getEntityManager();

    @Override
    public void saveMovie(Movie movie) {
        entityManager.getTransaction().begin();
        entityManager.persist(movie);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public Movie movieFindById(Long id) {
        entityManager.getTransaction().begin();
        Movie movie = entityManager.find(Movie.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return movie;
    }

    @Override
    public List<Movie> movieFindAll() {
        entityManager.getTransaction().begin();
        List<Movie> movies = entityManager.createQuery("select m from Movie m ", Movie.class).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return movies;
    }

    @Override
    public void updateMovie(Long id, Movie movie) {
entityManager.getTransaction().begin();
 Movie movie1 = entityManager.find(Movie.class, id);
 movie1.setTitle(movie.getTitle());
 movie1.setGenre(movie.getGenre());
 movie1.setRating(movie.getRating());
 entityManager.merge(movie1);
 entityManager.getTransaction().commit();
 entityManager.close();

    }

    @Override
    public void deleteMovie(Long id) {
        entityManager.getTransaction().begin();
        Movie movie = entityManager.find(Movie.class, id);
        entityManager.remove(movie);
        entityManager.getTransaction().commit();
    }

    @Override
    public List<Movie> movieFindByGenre(String genre) {
        entityManager.getTransaction().begin();
        Genre genreEnum = Genre.valueOf(genre.toUpperCase());
       List<Movie>movies= entityManager.createQuery("select m from Movie m where m.genre = :genre", Movie.class).setParameter("genre",genreEnum).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return movies;
    }

    @Override
    public List<Movie> movieFindByRatingGreaterThan(double rating) {
        entityManager.getTransaction().begin();
      List<Movie> movies = entityManager.createQuery("select m from Movie m where m.rating>:rating    ", Movie.class).setParameter("rating",rating).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return movies;
    }

    @Override
    public List<Movie> movieFindByTitleContains(String keyword) {
        entityManager.getTransaction().begin();
        List<Movie> movies = entityManager.createQuery(
                        "SELECT m FROM Movie m WHERE m.title ILIKE :word", Movie.class)
                .setParameter("word", "%" + keyword + "%")
                .getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return movies;
    }
}
