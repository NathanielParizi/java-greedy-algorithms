import java.util.Arrays;
import java.util.Comparator;

public class GreedyAlgorithms {
    // Each entry is a nonnegative maximum jump length.
    static boolean canReachLast(int[] jumps) {
        if (jumps.length == 0) return false;
        long farthest = 0;
        for (int i = 0; i <= farthest; i++) {
            farthest = Math.max(farthest, (long) i + jumps[i]);
            if (farthest >= jumps.length - 1) return true;
        }
        return false;
    }

    // Each pair is a half-open interval [start, end), with start < end.
    static int minimumRemovals(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt(interval -> interval[1]));
        int kept = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int[] interval : sorted) {
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return sorted.length - kept;
    }

    public static void main(String[] args) {
        System.out.println(canReachLast(new int[] {2, 3, 1, 1, 4}));
        System.out.println(canReachLast(new int[] {3, 2, 1, 0, 4}));
        System.out.println(minimumRemovals(new int[][] {{1, 2}, {2, 3}, {1, 3}, {3, 4}}));
    }
}
