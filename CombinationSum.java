import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start,
                             List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            current.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        CombinationSum solution = new CombinationSum();

        int[] c1 = {2, 3, 6, 7};
        int t1 = 7;
        System.out.println("Test Case 1:");
        System.out.println("Input:    candidates = " + Arrays.toString(c1) + ", target = " + t1);
        System.out.println("Output:   " + solution.combinationSum(c1, t1));
        System.out.println("Expected: [[2, 2, 3], [7]]\n");

        int[] c2 = {2, 3, 5};
        int t2 = 8;
        System.out.println("Test Case 2:");
        System.out.println("Input:    candidates = " + Arrays.toString(c2) + ", target = " + t2);
        System.out.println("Output:   " + solution.combinationSum(c2, t2));
        System.out.println("Expected: [[2, 2, 2, 2], [2, 3, 3], [3, 5]]\n");

        int[] c3 = {2};
        int t3 = 1;
        System.out.println("Test Case 3:");
        System.out.println("Input:    candidates = " + Arrays.toString(c3) + ", target = " + t3);
        System.out.println("Output:   " + solution.combinationSum(c3, t3));
        System.out.println("Expected: []");
    }
}