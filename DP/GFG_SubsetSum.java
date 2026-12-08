/*
Problem: Subset Sum
Approach 1: Basic Recursion

Intuition:
- We need to check whether there exists a subset whose sum is equal to the given target.
- For every element, we have two choices: either pick it or skip it.
- We explore both choices recursively and return true if any one of them gives the target sum.

Approach: Recursion
1. Start recursion from index 0 with sum = 0.
2. Base Case: If i == arr.length, all elements have been considered. Check whether the current sum is equal to the target. If yes, return true; otherwise, return false.
3. Calculate skip by moving to the next index without including the current element.
4. Check whether sum + arr[i] > target. If it exceeds the target, we cannot pick the current element, so return skip.
5. Otherwise, calculate pick by adding the current element to the sum and moving to the next index.
6. Return skip || pick because we only need one of the two choices to produce the target sum.

Why Recursion?
- Every element gives us two choices: pick or skip.
- We explore both possibilities to check whether any subset can form the target sum.
- Moving to i + 1 ensures that each element is considered only once.

Key Idea:
- Pick: Include the current element and add its value to the sum.
- Skip: Ignore the current element and move forward.
- If either choice produces the target sum, return true.

Important Observation:
- The condition (sum + arr[i] > target) is valid only when all array elements are positive.
- If negative numbers are present, skipping an element based on this condition may give an incorrect result.

Time Complexity: O(2^n)
- Every element has two choices: pick or skip.
- In the worst case, we explore all possible subsets.

Space Complexity: O(n)
- The recursion stack can go up to n calls deep.
*/

package DP;

public class SubsetSum {
    public static void main(String[] args) {
        int[] arr = {8,5,2,4};
        int target = 9;

        System.out.println(subset(0,0,arr,target));
    } 

    private static boolean subset(int i, int sum, int[] arr, int target) {
        if(i == arr.length){
            if(sum == target) return true;
            else return false;
        }

        boolean skip = subset(i+1,sum,arr,target);
        if(sum + arr[i] > target) return skip; //only valid for +ve value 
        boolean pick = subset(i+1,sum + arr[i],arr,target);

        return skip || pick;

    }
}


/*
Problem: Subset Sum
Approach: Recursion (Pick / Skip)

Intuition:
We need to check whether any subset of the given array has a sum equal to the target.
For every element, we have two choices: either include it in the subset or skip it.

Approach:
1. Start from index 0 with the given target.
2. Base Case:
   - If all elements are processed (i == arr.length), check whether target == 0.
   - If target is 0, a valid subset is found, so return true.
   - Otherwise, return false.
3. Skip:
   - First, recursively move to the next index without changing the target.
4. Pick:
   - If target - arr[i] is negative, skip the pick operation.
   - Otherwise, include the current element by reducing the target:
     target - arr[i].
5. Return skip || pick:
   - If either choice finds a valid subset, return true.

Why Recursion?
Each element has two possible choices: pick or skip.
Recursion explores these choices until a valid subset is found.

Key Idea:
Instead of maintaining the current sum, reduce the remaining target whenever an element is picked.

Time Complexity: O(2^n)
- Each element has two choices: pick or skip.
- In the worst case, all possible subsets are explored.

Space Complexity: O(n)
- Recursive call stack can go up to n levels.

Note:
The early pruning condition (target - arr[i] < 0) is valid only when all array elements are positive.
*/

package DP;

public class SubsetSum {
    public static void main(String[] args) {
        int[] arr = {8,5,2,4};
        int target = 9;

        System.out.println(subset(0,arr,target));
    }

    private static boolean subset(int i,int[] arr, int target) {
        if(i == arr.length){
            if(target == 0) return true;
            else return false;
        }

        boolean skip = subset(i+1,arr,target);
        if(target - arr[i] < 0) return skip; //only valid for +ve value
        boolean pick = subset(i+1,arr,target - arr[i]);

        return skip || pick;

    }
}


/*
Problem: Subset Sum
Approach: Recursion + Memoization (Top-Down DP)

Intuition:
We need to check whether any subset of the array has a sum equal to the target.
For every element, we have two choices: pick it or skip it.
We use DP to store the result of already calculated states.

Approach:Memoization
1. Start from index 0 with the given target.
2. Base Case:
   - If all elements are processed (i == arr.length), return true if target == 0.
   - Otherwise, return false.
3. Check DP:
   - If dp[i][target] is not -1, the state is already calculated.
   - Return true if its stored value is 1; otherwise, return false.
4. Skip:
   - Move to the next index without changing the target.
5. Pick:
   - If target - arr[i] is negative, skip the pick operation.
   - Otherwise, include the current element and reduce the target by arr[i].
6. Store the result:
   - Store 1 if either pick or skip gives true.
   - Store 0 if both choices give false.
7. Return the stored answer.

Why Memoization?
The same (index, target) state can be reached through different recursive paths.
Memoization avoids recalculating these states.

Key Idea:
dp[i][target] represents whether a subset from index i onwards
can form the remaining target.

Time Complexity: O(n * target)
- There are n * (target + 1) possible states.
- Each state is calculated only once.
- Each state performs constant work apart from recursive calls.

Space Complexity: O(n * target) + O(n)
- O(n * target) for the DP array.
- O(n) for the recursive call stack.

Note:
The pruning condition (target - arr[i] < 0) is valid only when
all array elements are positive.
*/

public static void main(String[] args) {
        int[] arr = {8,5,2,4};
        int target = 9;
        // i -> 0 to n-1 | target = target to 0;
        int[][] dp = new int[arr.length][target+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        System.out.println(subset(0,arr,target,dp));
    }

    private static boolean subset(int i,int[] arr, int target,int[][] dp) {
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

