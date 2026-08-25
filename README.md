# Data Structures & Abstractions — CSE 123

Three programming assignments from **CSE 123 (Data Structures and Object-
Oriented Design)**, University of Washington, Fall 2023 — a singly-linked
commit-history data structure with a nontrivial merge algorithm, an
abstract-class task hierarchy for a text-based challenge game, and an
interface-based implementation of a simple strategy game.

## What's here

### `mini-git/`

A simplified version-control system. `Repository.java` implements commit
history as a singly-linked list of `Commit` nodes (head = most recent),
supporting `commit`, `drop` (remove a commit by id from anywhere in the
history, not just the head), `getHistory(n)` (most recent n commits), and
`synchronize` — a merge-by-timestamp operation that interleaves two
repositories' commit histories into one, chronologically ordered, while
emptying the other repository. `Client.java` is the provided interactive
test harness; `RepositoryTest.java` is the provided JUnit test scaffold plus
two additional tests (`testDropNullTargetId`, `testSynchronizeEmptyOtherRepo`)
added to it, per the assignment's own "add additional unit tests" TODO.

### `survivor-challenge/`

An abstract `Task` base class with four concrete task types representing
different ways a "challenge course" task can be completed: `EnduranceTask`
(repeat one action N times), `PrecisionTask` (perform an ordered sequence of
specific actions), `PuzzleTask` (request hints, then submit a solution
string), and `StrengthTask` (repeat a named exercise N times — implemented
by extending `EnduranceTask` rather than `Task` directly, reusing its
`type`/`duration` fields; see [Known limitations](#known-limitations)).
`Client.java` is the provided driver that runs a sequence of tasks
end-to-end via a console menu.

### `abstract-strategy-games/`

`PaperTennis.java` implements the `AbstractStrategyGame` interface: a
bidding game where two players each start with a score of 50, bid part of
their score each round, and the higher bidder pushes a shared game piece one
step toward the other player; the game ends when a player's score hits 0 or
the piece moves past ±2. `AbstractStrategyGame.java` (the interface) and
`Client.java` (the game-loop driver) were provided by the course.
**`TicTacToe.java`, also referenced by this assignment, is deliberately
excluded** — it's a staff/TA-provided reference implementation, not student
work, and the assignment spec explicitly prohibits submitting it as one's
own.

## What's original vs. course-provided

The course provided the `Task` abstract class, the `AbstractStrategyGame`
interface, and all three `Client.java` driver/test-harness files (each with
a single TODO for the student to wire in their own class — e.g.
`abstract-strategy-games/Client.java`'s `new PaperTennis()` construction,
and `survivor-challenge/Client.java`'s added `StrengthTask`). The
`RepositoryTest.java` test scaffold and its first two tests were also
provided. Everything else — `Repository.java` in full, all four `Task`
subclasses, `PaperTennis.java`, and the two additional JUnit tests in
`RepositoryTest.java` — is the student's own work.

## Known limitations

- **`Repository`'s `size` field is dead code.** `synchronize` updates
  `this.size`/`other.size`, but `getRepoSize()` always recomputes the count
  by walking the linked list from `head`, so the `size` field has no actual
  effect on any returned value. Kept exactly as submitted rather than
  silently removed.
- **`StrengthTask` extends `EnduranceTask`** (a concrete class) rather than
  extending `Task` directly and implementing its own fields — it reuses
  `EnduranceTask`'s public `type`/`duration` fields via inheritance. This
  works correctly (the course's test client completes `StrengthTask`
  instances as expected), but it's a somewhat unusual class-hierarchy choice
  worth knowing about if you're reading this as a design example rather than
  just running it.
- No AI-assistance disclosure tags were found in any of these files' headers
  — nothing to report there.

## Running this code

Each folder is a standalone Java project with a `Client.java` entry point
(`mini-git/`'s console-driven repository manager, `survivor-challenge/`'s
task-course runner, `abstract-strategy-games/`'s two-player game loop).
Compile and run with a JDK:

```
javac *.java
java Client
```

`mini-git/RepositoryTest.java` additionally needs JUnit 5 (`org.junit.jupiter`)
on the classpath to run.

## License

MIT — see [LICENSE](LICENSE).
