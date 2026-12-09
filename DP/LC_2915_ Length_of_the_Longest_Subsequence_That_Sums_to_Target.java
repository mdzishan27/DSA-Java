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
