# Job sequencing

A Java console program for the job sequencing problem: every job takes one time slot, has a deadline and earns a profit, and the goal is to pick the jobs that earn the most. It solves the problem with four algorithms so they can be compared on the same data.

Group assignment for UECS2453 Problem Solving with Data Structures and Algorithms at UTAR (2026). It uses only the Java standard library.

## Getting started

You need JDK 17 or newer. From this folder:

```
javac -d bin src/application/*.java
java -cp bin application.Program
```

Choose 1 and type a file name such as `data/jobs-small.txt`, or choose 2 to generate random jobs. Then pick an algorithm.

Each line in a data file is `id deadline profit`:

| File | Contents |
|---|---|
| `data/jobs-small.txt` | 5 jobs, quick with all four algorithms |
| `data/jobs-50.txt` | 50 jobs |
| `data/jobs-bad-rows.txt` | 22 rows, the last two broken on purpose to show the error messages |

Deadlines go up to 10,000. A job ID that is already used is skipped with a message.

Example with two jobs, `A 3 50` and `B 3 40`:

```
Final selected job:
Slot   Job ID     Deadline        Profit
1      (empty)
2      B          3               40.00
3      A          3               50.00

Total profit: $90.00
```

## The algorithms

`n` is the number of jobs and `d` is the latest deadline.

| Algorithm | Idea | Worst case | 50 jobs |
|---|---|---|---|
| Greedy | Take the highest profit first and put it in the latest free slot | O(n log n + n·d) | under 1 s |
| Dynamic programming | Sort by deadline and fill a table of best profit per slot | O(n log n + n·d) | under 1 s |
| Branch and bound | Take or skip each job, and stop when the free slots cannot earn enough to beat the best so far | O(2ⁿ·d) | under 1 s |
| Backtracking | Try every free slot for every job | O((d+1)ⁿ) | not practical |

The first three give 9101.28 on the 50 job file. Times are from one run and depend on the computer.

After the hand-in I tested it again with an AI tool and fixed what broke. Branch and bound was much slower in the version we handed in. Its limit added the profit of all jobs that were left, even with only one free slot, so it was too high to stop most paths: 2.5 billion calls for 50 jobs. It now adds only as many jobs as there are free slots, and needs 73.

Greedy is the best choice for this problem. It is always optimal when every job takes one slot, and it needs the least memory. Taking the *latest* free slot matters, because it leaves the early slots for jobs with tighter deadlines.

Dynamic programming needs a table of n by d, but the same idea can be extended to jobs of different lengths, where greedy can give a wrong answer. Backtracking has no shortcuts, which makes it slow but useful for checking the other three on small inputs.

## Design

![Class diagram](docs/class-diagram.jpg)

*Class diagram from the submitted report. `cleanList` is now `toSlotList`, which also keeps empty slots.*

- `JobSequenceAlgorithm` is the interface for all four algorithms, so the menu treats them the same way. Shared steps are in `BaseAlgorithm`.
- `JobProvider` hides where the jobs come from, a file or the random generator.
- `Job` overrides `equals` and `hashCode`, so unselected jobs are found with a `HashSet` instead of searching the result list for every job.
- Bad rows in a file are reported with their line number and skipped.

## Checking it

`test/AlgorithmChecks.java` compares the four algorithms on the sample files and on 5,000 random lists of up to 8 jobs. It needs no extra library:

```
javac -d bin src/application/*.java test/AlgorithmChecks.java
java -cp bin AlgorithmChecks
```

It ends with exit code 1 when something is wrong.

## Known limits

- Branch and bound and backtracking call themselves once per job, so a list of about 20,000 jobs ends in a StackOverflowError.
- Dynamic programming keeps a table of jobs by deadlines. 20,000 jobs with deadlines up to 10,000 need more than 1.5 GB of memory.

## Team

Kau Yong Jun, Chong Poh Yeet, Chong Wei Xu and Amos Khew Ze Hang.

Links to the pages we read for each algorithm are at the top of the algorithm classes.
