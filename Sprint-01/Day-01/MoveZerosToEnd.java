import java.util.Arrays;

// Problem: Move Zeros to End (Sprint 1 - Day 1, Task 7)
// Time: O(n) | Space: O(1)
public class MoveZerosToEnd {
    public static void moveZeroes(int[] nums) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 4, 0, 5, 2};
        moveZeroes(arr);
        System.out.println(Arrays.toString(arr)); // [1, 4, 5, 2, 0, 0]
    }
}
