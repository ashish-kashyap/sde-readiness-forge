import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Problem: Union of Two Sorted Arrays (Sprint 1 - Day 1, Task 10)
// Time: O(n + m) | Space: O(n + m) for result list
public class UnionOfTwoSortedArrays {
    public static int[] unionArray(int[] nums1, int[] nums2) {
        List<Integer> union = new ArrayList<>();
        int i = 0, j = 0;

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] <= nums2[j]) {
                if (union.isEmpty() || union.get(union.size() - 1) != nums1[i]) {
                    union.add(nums1[i]);
                }
                i++;
            } else {
                if (union.isEmpty() || union.get(union.size() - 1) != nums2[j]) {
                    union.add(nums2[j]);
                }
                j++;
            }
        }

        while (i < nums1.length) {
            if (union.isEmpty() || union.get(union.size() - 1) != nums1[i]) {
                union.add(nums1[i]);
            }
            i++;
        }

        while (j < nums2.length) {
            if (union.isEmpty() || union.get(union.size() - 1) != nums2[j]) {
                union.add(nums2[j]);
            }
            j++;
        }

        int[] result = new int[union.size()];
        for (int k = 0; k < union.size(); k++) {
            result[k] = union.get(k);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] res = unionArray(new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 7});
        System.out.println(Arrays.toString(res)); // [1, 2, 3, 4, 5, 7]
    }
}
