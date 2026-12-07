import java.util.Arrays;

public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int area = width * minHeight;
            if (area > maxArea) {
                maxArea = area;
            }

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        ContainerWithMostWater solution = new ContainerWithMostWater();

        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Test Case 1:");
        System.out.println("Input:    " + Arrays.toString(height1));
        System.out.println("Output:   " + solution.maxArea(height1));
        System.out.println("Expected: 49\n");

        int[] height2 = {1, 1};
        System.out.println("Test Case 2:");
        System.out.println("Input:    " + Arrays.toString(height2));
        System.out.println("Output:   " + solution.maxArea(height2));
        System.out.println("Expected: 1\n");

        int[] height3 = {0, 2, 0, 4, 0};
        System.out.println("Test Case 3 (Zero heights):");
        System.out.println("Input:    " + Arrays.toString(height3));
        System.out.println("Output:   " + solution.maxArea(height3));
        System.out.println("Expected: 4");
    }
}