/*
Problem: 416. Partition Equal Subset Sum
Difficulty: Medium
Approach: Recursion + Memoization (Top-Down DP)

Intuition:
We need to divide the array into two subsets such that both subsets have equal sums.
Instead of finding both subsets, we only need to find one subset whose sum is half of the total sum.

Approach:
1. Calculate the total sum of all elements in the array.
2. If the total sum is odd, return false because it cannot be divided into two equal integer sums.
3. Calculate target = sum / 2.
4. Use the Subset Sum approach to check whether any subset can form this target.
5. Base Case:
   - If all elements are processed, return true if target == 0.
   - Otherwise, return false.
6. Check DP:
   - If dp[i][target] is already calculated, return the stored result.
7. Skip:
   - Move to the next index without changing the target.
8. Pick:
   - If target - arr[i] is non-negative, include the current element
     and recursively check for the remaining target.
9. Store the result:
   - Store 1 if either pick or skip returns true; otherwise, store 0.

Why Memoization?
The same (index, target) state can be reached through different recursive paths.
Memoization avoids recalculating these states.

Key Idea:
If the total sum is even, the problem becomes:
Can we find a subset whose sum is equal to totalSum / 2?

Time Complexity: O(n * target)
- There are n * (target + 1) possible DP states.
- Each state is calculated only once.
- target = totalSum / 2.

Space Complexity: O(n * target) + O(n)
- O(n * target) for the DP array.
- O(n) for the recursive call stack.
*/

class Solution {
     private boolean subset(int i,int[] arr, int target,int[][] dp) {
        if(i == arr.length){
            if(target == 0) return true;
            else return false;
        }

        if(dp[i][target] != -1) return dp[i][target] == 1;

        boolean ans = false;

        boolean skip = subset(i+1,arr,target,dp);
        if(target - arr[i] < 0) ans = skip; //only valid for +ve value
        else {
            boolean pick = subset(i+1,arr,target - arr[i],dp);
            ans = pick || skip;
        }

        if(ans) dp[i][target] = 1;
        else dp[i][target] = 0;
        return ans;

    }

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int ele : nums){
            sum += ele;
        }

        if(sum % 2 != 0) return false;

        int target = sum / 2;
        // i -> 0 to n-1 | target = target to 0;
        int[][] dp = new int[nums.length][target+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        return subset(0,nums,target,dp);


    }


}
