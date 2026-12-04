class Solution {
    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        // 만들 수 있는 최대 토핑 비용
        int maxToppingSum = 0;

        for (int topping : toppingCosts) {
            maxToppingSum += topping * 2;
        }

        // dp[s]: 토핑 비용 합계 s를 만들 수 있는가?
        boolean[] dp = new boolean[maxToppingSum + 1];
        dp[0] = true;

        // 각 토핑을 0회, 1회, 2회 선택
        for (int topping : toppingCosts) {
            boolean[] next = new boolean[maxToppingSum + 1];

            for (int sum = 0; sum <= maxToppingSum; sum++) {
                if (!dp[sum]) {
                    continue;
                }

                // 0회 선택
                next[sum] = true;

                // 1회 선택
                next[sum + topping] = true;

                // 2회 선택
                next[sum + topping * 2] = true;
            }

            dp = next;
        }

        // 가장 가까운 가격 탐색
        int answer = baseCosts[0];

        for (int base : baseCosts) {
            for (int toppingSum = 0; toppingSum <= maxToppingSum; toppingSum++) {
                if (!dp[toppingSum]) {
                    continue;
                }

                int totalCost = base + toppingSum;

                int currentDiff = Math.abs(totalCost - target);
                int bestDiff = Math.abs(answer - target);

                if (currentDiff < bestDiff || (currentDiff == bestDiff && totalCost < answer)) {
                    answer = totalCost;
                }
            }
        }

        return answer;
    }
}