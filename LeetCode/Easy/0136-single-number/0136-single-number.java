class Solution {
    public int singleNumber(int[] nums) {
        int[] frequency = new int[60_001];

        for (int i = 0; i < nums.length; i++) {
            int adjusted = nums[i] + 30_000;
            frequency[adjusted]++;
        }

        int answer = Integer.MAX_VALUE;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] == 1) {
                answer =  i - 30_000;
                break;
            }
        }

        return answer;
    }
}