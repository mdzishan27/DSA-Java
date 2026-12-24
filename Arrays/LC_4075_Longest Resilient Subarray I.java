/*
 * Problem: 4075. Longest Resilient Subarray I
 * Difficulty: Medium
 *
 * Intuition:
 * A subarray is resilient if deleting any one element makes the
 * remaining sum divisible by k.
 *
 * If the total sum is S and an element is x, then:
 * (S - x) % k == 0
 *
 * This means S % k must be equal to x % k.
 * Therefore, every element in a resilient subarray must have
 * the same remainder when divided by k.
 *
 * Approach:
 *
 * 1. Group Consecutive Elements:
 *    - Calculate the remainder of each element using ele % k.
 *    - If the current remainder matches prevRem, increase len.
 *    - Otherwise, the previous group ends, so process it and
 *      start a new group with len = 1.
 *
 * 2. Check Valid Lengths:
 *    - For a group where every element has the same remainder,
 *      rem, the total sum remainder for a subarray of length L is:
 *
 *          sumRem = (L * rem) % k
 *
 *    - After deleting one element, the remaining sum must be
 *      divisible by k.
 *
 *          (sumRem - rem + k) % k == 0
 *
 *    - Start checking from the largest possible length (len).
 *      If it is not valid, decrease the length and check again.
 *
 * 3. Update Maximum Length:
 *    - As soon as a valid length is found, update maxLen.
 *    - Break because smaller lengths cannot give a better
 *      answer for the current group.
 *
 * 4. Process the Last Group:
 *    - After the loop, process the remaining group because
 *      it does not encounter a new remainder to trigger processing.
 *
 * Why This Approach?
 * - Grouping avoids checking every possible subarray.
 * - Every resilient subarray must contain elements with the
 *   same remainder.
 * - Checking lengths from largest to smallest finds the
 *   maximum valid length for each group.
 *
 * Key Idea:
 * A subarray is resilient only when all its elements have
 * the same remainder and:
 *
 *          ((L * rem) - rem) % k == 0
 *
 * Time Complexity:
 * - O(n) for traversing the array.
 * - O(n) worst case for checking lengths across all groups.
 * - Overall: O(n^2) worst case.
 *
 * Space Complexity:
 * - O(1), as only a few variables are used.
 */

class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int maxLen = 0;

        int len = 0;

        int prevRem = -1;

        for(int ele : nums){
            int rem = ele % k;

            if(rem == prevRem) len++;

            else {
                int currLen = len;
                while(currLen >= 1){
                  long sumRem = ((long)(currLen*prevRem % k));

                    if((sumRem - prevRem + k) % k == 0){

                        maxLen = Math.max(maxLen, currLen);

                        break;

                    }

                    currLen--;
                }

                len = 1;
                prevRem = rem;
            }
              
        }    
        
           ///process last group
                int currLen = len;
                while(currLen >= 1){
                  long sumRem = ((long)(currLen*prevRem % k));

                    if((sumRem - prevRem + k) % k == 0){

                        maxLen = Math.max(maxLen, currLen);

                        break;

                    }

                    currLen--;
                }

                

          
        

        

        return maxLen;
    }
}
