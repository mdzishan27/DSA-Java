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
