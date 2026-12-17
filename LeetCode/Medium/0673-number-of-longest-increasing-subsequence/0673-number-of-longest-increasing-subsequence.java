import java.util.*;

class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;

        int[] lengthDP = new int[n];
        int[] countDP = new int[n];

        Arrays.fill(lengthDP, 1);
        Arrays.fill(countDP, 1);

        int maxLength = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (lengthDP[i] < lengthDP[j] + 1) {
                        lengthDP[i] = lengthDP[j] + 1;
                        countDP[i] = countDP[j];
                    } else if (lengthDP[i] == lengthDP[j] + 1) {
                        countDP[i] += countDP[j];
                    }
                }
            }

            maxLength = Math.max(maxLength, lengthDP[i]);
        }

        int answer = 0;
        for (int i = 0; i < n; i++) {
            if (lengthDP[i] == maxLength) {
                answer += countDP[i];
            }
        }

        return answer;
    }
}