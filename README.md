# Rotten Potatoes: Movie Filter and Sort (Assignment 1)

[![ci](https://github.com/kamol-deeyeangyang/Assignment_1-6810301004-6810301012/actions/workflows/ci.yml/badge.svg)](https://github.com/kamol-deeyeangyang/Assignment_1-6810301004-6810301012/actions/workflows/ci.yml)

310-2205 Software Engineering, semester 2/2569.
Team: [kamol-deeyeangyang](https://github.com/kamol-deeyeangyang) and [Tigger-TH](https://github.com/Tigger-TH).

## Vision

The movie list is too long to browse easily, so parents must open and check movies one by one. We let users choose a rating (G, PG, PG-13, R or NC-17) to filter the catalog themselves, and see the newest movies first. It is for parents first, then every moviegoer. It needs no login and stores no personal data. Full text: [docs/intent/movie-filter.md](docs/intent/movie-filter.md).

## Links

- [Jira board](https://kamoldeeyeangyang.atlassian.net/jira/software/projects/A01/boards/34)
- [Pull request #2: findByRating](https://github.com/kamol-deeyeangyang/Assignment_1-6810301004-6810301012/pull/2) and its [critique sheet](docs/A1.md)
- Features: [movie_filter.feature](src/test/resources/features/movie_filter.feature), [movie_sort.feature](src/test/resources/features/movie_sort.feature)
- Lo-Fi: [filter screen](docs/lofi/rp-filter.jpg), [story cards](docs/lofi/rp-stories.jpg)
- Code: [MovieCatalog.java](src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java)

## Run the tests

You need JDK 25 (check with `java -version`). You do not need to install Maven.

```powershell
.\mvnw.cmd -B verify   # Windows
```

```bash
./mvnw -B verify       # macOS / Linux
```

This runs the unit tests and the Cucumber features. The coverage report is `target/site/jacoco/index.html`.

## Status

| Item | Code | Unit test | Feature scenario |
|---|---|---|---|
| Filter by rating | Yes | Yes | Yes |
| Sort newest first | Yes | Yes | Yes |
| Sort by title | Yes | Yes | Empty catalog only |
| Limit the list to the newest N movies | Yes | Yes | No |
| Find by title | Yes | Yes | No |
| "No movies with this rating" message | No | No | No (only the empty list is checked) |
| Web page | No | No | No |

## Risks

**Draft: team to review**

| Risk | Likelihood | Impact | Mitigation | Owner |
|---|---|---|---|---|
| CI stays green when coverage is below 60%, because `haltOnFailure` is `false` in `pom.xml` | Medium | Medium | Set it to `true`, or read the coverage report in every PR | TBD |
| `byRating` (sorted by title) and `findByRating` (catalog order, rejects null) are confused. The filter feature tests only `byRating` | Medium | Medium | Choose one for the web page and test that one in the feature | TBD |
| Users see an empty list with no explanation, because the message is not built | High | Medium | Build the message with the web page and add a scenario | TBD |
| A rating from a URL is not valid. Today ratings come only from our own code ([A1.md](docs/A1.md)) | Medium | High | Validate the input and add a sad-path test when the web page is added | TBD |
| AI or sample tests pass while the code breaks the contract, as happened with the A1 draft | Medium | High | Write the contract first, then write tests from the contract | TBD |

## AI use

- **Storyboards (2026-12-08):** Claude Code (Claude Opus 5.5) made text drafts of two storyboards. We checked them against the stories and drew the final pictures by hand.
- **findByRating (2026-12-22):** the first draft and 2 tests were the instructor's sample. Claude Code helped with test skeletons, critique sheet wording, joining our reflection answers into sentences, the log row, formatting and checking.
- **How we checked findByRating:** 4 tests from the contract; 3 failed on the draft. We rejected the draft's method body and null test, and kept 1 test and the `@see` idea.

- **README and Jira board (2026-12-23):** Claude Code drafted this README, the risk table, and the wording and points of the stories marked `draft-needs-team-review` in Jira. The team still has to review them, and the customer proxy has not confirmed those stories.
- **Lab L3 requirements:** the AI use for the story drafts is recorded in [docs/L3.md](docs/L3.md).

Details: [docs/AI_LOG.md](docs/AI_LOG.md) and [docs/A1.md](docs/A1.md).

## References

<!-- TODO: add at least 2 sources that you have opened yourselves. Delete this comment after. -->

1. **TODO:** author, title, year, link or page, date opened, and what we used it for
2. **TODO:** author, title, year, link or page, date opened, and what we used it for
