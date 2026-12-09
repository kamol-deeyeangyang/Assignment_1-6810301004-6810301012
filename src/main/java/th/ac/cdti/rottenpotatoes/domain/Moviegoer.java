package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/** A registered user of Rotten Potatoes. */
public record Moviegoer(String name, String email) {

  /**
   * Creates a moviegoer.
   *
   * @throws NullPointerException if name or email is null
   * @throws IllegalArgumentException if the name is blank or the email has no {@code @}
   */
  public Moviegoer {                      // compact constructor
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
