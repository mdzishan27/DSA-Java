/*
Problem: 2915. Length of the Longest Subsequence That Sums to Target
Difficulty: Medium
Approach: Recursion (Pick / Skip)

Intuition:
We need to find the maximum length of a subsequence whose sum is equal to the target.
For every element, we have two choices: either pick it or skip it.

Approach:
1. Start from index 0 with sum = 0.
2. Base Case:
   - If all elements are processed (i == nums.size()):
     - Return 0 if sum == target because a valid subsequence is found.
     - Otherwise, return -1 to indicate an invalid path.
3. Skip:
   - Move to the next index without including the current element.
   - The sum remains unchanged.
4. Pick:
   - If sum + nums.get(i) exceeds the target, skip the pick operation.
   - Otherwise, include the current element and recursively check the remaining elements.
   - If the recursive result is valid (not -1), add 1 to its length for the current element.
5. Return Math.max(skip, pick):
   - Compare both choices and return the maximum valid subsequence length.

Why Recursion?
Each element has two choices: pick or skip.
Recursion explores these choices to find the longest valid subsequence.

Key Idea:
- Return -1 for an invalid subsequence.
- Return 0 when a valid target is achieved and no more elements are needed.
- Add 1 whenever the current element is picked.
- Use Math.max() to find the maximum length.

Time Complexity: O(2^n)
- Each element has two choices: pick or skip.
- In the worst case, all possible subsequences are explored.

Space Complexity: O(n)
- The recursive call stack can go up to n levels.
*/

class Solution {
    private int length(int i,int sum,List<Integer> nums,int target){
        if(i == nums.size()){
            if(sum == target) return 0;
            else return -1;
        }

        int skip = length(i+1,sum,nums,target);
        if(sum + nums.get(i) > target) return skip;
        int pick = length(i+1,sum + nums.get(i),nums,target);

        if(pick != -1) pick += 1;

        return Math.max(pick,skip);
    }


    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        return length(0,0,nums,target);
    }
}


/*
Problem: 2915. Length of the Longest Subsequence That Sums to Target
Difficulty: Medium
Approach: Recursion + Memoization (Top-Down DP)

Intuition:
We need to find the maximum length of a subsequence whose sum is equal to the target.
For every element, we have two choices: either pick it or skip it.
We use memoization to avoid recalculating the same states.

Approach: memoization with tracking sum(still TLE)
1. Start from index 0 with sum = 0.
2. Base Case:
   - If all elements are processed (i == nums.size()):
     - Return 0 if sum == target.
     - Otherwise, return -1 to indicate an invalid path.
3. Check DP:
   - If dp[i][sum] is not -1, return the previously calculated result.
4. Skip:
   - Move to the next index without picking the current element.
   - The sum remains unchanged.
5. Pick:
   - If sum + nums.get(i) exceeds the target, skip the pick operation.
   - Otherwise, include the current element and recursively check the next index.
   - If the recursive result is valid (not -1), add 1 to its length.
6. Store the result:
   - Store the maximum of pick and skip in dp[i][sum].
7. Return the maximum length using Math.max(pick, skip).

Why Memoization?
The same (i, sum) state can be reached through different recursive paths.
Memoization stores the result and avoids repeated calculations.

DP State:
dp[i][sum] represents the maximum additional length possible
starting from index i with the current sum.

DP Dimensions:
i -> 0 to n-1
sum -> 0 to target

Why this approach?
Each element has two choices: pick or skip.
Memoization ensures each state is calculated only once.

Key Idea:
- Return -1 for an invalid subsequence.
- Return 0 when the target is achieved.
- Add 1 whenever an element is picked.
- Use Math.max() to choose the longest valid subsequence.

Time Complexity: O(n * target)
- There are n * (target + 1) possible states.
- Each state is calculated only once.

Space Complexity: O(n * target) + O(n)
- O(n * target) for the DP array.
- O(n) for the recursive call stack.

Dry Run:
nums = [1, 2, 3, 4, 5], target = 7

One valid subsequence: [1, 2, 4]
Sum = 1 + 2 + 4 = 7
Length = 3

Other valid subsequences:
[2, 5] -> length 2
[3, 4] -> length 2

The maximum length is 3.

Output: 3

Note:
The pruning condition (sum + nums.get(i) > target) is valid
because the problem contains positive integers.
*/

class Solution {
    private int length(int i,int sum,List<Integer> nums,int target,int[][] dp){
        if(i == nums.size()){
            if(sum == target) return 0;
            else return -1;
        }
         
        if(dp[i][sum] != -1) return dp[i][sum];

        int skip = length(i+1,sum,nums,target,dp);
        if(sum + nums.get(i) > target) return dp[i][sum] = skip;
        int pick = length(i+1,sum + nums.get(i),nums,target,dp);

        if(pick != -1) pick += 1;

        return dp[i][sum] = Math.max(pick,skip);
    }


    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        //i -> 0 to n-1 | sum -> 0 to target
        int[][] dp = new int[nums.size()][target+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        return length(0,0,nums,target,dp);
    }
}



/*
Problem: 2915. Length of the Longest Subsequence That Sums to Target
Difficulty: Medium

Intuition:
We need to find the maximum length of a subsequence whose sum is equal
to the given target.

For every element, we have two choices:
1. Skip the current element.
2. Pick the current element and reduce the remaining target by its value.

Unlike our previous approach, where we maintained the current sum and
compared it with the target, here we directly maintain the remaining
target. This makes it easier to know how much sum is still needed.

Approach:
1. Start recursion from index 0 with the given target.

2. Base Cases:
   - If target == 0, return 0 because we have achieved the required sum
     and no more elements are needed.
   - If i == nums.size() but target is still not 0, return -1 because
     no valid subsequence exists.

3. Memoization:
   Define dp[i][target] as the maximum length of a subsequence that can
   be formed from index i onwards to achieve the remaining target.

   If dp[i][target] != -2, return the previously calculated result.

4. Skip:
   Ignore the current element and move to the next index.
   The remaining target stays unchanged.

5. Pick:
   - Pick the current element only if nums.get(i) <= target.
   - Subtract its value from the remaining target.
   - Move to the next index because each array element can be used only once.
   - If the recursive result is valid (not -1), add 1 to count
     the current picked element.

6. Compare both choices and store the maximum:
   dp[i][target] = max(pick, skip).

Why Use Remaining Target Instead of Current Sum?
In our earlier approach, we maintained the current sum and checked
whether it reached the target.

Here, we directly subtract each picked element from the target.
This tells us how much sum is still required.

For example:
   target = 7
   Pick 2 -> remaining target = 5
   Pick 3 -> remaining target = 2
   Pick 2 -> remaining target = 0

Why Use -1 and -2?
- -1 means no valid subsequence can achieve the remaining target.
- -2 means the DP state has not been calculated yet.
- 0 or a positive value represents a valid maximum subsequence length.

Key Idea:
The DP state depends on the current index and the remaining target.
We explore pick and skip choices and maximize the number of picked elements.

Time Complexity: O(n * target)
There are n * (target + 1) possible states, and each state is calculated
only once.

Space Complexity: O(n * target) for the DP array and O(n) for the
recursion stack.
*/

class Solution {
    private int length(int i,List<Integer> nums,int target,int[][] dp){
        if(target == 0) return 0;
        if(i == nums.size()) return -1;
         
        if(dp[i][target] != -2) return dp[i][target];

        int skip = length(i+1,nums,target,dp);

        int pick = -1;

        if(target - nums.get(i) >= 0){
            pick = length(i + 1, nums, target - nums.get(i), dp);
            if(pick != -1) pick += 1;
        }

       

        return dp[i][target] = Math.max(pick,skip);
    }


    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        //i -> 0 to n-1 | target -> 0 to target
        int[][] dp = new int[nums.size()][target+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -2;
            }
        }

        int ans =  length(0,nums,target,dp);

        return ans;
    }
}

