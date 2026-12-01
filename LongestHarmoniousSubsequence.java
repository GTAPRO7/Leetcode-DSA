import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class LongestHarmoniousSubsequence {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int maxLen = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int key = entry.getKey();
            if (freq.containsKey(key + 1)) {
                int candidateLen = entry.getValue() + freq.get(key + 1);
                if (candidateLen > maxLen) {
                    maxLen = candidateLen;
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestHarmoniousSubsequence solution = new LongestHarmoniousSubsequence();

        int[] nums1 = {1, 3, 2, 2, 5, 2, 3, 7};
        System.out.println("Test Case 1:");
        System.out.println("Input:    " + Arrays.toString(nums1));
        System.out.println("Output:   " + solution.findLHS(nums1));
        System.out.println("Expected: 5\n");

        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test Case 2:");
        System.out.println("Input:    " + Arrays.toString(nums2));
        System.out.println("Output:   " + solution.findLHS(nums2));
        System.out.println("Expected: 2\n");

        int[] nums3 = {1, 1, 1, 1};
        System.out.println("Test Case 3:");
        System.out.println("Input:    " + Arrays.toString(nums3));
        System.out.println("Output:   " + solution.findLHS(nums3));
        System.out.println("Expected: 0");
    }
}