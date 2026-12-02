// Problem: Linear Search (Sprint 1 - Day 1, Task 1)
// Time: O(n) | Space: O(1)
public class LinearSearch {
    public static int linearSearch(int[] nums, int target) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(linearSearch(new int[]{2, 3, 4, 5, 3}, 3)); // 1
    }
}
