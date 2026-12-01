/*
Problem: Check if All A's Appears Before All B's
Approach: Single Pass (Greedy)

1. Traverse the string from left to right using a loop.
2. Use a boolean variable 'seenB' to keep track of whether we have encountered the character 'b'.
   - Initially, seenB = false.
3. If the current character is 'b', set seenB = true.
4. If the current character is 'a' and seenB is already true, return false.
   - This means an 'a' appears after a 'b', violating the required order.
5. If the traversal completes without finding such a case, return true.

Why This Approach?
We only need to track whether a 'b' has appeared. Once we encounter the first 'b', no 'a' should appear afterward. Therefore, a single boolean variable is sufficient.

Key Idea:
All 'a's must appear before all 'b's. Once we encounter a 'b', encountering any 'a' makes the string invalid.

Time Complexity: O(n)
- We traverse the string once, where n is the length of the string.
- Each character is checked in O(1) time.

Space Complexity: O(1)
- We use only a boolean variable and a character variable.
- No additional data structure is required.
*/

class Solution {
    public boolean checkString(String s) {

        int n = s.length();

        boolean seenB = false;
        
       for(int i=0; i<n; i++){
         char ch = s.charAt(i);
         if(ch == 'b') seenB = true;

         else if(seenB) return false;
       }

       return true;
    }
}
