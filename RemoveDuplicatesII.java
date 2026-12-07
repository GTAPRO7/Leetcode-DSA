import java.util.Arrays;

public class RemoveDuplicatesII {
    public int removeDuplicates(int[] nums) {
        if (nums.length <= 2) {
            return nums.length;
        }

        int k = 2;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {
        RemoveDuplicatesII solution = new RemoveDuplicatesII();

        int[] nums1 = { 1, 1, 1, 2, 2, 3 };
        int k1 = solution.removeDuplicates(nums1);
        System.out.println("Test Case 1:");
        System.out.println("k = " + k1 + ", prefix = " + Arrays.toString(Arrays.copyOf(nums1, k1)));
        System.out.println("Expected: k = 5, prefix = [1, 1, 2, 2, 3]\n");

        int[] nums2 = { 0, 0, 1, 1, 1, 1, 2, 3, 3 };
        int k2 = solution.removeDuplicates(nums2);
        System.out.println("Test Case 2:");
        System.out.println("k = " + k2 + ", prefix = " + Arrays.toString(Arrays.copyOf(nums2, k2)));
        System.out.println("Expected: k = 7, prefix = [0, 0, 1, 1, 2, 3, 3]\n");

        int[] nums3 = { 7 };
        int k3 = solution.removeDuplicates(nums3);
        System.out.println("Test Case 3:");
        System.out.println("k = " + k3 + ", prefix = " + Arrays.toString(Arrays.copyOf(nums3, k3)));
        System.out.println("Expected: k = 1, prefix = [7]");
    }
}