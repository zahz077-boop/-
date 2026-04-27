package ex03;

import movies.Movie;

import java.io.File;
import java.io.IOException;
import java.util.List;

public abstract class MovieReader {

    public abstract List<Movie> loadMovies(File file) throws IOException;
}
