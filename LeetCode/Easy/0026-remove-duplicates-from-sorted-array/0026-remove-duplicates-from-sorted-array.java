import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set = new TreeSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int idx = 0;
        for (int value : set) {
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == value) {
                    int temp = nums[idx];
                    nums[idx] = nums[i];
                    nums[i] = temp;
                    break;
                }
            }
            idx++;
        }
        return set.size();
    }
}