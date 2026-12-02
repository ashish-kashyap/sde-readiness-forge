import java.util.Arrays;

// Problem: Left Rotate Array by One (Sprint 1 - Day 1, Task 5)
// Time: O(n) | Space: O(1)
public class LeftRotateArrayByOne {
    public static void rotateArrayByOne(int[] nums) {
        int first = nums[0];
        for (int i = 1; i < nums.length; i++) {
            nums[i - 1] = nums[i];
        }
        nums[nums.length - 1] = first;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        rotateArrayByOne(arr);
        System.out.println(Arrays.toString(arr)); // [2, 3, 4, 5, 1]
    }
}
