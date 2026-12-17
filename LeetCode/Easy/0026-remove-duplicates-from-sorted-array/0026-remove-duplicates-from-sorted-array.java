import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        int[] arr = new int[201];
        Arrays.fill(arr, Integer.MIN_VALUE);

        int idx = 0;
        int k = 0;
        for (int num : nums) {
            int adjusted = num + 100;

            if (arr[adjusted] < 0) {
                k++;
                arr[adjusted] = idx;
            }

            idx++;
        }

        int order = 0;
        int i = 0;
        for (int e : arr) {
            if (e >= 0) {
                int original = i - 100;
                int temp = nums[order];
                nums[order] = original;
                nums[e] = temp;
                order++;
            }
            i++;
        }

        return k;
    }
}