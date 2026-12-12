/*
Problem: 2786. Visit Array Positions to Maximize Score
Difficulty: Medium
Approach: Recursion (Pick / Skip)

Intuition:
We need to find the maximum score by visiting array elements in increasing index order.
We must start from index 0.
Whenever we move to an element with a different parity than the previously selected element,
we subtract x from its value.
For every remaining element, we have two choices: pick it or skip it.

Approach:
1. Start from index 0:
   - The first element is compulsory, so add nums[0] to the initial score.
   - Set the initial parity as nums[0] % 2.
2. Start recursion from index 1.
3. Base Case:
   - If i == nums.length, return 0 because no more elements can be selected.
4. Skip:
   - Ignore the current element and move to the next index.
   - Keep the previous parity unchanged because no new element is selected.
5. Pick:
   - Select the current element and add its value to the score.
   - If its parity differs from the previous selected element's parity,
     subtract x from its value.
   - Update parity to nums[i] % 2 for the next recursive call.
6. Return:
   - Use Math.max(pick, skip) to choose the maximum score.

Why Pick / Skip Recursion?
At every index, we have two choices:
- Pick the current element.
- Skip the current element.
Recursion explores both possibilities and finds the maximum achievable score.

Key Idea:
- Skip: Move forward without changing parity.
- Pick: Add the element's value, apply the parity penalty if required,
  and update the parity.
- Index 0 is always selected.

Time Complexity: O(2^n)
- Each element has two choices: pick or skip.
- In the worst case, all possible combinations are explored.

Space Complexity: O(n)
- Recursive call stack can go up to n levels.

Dry Run:
nums = [2, 3, 6], x = 4

Start with nums[0] = 2
Initial score = 2
Initial parity = Even (0)

Choice 1: Pick 3
- Parity changes from even to odd.
- Score = 2 + 3 - 4 = 1

Choice 2: Skip 3 and pick 6
- Parity remains even.
- Score = 2 + 6 = 8

Maximum Score = 8

Output: 8
*/

class Solution {
    public long find(int i, int parity, int[] nums, int x) {
        if(i == nums.length) return 0;
         
        long skip = find(i+1,parity,nums,x);

        long value = nums[i];
        if(nums[i] % 2 != parity) value -= x;

        long pick = value + find(i+1,nums[i] % 2,nums,x);
        
        return Math.max(pick,skip);
    }

    public long maxScore(int[] nums, int x) {
        return nums[0] + find(1,nums[0] % 2,nums,x);
    }
}
