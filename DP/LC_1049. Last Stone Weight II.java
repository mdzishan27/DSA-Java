/*
 * Problem: 1049. Last Stone Weight II
 * Difficulty: Medium
 *
 * Approach: Recursion (Pick and Skip / 0-1 Knapsack)
 *
 * Intuition:
 * When two stones smash, the larger stone is reduced by the
 * weight of the smaller stone.
 *
 * This process can be viewed as dividing all stones into two groups.
 * The final remaining weight is the absolute difference between
 * the sums of these two groups.
 *
 * Therefore, our goal is to minimize:
 *
 *          |sum1 - sum2|
 *
 * To achieve the minimum difference, we try to make both group
 * sums as close as possible.
 *
 * Approach:
 *
 * 1. Calculate Total Sum:
 *    - Traverse the stones array and calculate the sum of all stones.
 *
 * 2. Calculate Target:
 *    - Divide the total sum by 2.
 *    - We need to find the maximum subset sum that does not
 *      exceed this target.
 *
 *          target = totalSum / 2
 *
 * 3. Apply Pick and Skip Recursion:
 *    - At every index, we have two choices:
 *
 *    a) Skip:
 *       - Do not include the current stone in the subset.
 *       - Move to the next index without changing the target.
 *
 *          skip = solve(i + 1, target, stones)
 *
 *    b) Pick:
 *       - Include the current stone in the subset.
 *       - Only pick it if stones[i] <= target.
 *       - Add its weight and reduce the remaining target.
 *
 *          pick = stones[i] + solve(i + 1,
 *                                   target - stones[i], stones)
 *
 * 4. Choose the Maximum Subset Sum:
 *    - Return the maximum of pick and skip.
 *    - This ensures we find the largest possible subset sum
 *      without exceeding the target.
 *
 * 5. Base Case:
 *    - If i == stones.length, all stones have been considered.
 *    - Return 0 because no more stones can be selected.
 *
 * 6. Calculate Final Answer:
 *    - Let bestSum be the maximum subset sum returned by recursion.
 *    - The other group's sum is totalSum - bestSum.
 *    - Therefore, the minimum remaining stone weight is:
 *
 *          answer = totalSum - 2 * bestSum
 *
 * Why Pick and Skip?
 * - Each stone can either belong to the first group or the second group.
 * - We consider both possibilities for every stone.
 * - Each stone is considered only once, so this is a 0/1 Knapsack
 *   variation.
 *
 * Key Idea:
 * Find the largest subset sum not exceeding totalSum / 2.
 * This makes the difference between the two group sums minimum.
 *
 * Time Complexity:
 * - At every index, we have two choices: pick or skip.
 * - In the worst case, the recursion explores 2^n possibilities.
 * - Overall: O(2^n).
 *
 * Space Complexity:
 * - O(n) for the recursion call stack in the worst case.
 */

class Solution {
    public int solve(int i, int target,int[] stones){
        if(i == stones.length) return 0;

        int skip = solve(i+1,target,stones);
        if(stones[i] > target) return skip;
        int pick = stones[i] + solve(i+1,target-stones[i],stones);

        return Math.max(pick,skip);
    }

    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;

        int totalSum = 0;

        for(int ele : stones) totalSum += ele;

        int target = totalSum / 2;

        int bestSum = solve(0,target,stones);

        return totalSum - 2*bestSum;
    }
}


/*
 * Problem: 1049. Last Stone Weight II
 * Difficulty: Medium
 *
 * Approach: Recursion + Memoization (0/1 Knapsack)
 *
 * Intuition:
 * Smashing two stones is equivalent to subtracting their weights.
 * The final remaining weight can be represented as the absolute
 * difference between the sums of two groups of stones.
 *
 * Therefore, our goal is to divide the stones into two groups
 * such that the difference between their sums is minimum.
 *
 * To achieve this, we find the largest possible subset sum
 * that does not exceed totalSum / 2.
 *
 * Approach:
 *
 * 1. Calculate Total Sum:
 *    - Traverse the stones array and calculate the sum of all stones.
 *
 * 2. Calculate Target:
 *    - Set target = totalSum / 2.
 *    - We want the maximum subset sum that is less than or equal
 *      to this target.
 *
 * 3. Define the DP State:
 *    - solve(i, target) represents the maximum subset sum achievable
 *      using stones from index i onwards without exceeding target.
 *
 *    - dp[i][target] stores the result of this state to avoid
 *      recalculating the same recursive subproblems.
 *
 * 4. Base Case:
 *    - If i == stones.length, all stones have been considered.
 *    - Return 0 because no more stones can be selected.
 *
 * 5. Check Memoization:
 *    - If dp[i][target] is not -1, return the previously calculated
 *      result instead of solving the same state again.
 *
 * 6. Apply Pick and Skip Choices:
 *
 *    a) Skip:
 *       - Do not include the current stone.
 *       - Move to the next index without changing the target.
 *
 *          skip = solve(i + 1, target, stones, dp)
 *
 *    b) Pick:
 *       - Include the current stone only if stones[i] <= target.
 *       - Add its weight and reduce the remaining target.
 *
 *          pick = stones[i] + solve(i + 1,
 *                                   target - stones[i],
 *                                   stones, dp)
 *
 *    - If the current stone is greater than the target,
 *      picking is not possible, so return the skip result.
 *
 * 7. Store the Maximum Result:
 *    - Choose the maximum between pick and skip.
 *    - Store the result in dp[i][target] before returning it.
 *
 *          dp[i][target] = Math.max(pick, skip)
 *
 * 8. Calculate the Final Answer:
 *    - bestSum represents the largest achievable subset sum.
 *    - The sum of the other group is totalSum - bestSum.
 *
 *          answer = totalSum - 2 * bestSum
 *
 * Why Memoization?
 * - Plain recursion repeatedly solves the same (i, target) states.
 * - Memoization stores each computed state and reuses it.
 * - This avoids unnecessary recursive calculations.
 *
 * Why 0/1 Knapsack?
 * - Every stone can either be picked or skipped.
 * - Each stone can be selected at most once.
 * - We maximize the subset sum without exceeding the target.
 *
 * Key Idea:
 * Find the largest subset sum not exceeding totalSum / 2,
 * then calculate the difference between the two group sums.
 *
 * Time Complexity:
 * - Number of states: O(n * target)
 * - Each state performs constant work apart from recursive calls.
 * - Overall: O(n * target), where target = totalSum / 2.
 *
 * Space Complexity:
 * - DP array: O(n * target)
 * - Recursion stack: O(n)
 * - Overall: O(n * target).
 */

class Solution {
    public int solve(int i, int target,int[] stones,int[][] dp){
        if(i == stones.length) return 0;
        if(dp[i][target] != -1) return dp[i][target];
        int skip = solve(i+1,target,stones,dp);
        if(stones[i] > target) return dp[i][target] = skip;
        int pick = stones[i] + solve(i+1,target-stones[i],stones,dp);

        return dp[i][target] = Math.max(pick,skip);
    }

    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;

        int totalSum = 0;

        for(int ele : stones) totalSum += ele;

        int target = totalSum / 2;

        // i -> 0 to n-1 | target -> target to 0
        int[][] dp = new int[n][target+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        int bestSum = solve(0,target,stones,dp);

        return totalSum - 2*bestSum;
    }
}
