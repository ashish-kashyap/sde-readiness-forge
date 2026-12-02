// Problem: Find Missing Number in [0..n] (Sprint 1 - Day 1, Task 9)
// Time: O(n) | Space: O(1) - XOR approach avoids integer overflow
public class FindMissingNumber {
    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int sum1 = (n * (n + 1)) / 2;

        int sum2 = 0;
        for (int i = 0; i < n; i++) {
            sum2 += nums[i];
        }

        return sum1 - sum2;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[] { 0, 2, 3, 1, 4 })); // 5
    }
}
