package model;

public class Movie {
    private final String movieId;
    private final String title;
    private final int durationInMinutes;
    private final String genre;

    public Movie(String movieId, String title, int durationInMinutes, String genre) {
        this.movieId = movieId;
        this.title = title;
        this.durationInMinutes = durationInMinutes;
        this.genre = genre;
    }

    public String getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public int getDuration() { return durationInMinutes; }
    public String getGenre() { return genre; }
}
