package ex04;

import ex03.MovieWriter;
import movies.Movie;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Ex4MovieWriter extends MovieWriter {

    @Override
    public void saveMovies(List<Movie> movies, File file) throws IOException {
        try (PrintWriter writer = new PrintWriter(file)) {
            for (Movie movie : movies) {
                writer.print(escape(movie.getTitle()));
                writer.print(',');
                writer.print(movie.getYear());
                writer.print(',');
                writer.println(movie.getRating());
            }
        }
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        boolean mustQuote = value.indexOf(',') >= 0
                || value.indexOf('"') >= 0
                || value.indexOf('\n') >= 0
                || value.indexOf('\r') >= 0;
        if (!mustQuote) {
            return value;
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
