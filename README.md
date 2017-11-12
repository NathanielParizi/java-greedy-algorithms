# Greedy algorithms in Java

## Jump Game

Starting at index zero, can you reach the last index? Each nonnegative entry gives the maximum distance you may jump. Track the farthest reachable index. Every position up to that boundary is reachable because shorter jumps are allowed. Scanning a reachable position can extend the boundary. If the next position lies beyond it, no earlier jump can cross the gap.

For `[2, 3, 1, 1, 4]`, index 0 reaches index 1, whose jump can reach the last index. An empty array returns false. A single-element array is already at its destination.

## Minimum removals for non-overlapping intervals

Sort by end time and keep each interval whose start is at or after the last kept end. Intervals must have positive duration and may share an endpoint. Subtract the number kept from the total to get the minimum number of removals.

Why choose the earliest finish? Take an optimal schedule and replace its first interval with the earliest-finishing one. Every later interval still fits because the replacement ends no later. The same argument applies after each choice. For `[1, 2), [2, 3), [1, 3), [3, 4)`, removing just `[1, 3)` leaves three compatible intervals.

## Big O complexity

| Example | Worst-case time | Auxiliary space |
| --- | --- | --- |
| Jump Game with n positions | O(n) | O(1) |
| Minimum removals for n intervals | O(n log n) | O(n) |

The interval method sorts a copy of the outer array, preserving the caller's order, then scans it once.

## Run

```sh
javac GreedyAlgorithms.java
java GreedyAlgorithms
```

Expected output

```text
true
false
1
```
