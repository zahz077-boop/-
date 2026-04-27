package ex03;

import movies.Movie;

import java.io.File;
import java.io.IOException;
import java.util.List;

public abstract class MovieWriter {

    public abstract void saveMovies(List<Movie> movies, File file) throws IOException;
}
