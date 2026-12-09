package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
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
   * Returns the movies that have exactly the given rating.
   *
   * <p>Contract (committed before any implementation, A1):
   *
   * <ul>
   *   <li>The result contains every movie whose {@link Movie#rating()} equals {@code rating} and
   *       no other movie.
   *   <li>The result keeps the catalogue order, that is the order the movies were given to the
   *       constructor. It is not sorted.
   *   <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set} on it throw
   *       {@link UnsupportedOperationException}.
   *   <li>When no movie has the rating, the result is an empty list, never {@code null}.
   *   <li>A {@code null} rating throws {@link NullPointerException} whose message names the
   *       parameter {@code rating}.
   * </ul>
   *
   * @param rating the rating to match
   * @return an unmodifiable list of the matching movies in catalogue order, empty when none
   * @throws NullPointerException if {@code rating} is {@code null}
   * @see #byRating(Rating) the same filter, sorted by title
   */
  public List<Movie> findByRating(Rating rating) {
    Objects.requireNonNull(rating, "rating");
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .toList();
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
