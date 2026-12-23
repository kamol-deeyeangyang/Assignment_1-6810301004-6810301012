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

## Traceability

From the customer's words to the code. Sources: [intent](docs/intent/movie-filter.md), [story cards](docs/lofi/rp-stories.jpg), [filter screen](docs/lofi/rp-filter.jpg), [MovieSteps](src/test/java/th/ac/cdti/rottenpotatoes/acceptance/MovieSteps.java) (steps), [MovieCatalog](src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java) (code), [MovieCatalogTest](src/test/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalogTest.java) (unit tests).

| Story | From | Scenario | Step and method | Unit test |
|---|---|---|---|---|
| A01-3 filter by rating | Card 1 | [movie_filter.feature](src/test/resources/features/movie_filter.feature): happy and sad path | `filterMoviesByRating` calls `byRating` | `byRatingFiltersAndSortsByTitle` |
| A01-4 sort movies | Card 2 | [movie_sort.feature](src/test/resources/features/movie_sort.feature): newest first, empty catalog | `sortMoviesNewestFirst` calls `newestFirst`; `sortMoviesAlphabetically` calls `titlesSorted` | `newestFirstKeepsOnlyTheLimit`, `titlesSortedIgnoresCase` |
| A01-5 find by rating, catalog order | [A1 contract](docs/A1.md) | None | `findByRating`, no step | 5 tests named `findByRating...` |
| A01-6 find by title | Lab L2 code; story written later | None | `findByTitle`, no step | `findByTitleIgnoresCase`, `findByTitleIsEmptyWhenMissing` |
| A01-7 newest movies only | Lab L2 code; story written later | None for the limit | `newestFirst`, no step for the limit | `newestFirstKeepsOnlyTheLimit` |
| A01-8 "No movies with this rating" | Card 3, screen 3 | Partial: the filter sad path checks only the empty list | No code yet for the message | None |
| A01-18 newest first within a rating | Intent, Proposed outcome | None | No code yet | None |
| A01-19 clear the filter | "Show all" on the screen | None | No code yet | None |
| A01-20 movie details | Draft, no customer request found | None | No code yet | None |
| A01-21 several ratings | Draft, against the proxy's answer ([L3.md](docs/L3.md)) | None | No code yet | None |
| A01-22 number of matches | Draft, no customer request found | None | No code yet | None |
| A01-23 between two dates | Draft, no customer request found | None | No code yet | None |

- **Known gap:** the intent asks for the filtered movies newest first, but `byRating` orders them by title. A01-18 covers this.
- **Order in time:** `byRating`, `newestFirst`, `titlesSorted` and `findByTitle` come from Lab L2, before the intent. Lab L3 added the scenarios and steps that connect the customer's words to them.

## Prioritization

**Draft: the team has not agreed this order and the customer proxy has not confirmed it.** The same priorities are set on the [Jira board](https://kamoldeeyeangyang.atlassian.net/jira/software/projects/A01/boards/34).

| Order | Priority | Stories | Points | Why |
|---|---|---|---|---|
| 1 | High | [A01-3](https://kamoldeeyeangyang.atlassian.net/browse/A01-3) filter by rating, [A01-4](https://kamoldeeyeangyang.atlassian.net/browse/A01-4) sort, [A01-5](https://kamoldeeyeangyang.atlassian.net/browse/A01-5) find by rating in catalog order, [A01-18](https://kamoldeeyeangyang.atlassian.net/browse/A01-18) newest first within a rating | 2 + 2 + 3 + 2 | The proxy confirmed A01-3 and A01-4. A01-5 is the A1 task; its story is still a draft. A01-18 is asked for in the [intent](docs/intent/movie-filter.md) but is not started, so it is the next one to do |
| 2 | Medium | [A01-6](https://kamoldeeyeangyang.atlassian.net/browse/A01-6) find by title, [A01-7](https://kamoldeeyeangyang.atlassian.net/browse/A01-7) newest movies only | 1 + 1 | Small; the code exists and only the feature files are missing |
| 3 | Low | [A01-8](https://kamoldeeyeangyang.atlassian.net/browse/A01-8), [A01-19](https://kamoldeeyeangyang.atlassian.net/browse/A01-19), [A01-20](https://kamoldeeyeangyang.atlassian.net/browse/A01-20), [A01-22](https://kamoldeeyeangyang.atlassian.net/browse/A01-22), [A01-23](https://kamoldeeyeangyang.atlassian.net/browse/A01-23) | 1 + 1 + 2 + 1 + 2 | Drafts that wait for the proxy. The proxy confirmed the message of A01-8 on card 3, but it needs the web page |
| Ask first | Low | [A01-21](https://kamoldeeyeangyang.atlassian.net/browse/A01-21) choose several ratings | 3 | The proxy decided on one rating at a time ([L3.md](docs/L3.md)) |

Total: 12 stories, 21 points. Points are proposals.

**Velocity, Sprint 1 (23 Dec 2026 to 6 Jan 2027): 0 so far.** Only stories that the customer proxy accepts count. Three stories (7 points) are delivered and wait for acceptance.

## Risk management

**Draft: the team has to review the scores and choose the owners.**

Score = likelihood x impact, with Low = 1, Medium = 2, High = 3. Risks that score 6 or more are above the cut line and need a plan.

| # | Risk | Likelihood | Impact | Score | Mitigation | Owner |
|---|---|---|---|---|---|---|
| 1 | AI or sample tests pass while the code breaks the contract, as happened with the A1 draft | Medium (2) | High (3) | **6** | Write the contract first, then write tests from the contract | TBD |
| 2 | A rating from a URL is not valid. Today ratings come only from our own code ([A1.md](docs/A1.md)) | Medium (2) | High (3) | **6** | Validate the input and add a sad-path test when the web page is added | TBD |
| 3 | Users see an empty list with no explanation, because the message is not built | High (3) | Medium (2) | **6** | Build the message with the web page and add a scenario | TBD |
| | **Cut line: plans are needed above this row** | | | | | |
| 4 | CI stays green when coverage is below 60%, because `haltOnFailure` is `false` in `pom.xml` | Medium (2) | Medium (2) | 4 | Set it to `true`, or read the coverage report in every PR | TBD |
| 5 | `byRating` (sorted by title) and `findByRating` (catalog order, rejects null) are confused. The filter feature tests only `byRating` | Medium (2) | Medium (2) | 4 | Choose one for the web page and test that one in the feature | TBD |

Risks 1 to 3 have the same score. Risk 1 comes first because it already happened.

### Plans for the risks above the cut line

| # | Prevent | Watch for | If it happens |
|---|---|---|---|
| 1 | Commit the contract before any code. Compare each test with the contract | A pull request where code and tests arrive together with no contract commit before them | Restore the contract, write tests from it, then fix the code, as in [pull request #2](https://github.com/kamol-deeyeangyang/Assignment_1-6810301004-6810301012/pull/2) |
| 2 | Convert the text with `Rating.fromLabel`, which rejects unknown labels | A web request that reaches the catalog without this check | Return a clear error to the user and add the failing value as a test |
| 3 | Build [A01-8](https://kamoldeeyeangyang.atlassian.net/browse/A01-8) together with the web page | A page that shows an empty list and no text | Add the message and a scenario before the story is accepted |

## AI use

- **Storyboards (2026-12-08):** Claude Code (Claude Opus 5.5) made text drafts of two storyboards. We checked them against the stories and drew the final pictures by hand.
- **findByRating (2026-12-22):** the first draft and 2 tests were the instructor's sample. Claude Code helped with test skeletons, critique sheet wording, joining our reflection answers into sentences, the log row, formatting and checking.
- **How we checked findByRating:** 4 tests from the contract; 3 failed on the draft. We rejected the draft's method body and null test, and kept 1 test and the `@see` idea.

- **README and Jira board (2026-12-23):** Claude Code drafted this README, the traceability table, the priorities, the risk scores and plans, and the wording and points of the stories marked `draft-needs-team-review` in Jira. The team still has to review them, and the customer proxy has not confirmed those stories.
- **Lab L3 requirements:** the AI use for the story drafts is recorded in [docs/L3.md](docs/L3.md).

Details: [docs/AI_LOG.md](docs/AI_LOG.md) and [docs/A1.md](docs/A1.md).

## References

<!-- TODO: add at least 2 sources that you have opened yourselves. Delete this comment after. -->

1. **TODO:** author, title, year, link or page, date opened, and what we used it for
2. **TODO:** author, title, year, link or page, date opened, and what we used it for
