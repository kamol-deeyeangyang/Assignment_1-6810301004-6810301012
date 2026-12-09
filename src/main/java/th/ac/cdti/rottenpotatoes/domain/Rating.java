package th.ac.cdti.rottenpotatoes.domain;

/** The MPAA rating of a movie, with the label shown to users. */
public enum Rating {
  G("G"), PG("PG"), PG13("PG-13"), R("R"), NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  public String label() {
    return label;
  }

  /**
   * Finds the rating with the given label.
   *
   * @param label a label such as {@code "PG-13"}
   * @return the matching rating
   * @throws IllegalArgumentException if no rating has that label
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
