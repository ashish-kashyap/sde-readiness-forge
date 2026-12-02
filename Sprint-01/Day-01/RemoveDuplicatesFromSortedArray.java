// Problem: Remove Duplicates from Sorted Array (Sprint 1 - Day 1, Task 8)
// Time: O(n) | Space: O(1)
public class RemoveDuplicatesFromSortedArray {
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int[] arr = {0, 0, 3, 3, 5, 6};
        System.out.println(removeDuplicates(arr)); // 4
    }
}
