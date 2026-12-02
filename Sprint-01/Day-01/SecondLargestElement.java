// Problem: Second Largest Element without Sorting (Sprint 1 - Day 1, Task 3)
// Time: O(n) | Space: O(1)
public class SecondLargestElement {
    public static int secondLargestElement(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > largest) {
                secondLargest = largest;
                largest = nums[i];
            } else if (nums[i] > secondLargest && nums[i] != largest) {
                secondLargest = nums[i];
            }
        }
        return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
    }

    public static void main(String[] args) {
        System.out.println(secondLargestElement(new int[]{8, 8, 7, 6, 5})); // 7
    }
}
