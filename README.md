# USACO Silver Solutions

My Java solutions to [USACO](https://usaco.org/) Silver problems, along with practice problems from CSES, Codeforces, AtCoder, and LeetCode that cover the same techniques.

## Running a solution

You need JDK 11 or newer. Each file is self-contained, so you can run it directly without compiling first.

**Standard input** (most CSES, Codeforces, and AtCoder problems):

```bash
java src/CountingRooms.java < input.txt
```

**File input** (most USACO problems): put the `.in` file in the folder you run the command from. The answer is written to the matching `.out` file.

```bash
# reads bcount.in, writes bcount.out
java src/BreedCounting.java
```

> Run or compile one file at a time. Several files define their own copy of helper classes such as `FastIO`, so `javac src/*.java` fails with duplicate class errors.

## Solutions

✅ gives a correct answer on the sample cases tried &nbsp;·&nbsp; 🚧 unfinished or has a known bug

### USACO

| Status | Problem | Contest | Solution | Approach |
|:--:|---|---|---|---|
| ✅ | [Breed Counting](https://usaco.org/index.php?page=viewproblem2&cpid=572) | Dec 2015 Silver | [BreedCounting](src/BreedCounting.java) | Prefix sums |
| ✅ | [Angry Cows](https://usaco.org/index.php?page=viewproblem2&cpid=594) | Jan 2016 Silver | [AngryCows](src/AngryCows.java) | Binary search on the answer, greedy |
| ✅ | [Subsequences Summing to Sevens](https://usaco.org/index.php?page=viewproblem2&cpid=595) | Jan 2016 Silver | [SubsequencesSummingToSevens](src/SubsequencesSummingToSevens.java) | Prefix sums mod 7 |
| ✅ | [Closing the Farm](https://usaco.org/index.php?page=viewproblem2&cpid=644) | US Open 2016 Silver | [ClosingTheFarm](src/ClosingTheFarm.java) | BFS after each removal |
| ✅ | [Counting Haybales](https://usaco.org/index.php?page=viewproblem2&cpid=666) | Dec 2016 Silver | [CountingHaybales](src/CountingHaybales.java) | Sorting, binary search |
| ✅ | [Moocast](https://usaco.org/index.php?page=viewproblem2&cpid=668) | Dec 2016 Silver | [Moocast](src/Moocast.java) | BFS on a directed graph |
| ✅ | [Cow Dance Show](https://usaco.org/index.php?page=viewproblem2&cpid=690) | Jan 2017 Silver | [CowDanceShow](src/CowDanceShow.java) | Binary search on the answer, priority queue |
| ✅ | [Hoof, Paper, Scissors](https://usaco.org/index.php?page=viewproblem2&cpid=691) | Jan 2017 Silver | [HoofPaperScissors](src/HoofPaperScissors.java) | Prefix and suffix counts |
| 🚧 | [Why Did the Cow Cross the Road III](https://usaco.org/index.php?page=viewproblem2&cpid=716) | Feb 2017 Silver | [WhyDidTheCowCrossTheRoadThree](src/WhyDidTheCowCrossTheRoadThree.java) | |
| 🚧 | [Paired Up](https://usaco.org/index.php?page=viewproblem2&cpid=738) | US Open 2017 Silver | [PairedUp](src/PairedUp.java) | |
| ✅ | [Lemonade Line](https://usaco.org/index.php?page=viewproblem2&cpid=835) | US Open 2018 Silver | [LemonadeLine](src/LemonadeLine.java) | Sorting, greedy |
| 🚧 | [Convention](https://usaco.org/index.php?page=viewproblem2&cpid=858) | Dec 2018 Silver | [Convention](src/Convention.java) | |
| ✅ | [Convention II](https://usaco.org/index.php?page=viewproblem2&cpid=859) | Dec 2018 Silver | [ConventionTwo](src/ConventionTwo.java) | Simulation with a priority queue |
| ✅ | [Icy Perimeter](https://usaco.org/index.php?page=viewproblem2&cpid=895) | Jan 2019 Silver | [IcyPerimeter](src/IcyPerimeter.java) | Flood fill (BFS) |
| ✅ | [Fence Planning](https://usaco.org/index.php?page=viewproblem2&cpid=944) | US Open 2019 Silver | [FencePlanning](src/FencePlanning.java) | Connected components (BFS) |
| ✅ | [Wormhole Sort](https://usaco.org/index.php?page=viewproblem2&cpid=992) | Jan 2020 Silver | [WormholeSort](src/WormholeSort.java) | Binary search on the answer, connected components |
| 🚧 | [Photoshoot](https://usaco.org/index.php?page=viewproblem2&cpid=1227) | US Open 2022 Bronze | [Photoshoot](src/Photoshoot.java) | |
| 🚧 | [Bovine Acrobatics](https://usaco.org/index.php?page=viewproblem2&cpid=1350) | Dec 2023 Silver | [BovineAcrobatics](src/BovineAcrobatics.java) | |

### CSES

| Status | Problem | Solution | Approach |
|:--:|---|---|---|
| ✅ | [Apartments](https://cses.fi/problemset/task/1084) | [Apartments](src/Apartments.java) | Sorting, two pointers |
| ✅ | [Ferris Wheel](https://cses.fi/problemset/task/1090) | [FerrisWheel](src/FerrisWheel.java) | Sorting, two pointers |
| ✅ | [Restaurant Customers](https://cses.fi/problemset/task/1619) | [RestaurantCustomers](src/RestaurantCustomers.java) | Sorting, priority queue |
| ✅ | [Movie Festival](https://cses.fi/problemset/task/1629) | [MovieFestival](src/MovieFestival.java) | Greedy by end time |
| ✅ | [Tasks and Deadlines](https://cses.fi/problemset/task/1630) | [TasksandDeadlines](src/TasksandDeadlines.java) | Greedy by duration |
| ✅ | [Room Allocation](https://cses.fi/problemset/task/1164) | [RoomAllocation](src/RoomAllocation.java) | Sorting, priority queue |
| ✅ | [Array Division](https://cses.fi/problemset/task/1085) | [ArrayDivision](src/ArrayDivision.java) | Binary search on the answer |
| ✅ | [Maximum Subarray Sum](https://cses.fi/problemset/task/1643) | [MaximumSubarraySum](src/MaximumSubarraySum.java) | Sliding window (Kadane-style) |
| ✅ | [Subarray Sums I](https://cses.fi/problemset/task/1660) | [SubarraySumsOne](src/SubarraySumsOne.java) | Two pointers |
| ✅ | [Subarray Divisibility](https://cses.fi/problemset/task/1662) | [SubarrayDivisibility](src/SubarrayDivisibility.java) | Prefix sums mod n, hash map |
| ✅ | [Counting Rooms](https://cses.fi/problemset/task/1192) | [CountingRooms](src/CountingRooms.java) | Flood fill (BFS) |
| ✅ | [Building Roads](https://cses.fi/problemset/task/1666) | [BuildingRoads](src/BuildingRoads.java) | Connected components (BFS) |
| ✅ | [Building Teams](https://cses.fi/problemset/task/1668) | [BuildingTeams](src/BuildingTeams.java) | Bipartite coloring (BFS) |
| 🚧 | [Stick Lengths](https://cses.fi/problemset/task/1074) | [StickLengths](src/StickLengths.java) | Sorting, median |
| 🚧 | [Sum of Three Values](https://cses.fi/problemset/task/1641) | [SumOfThreeValues](src/SumOfThreeValues.java) | Hash map |
| 🚧 | [Static Range Sum Queries](https://cses.fi/problemset/task/1646) | [StaticRangeSum](src/StaticRangeSum.java) | Prefix sums |
| 🚧 | [Forest Queries](https://cses.fi/problemset/task/1652) | [ForestQueries](src/ForestQueries.java) | 2D prefix sums |
| 🚧 | [Subarray Sums II](https://cses.fi/problemset/task/1661) | [SubarraySumsTwo](src/SubarraySumsTwo.java) | Prefix sums, hash map |

### Codeforces, AtCoder, and LeetCode

| Status | Problem | Solution | Approach |
|:--:|---|---|---|
| ✅ | [CF 702C: Cellular Network](https://codeforces.com/problemset/problem/702/C) | [CellularNetwork](src/CellularNetwork.java) | Two pointers |
| ✅ | [CF 862B: Mahmoud and Ehab and the bipartiteness](https://codeforces.com/problemset/problem/862/B) | [Bipartiteness](src/Bipartiteness.java) | Bipartite coloring (BFS) |
| ✅ | [CF 1201C: Maximum Median](https://codeforces.com/problemset/problem/1201/C) | [MaximumMedian](src/MaximumMedian.java) | Binary search on the answer |
| ✅ | [CF 1398C: Good Subarrays](https://codeforces.com/problemset/problem/1398/C) | [GoodSubarrays](src/GoodSubarrays.java) | Prefix sums, hash map |
| 🚧 | [CF 279B: Books](https://codeforces.com/problemset/problem/279/B) | [Books](src/Books.java) | Two pointers |
| 🚧 | [CF 1783C: Yet Another Tournament](https://codeforces.com/problemset/problem/1783/C) | [YetAnotherTournament](src/YetAnotherTournament.java) | Sorting, greedy |
| 🚧 | [ABC 125 C: GCD on Blackboard](https://atcoder.jp/contests/abc125/tasks/abc125_c) | [GCDOnBlackboard](src/GCDOnBlackboard.java) | Prefix and suffix GCDs |
| ✅ | [LC 200: Number of Islands](https://leetcode.com/problems/number-of-islands/) | [NumberOfIslands](src/NumberOfIslands.java) | Flood fill (BFS) |
| 🚧 | [LC 695: Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | [MaxAreaOfIsland](src/MaxAreaOfIsland.java) | Flood fill (BFS) |

### Other practice

These have not been checked against samples: [CardinalDirections](src/CardinalDirections.java), [FractionAndSix](src/FractionAndSix.java) ([CF 2278A](https://codeforces.com/problemset/problem/2278/A)), [LongestSublists](src/LongestSublists.java), [MaximumDistance](src/MaximumDistance.java), [QuietHourAlarm](src/QuietHourAlarm.java), [StableWall](src/StableWall.java), [StakesAndShapes](src/StakesAndShapes.java) ([CF 2278B](https://codeforces.com/problemset/problem/2278/B)), [StudyingAlgorithms](src/StudyingAlgorithms.java).

## Starting a new problem

- [Solution.java](src/Solution.java) is a template with input/output setup and helpers for BFS, union-find, and binary search.
- [LinkedList.java](src/LinkedList.java) is a small linked list written from scratch for practice.
