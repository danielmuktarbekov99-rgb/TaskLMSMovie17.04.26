package entity;

import enums.Genre;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "movies")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "movie_gen")
    @SequenceGenerator(name = "movie_gen",sequenceName = "movie_seq",allocationSize=1)
    Long id;
    String title;
    Genre genre;
    double rating;

    public Movie(String title, Genre genre, double rating) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
    }
}
