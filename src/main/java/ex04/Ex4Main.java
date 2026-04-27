package ex04;

import movies.Movie;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Ex4Main {

    public static void main(String[] args) throws IOException {
        List<Movie> movies = Arrays.asList(
                new Movie("The Shawshank Redemption", 1994, 9.3),
                new Movie("The Godfather", 1972, 9.2),
                new Movie("Pulp Fiction, Director's Cut", 1994, 8.9),
                new Movie("He said \"hello\"", 2001, 7.5)
        );

        File file = new File("movies.csv");

        Ex4MovieWriter writer = new Ex4MovieWriter();
        writer.saveMovies(movies, file);
        System.out.println("Wrote " + movies.size() + " movies to " + file.getAbsolutePath());

        Ex4MovieReader reader = new Ex4MovieReader();
        List<Movie> loaded = reader.loadMovies(file);
        System.out.println("Loaded " + loaded.size() + " movies:");
        for (Movie movie : loaded) {
            System.out.println("  " + movie);
        }
    }
}
