import java.util.Arrays;

public class SearchInRotatedSortedArrayII {
    public boolean search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return true;
            }

            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
                continue;
            }

            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        SearchInRotatedSortedArrayII solution = new SearchInRotatedSortedArrayII();

        int[] nums1 = {2, 5, 6, 0, 0, 1, 2};
        int target1 = 0;
        System.out.println("Test Case 1:");
        System.out.println("Input:    nums = " + Arrays.toString(nums1) + ", target = " + target1);
        System.out.println("Output:   " + solution.search(nums1, target1));
        System.out.println("Expected: true\n");

        int[] nums2 = {2, 5, 6, 0, 0, 1, 2};
        int target2 = 3;
        System.out.println("Test Case 2:");
        System.out.println("Input:    nums = " + Arrays.toString(nums2) + ", target = " + target2);
        System.out.println("Output:   " + solution.search(nums2, target2));
        System.out.println("Expected: false\n");

        int[] nums3 = {1, 1, 1, 1, 1, 1, 1};
        int target3 = 2;
        System.out.println("Test Case 3 (Duplicate wall):");
        System.out.println("Input:    nums = " + Arrays.toString(nums3) + ", target = " + target3);
        System.out.println("Output:   " + solution.search(nums3, target3));
        System.out.println("Expected: false");
    }
}