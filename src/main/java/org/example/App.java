package org.example;
import config.HibernateConfig;
import entity.Movie;
import enums.Genre;
import service.MovieService;
import service.serviceimpl.MovieServiceImpl;

public class App {
    public static void main( String[] args ) {
///                 CONFIG
//     System.out.println(HibernateConfig.getEntityManager());
///    CRUD         MOVIE
       MovieService movieService = new MovieServiceImpl();
/////    SAVE
//        movieService.saveMovie(new Movie("The Hangover", Genre.COMEDY, 7.7));
//        movieService.saveMovie(new Movie("The Conjuring", Genre.HORROR, 7.5));
//        movieService.saveMovie(new Movie("John Wick", Genre.ACTION, 8.2));
/////    FindById
//       System.out.println(movieService.movieFindById(1L));
/////     FindAll
//        System.out.println(movieService.movieFindAll());
/////     UPDATE
//        movieService.updateMovie(1L,new Movie("CRID 2",Genre.ACTION,4.7));
/////     DELETE
//        movieService.deleteMovie(1L);

/////      FindByGenre
//        System.out.println(movieService.movieFindByGenre(String.valueOf(Genre.HORROR)));
/////     FindByRating
//        System.out.println(movieService.movieFindByRatingGreaterThan(3.0));
/////     FindByTitle
//        System.out.println(movieService.movieFindByTitleContains("T"));


    }
}
