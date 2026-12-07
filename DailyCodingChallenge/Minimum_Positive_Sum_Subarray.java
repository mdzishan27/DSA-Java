/*
Problem: Minimum Sum Subarray
Difficulty: Easy

Intuition:
- We need to find the minimum sum among all subarrays whose length is between l and r.
- The subarray must have a positive sum.
- We use two loops to generate all possible contiguous subarrays and calculate their sums.

Approach: Brute Force
1. Initialize minSum = Integer.MAX_VALUE to store the minimum valid subarray sum.
2. Use the outer loop with i to select the starting index of the subarray.
3. Initialize currentSum = 0 for every new starting index because we calculate the sum of each subarray separately.
4. Use the inner loop with j to extend the subarray from the starting index to the end of the array.
5. Add nums.get(j) to currentSum to maintain the sum of the current subarray.
6. Calculate the current subarray length using j - i + 1.
7. If length > r, break the inner loop because we don't need to consider subarrays longer than r.
8. If length >= l and currentSum > 0, the current subarray satisfies both conditions:
   - Its length is within the given range [l, r].
   - Its sum is positive.
9. Update minSum using Math.min() to keep the smallest valid subarray sum.
10. After checking all possible subarrays, return -1 if minSum is still Integer.MAX_VALUE, meaning no valid subarray was found.
11. Otherwise, return minSum.

Why Brute Force?
- We need to consider all possible starting and ending positions to find the minimum valid subarray sum.
- Using two nested loops allows us to generate every possible contiguous subarray and calculate its sum.

Key Idea:
- Fix a starting index and extend the subarray using the second loop.
- Maintain the running sum instead of recalculating it from scratch.
- Consider only subarrays with lengths between l and r and positive sums.
- Keep track of the minimum valid sum.

Time Complexity: O(n^2)
- The outer loop runs n times.
- The inner loop can also run up to n times in the worst case.
- Therefore, the overall time complexity is O(n^2).

Space Complexity: O(1)
- Only a few variables are used to maintain the current sum, length, and minimum sum.
- No additional data structure is used.
*/

class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();

        int minSum = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            int currentSum = 0;

            for(int j=i; j<n; j++){
                currentSum += nums.get(j);
                int length = j - i + 1;

                if(length > r) break;

                if(length >= l && currentSum > 0){
                    minSum = Math.min(minSum,currentSum);
                }
            } 
        }
 
        if(minSum == Integer.MAX_VALUE) return -1;

        return minSum;
    }
}
