package service;

import model.Movie;
import model.Show;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SearchService {
    private final List<Movie> movies = new ArrayList<>();
    private final List<Show> shows = new ArrayList<>();

    public void addMovie(Movie movie) { movies.add(movie); }
    public void addShow(Show show) { shows.add(show); }

    public List<Movie> searchMovies(String query) {
        return movies.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                             m.getGenre().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Show> searchShows(String movieId) {
        return shows.stream()
                .filter(s -> s.getMovie().getMovieId().equals(movieId))
                .collect(Collectors.toList());
    }
}
