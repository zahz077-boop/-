package ex04;

import ex03.MovieReader;
import movies.Movie;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex4MovieReader extends MovieReader {

    @Override
    public List<Movie> loadMovies(File file) throws IOException {
        List<Movie> movies = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.isEmpty()) {
                    continue;
                }
                movies.add(parseLine(line));
            }
        }
        return movies;
    }

    private static Movie parseLine(String line) {
        List<String> fields = splitCsv(line);
        if (fields.size() < 3) {
            throw new IllegalArgumentException("Malformed CSV row: " + line);
        }
        String title = fields.get(0);
        int year = Integer.parseInt(fields.get(1).trim());
        double rating = Double.parseDouble(fields.get(2).trim());
        return new Movie(title, year, rating);
    }

    private static List<String> splitCsv(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(c);
                }
            } else {
                if (c == ',') {
                    fields.add(current.toString());
                    current.setLength(0);
                } else if (c == '"' && current.length() == 0) {
                    inQuotes = true;
                } else {
                    current.append(c);
                }
            }
        }
        fields.add(current.toString());
        return fields;
    }
}
