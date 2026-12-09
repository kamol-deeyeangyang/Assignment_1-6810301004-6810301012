package th.ac.cdti.rottenpotatoes.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** An unmodifiable list of movies with queries over it. */
public final class MovieCatalog {
  private final List<Movie> movies;

  /**
   * Creates a catalog holding a copy of the given movies.
   *
   * @param movies the movies of the catalog
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /**
   * Returns the movies with the given rating, ordered by title.
   *
   * @param rating the rating to keep
   * @return the matching movies, ordered by title ignoring case
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted().toList();   // ใช้ compareTo ของ Movie
  }

  /**
   * Returns every title, ordered alphabetically ignoring case.
   *
   * @return the sorted titles
   */
  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /**
   * Returns the newest movies by release date.
   *
   * @param limit the most movies to return
   * @return at most {@code limit} movies, newest first
   */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit).toList();
  }

  /**
   * Finds all movies that have the given rating.
   *
   * @param rating the rating to search for, or {@code null} to get every movie
   * @return a list of the matching movies, sorted by title for a consistent display
   */
  public List<Movie> findByRating(Rating rating) {
    List<Movie> result = new ArrayList<>();
    if (rating == null) {
      // No filter requested: return everything so the caller never gets a surprise.
      result.addAll(movies);
      return result;
    }
    for (Movie movie : movies) {
      if (movie.rating().label().equals(rating.label())) {
        result.add(movie);
      }
    }
    // Keep the same order as byRating so both methods look the same on the page.
    result.sort(Comparator.comparing(Movie::title, String.CASE_INSENSITIVE_ORDER));
    return result;
  }

  /**
   * Finds a movie by title, ignoring case.
   *
   * @param title the title to look for
   * @return the first movie with that title, or empty if there is none
   */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}
