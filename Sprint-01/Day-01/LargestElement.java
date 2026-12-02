// Problem: Largest Element in an Array (Sprint 1 - Day 1, Task 2)
// Time: O(n) | Space: O(1)
public class LargestElement {
    public static int largestElement(int[] nums) {
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(largestElement(new int[]{3, 3, 6, 1})); // 6
    }
}
