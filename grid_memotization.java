import java.util.HashMap;
import java.util.Map;

public class grid_memotization {
    static Map<String, Integer> memo = new HashMap<>();

    public static int countPaths(int n, int m) {
        // Base case 1: if either is zero → no path
        if (n == 0 || m == 0) return 0;

        // Base case 2: if both are 1 → exactly 1 path
        if (n == 1 && m == 1) return 1;

        String key = n + "," + m;
        if (memo.containsKey(key)) return memo.get(key);

        // reduce problem size (move up or left)
        int result = countPaths(n - 1, m) + countPaths(n, m - 1);

        memo.put(key, result);
        return result;
    }

    public static void main(String[] args) {
        int n = 3; // rows
        int m = 3; // cols

        int total = countPaths(n, m);
        System.out.println("Total unique paths in " + n + "x" + m + " grid: " + total);
    }
}
