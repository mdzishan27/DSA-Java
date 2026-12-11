/*
Problem: 494. Target Sum
Difficulty: Medium
Approach: Recursion (Pick + / Pick -)

Intuition:
We need to assign either '+' or '-' sign to every element in the array
so that the final expression equals the given target.
For every element, we have two choices: add it or subtract it.

Approach:
1. Start recursion from index 0 with the given target.
2. Base Case:
   - If all elements are processed (i == nums.length):
     - Return 1 if target == 0 because a valid expression is found.
     - Otherwise, return 0.
3. Add:
   - Assign a positive sign to the current element.
   - Since we are tracking the remaining target, subtract nums[i] from target.
   - Recursively call for the next index with target - nums[i].
4. Subtract:
   - Assign a negative sign to the current element.
   - Add nums[i] to target.
   - Recursively call for the next index with target + nums[i].
5. Return add + sub:
   - Count the valid ways obtained from both choices.

Why Recursion?
Every element has two possible sign assignments: '+' or '-'.
Recursion explores all possible combinations of these sign assignments.

Key Idea:
Instead of maintaining the current expression sum, we maintain the remaining target.
- Add choice: target - nums[i].
- Subtract choice: target + nums[i].
- When all elements are processed, target must become 0.

Time Complexity: O(2^n)
- Every element has two choices: '+' or '-'.
- In the worst case, all 2^n combinations are explored.

Space Complexity: O(n)
- Recursive call stack can go up to n levels.

Dry Run:
nums = [1, 1, 1], target = 1

One valid path:
Start target = 1

Assign +1 -> remaining target = 0
Assign +1 -> remaining target = -1
Assign -1 -> remaining target = 0

All elements are processed and target == 0.
This is one valid way.

Other valid expressions:
+1 -1 +1 = 1
-1 +1 +1 = 1

Total valid ways = 3

Output: 3
*/

class Solution {

    private int ways(int i, int[] nums, int target){

        if(i == nums.length){
            if(target == 0) return 1;
            else return 0;
        }
        int add = ways(i+1,nums,target - nums[i]);
        int sub = ways(i+1,nums,target + nums[i]);

        return (add+sub);

    }
    public int findTargetSumWays(int[] nums, int target) {
        return ways(0,nums,target);
    }
}




/*
Problem: 494. Target Sum
Difficulty: Medium
Approach: Recursion + Memoization (Top-Down DP)

Intuition:
We are given an array of numbers and need to assign either '+' or '-' to every element
so that the resulting expression equals the target.
For every element, we have two choices: add it or subtract it.
We use memoization to avoid recalculating the same states.

Approach:
1. Calculate the total sum of all elements in the array.
2. Start recursion from index 0 with res = 0.
3. Base Case:
   - If all elements are processed (i == nums.length):
     - Return 1 if res == target because one valid expression is found.
     - Otherwise, return 0.
4. Check DP:
   - If dp[i][res + sum] is not -1, return the previously calculated result.
   - We add sum to res because res can be negative, and array indices cannot be negative.
5. Add:
   - Include the current element with a positive sign:
     res + nums[i].
6. Subtract:
   - Include the current element with a negative sign:
     res - nums[i].
7. Store the Result:
   - Add the number of valid ways from both choices:
     add + sub.
   - Store the result in dp[i][res + sum].

Why Memoization?
The same (index, res) state can be reached through different combinations
of adding and subtracting elements.
Memoization avoids recalculating these states.


DP State:
- The current result (res) can range from -sum to +sum.
- Since array indices cannot be negative, we shift the result by adding sum.
- Therefore, the actual result res is mapped to index (res + sum).

Index Mapping:
res = -sum  -> index 0
res = 0     -> index sum
res = +sum  -> index 2 * sum

dp[i][res + sum] stores the number of ways to reach the target
starting from index i with the current result res.


Index Mapping:
dp[i][res + sum] -> ways(i, res)

Why this approach?
Each element must be assigned either a positive or negative sign.
Recursion explores both choices, while memoization stores previously
calculated results.

Key Idea:
- Add choice: res + nums[i].
- Subtract choice: res - nums[i].
- Count both valid possibilities using add + sub.
- Shift res by sum to convert negative values into valid DP indices.

Time Complexity: O(n * sum)
- There are n * (2 * sum + 1) possible states.
- Each state is calculated only once.
- Each state performs constant work.

Space Complexity: O(n * sum) + O(n)
- O(n * sum) for the DP array.
- O(n) for the recursive call stack.

Dry Run:
nums = [1, 1, 1], target = 1

Possible valid expressions:
+1 +1 -1 = 1
+1 -1 +1 = 1
-1 +1 +1 = 1

Total valid ways = 3

Output: 3
*/

class Solution {
    static int sum;

    private int ways(int i, int[] nums,int res, int target,int[][] dp){

        if(i == nums.length){
            if(res == target) return 1;
            else return 0;
        }

        if(dp[i][res+sum] != -1) return dp[i][res+sum];

        int add = ways(i+1,nums,res + nums[i],target,dp);
        int sub = ways(i+1,nums,res - nums[i],target,dp);

        return dp[i][res+sum] = (add+sub);

    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
      // i -> 0 to n-1 | target -> -sum to sum
      //dp[i][target + sum] -> ways(i,target)

        sum = 0;

        for(int ele : nums) sum += ele;

        int[][] dp = new int[n][2*sum+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        return ways(0,nums,0,target,dp);
    }
}
