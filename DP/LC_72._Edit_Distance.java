/*
Problem: 72. Edit Distance
Difficulty: Medium

Intuition:
We need to convert word1 into word2 using the minimum number of operations.
We compare characters from right to left.

If the characters match, no operation is required.
If they do not match, we have three choices: Delete, Insert, or Replace.
We explore all three possibilities and choose the one requiring the
minimum number of operations.

Approach:
1. Convert both strings into StringBuilder objects and start recursion
   from their last indices (i = m-1, j = n-1).

2. Base Cases:
   - If i == -1, word1 is exhausted. We need to insert all remaining
     characters of word2. Return j + 1.
   - If j == -1, word2 is exhausted. We need to delete all remaining
     characters of word1. Return i + 1.

3. Character Matching:
   If a.charAt(i) == b.charAt(j), both characters already match.
   No operation is required, so move both pointers backwards.

4. Character Mismatch:
   If the characters are different, explore three operations:

   - Delete:
     Delete the current character from word1.
     Move i backwards: minStep(i-1, j).

   - Insert:
     Insert the current character of word2 into word1.
     Move j backwards: minStep(i, j-1).

   - Replace:
     Replace the current character of word1 with the current character
     of word2.
     Move both pointers backwards: minStep(i-1, j-1).

5. Each operation costs 1, so add 1 to the minimum result among
   delete, insert, and replace.

Why These Three Operations?
- Delete removes an unwanted character from word1.
- Insert adds a missing character from word2.
- Replace changes an incorrect character of word1 into the required one.

Key Idea:
- Matching characters: Move both pointers without increasing the cost.
- Mismatching characters: Try all three operations and choose the minimum.
- When one string becomes empty, count the remaining characters in
  the other string as insertions or deletions.

Time Complexity: O(3^(m+n)) in the worst case because each mismatch
can generate three recursive calls. Matching characters generate one call.

Space Complexity: O(m+n) for the maximum recursion stack depth.

Note: This is the basic recursive solution without memoization.
*/

class Solution {

    public int minStep(int i,int j,StringBuilder a, StringBuilder b){
        if(i == -1) return j+1;
        if(j == -1) return i+1;

        if(a.charAt(i) == b.charAt(j)){
            return minStep(i-1,j-1,a,b);
        }

        else {
            int delete = minStep(i-1,j,a,b);
            int insert = minStep(i,j-1,a,b);
            int replace = minStep(i-1,j-1,a,b);

            return 1 + Math.min(delete,Math.min(insert,replace));
        }
    }

    public int minDistance(String word1, String word2) {
        StringBuilder a = new StringBuilder(word1);
        StringBuilder b = new StringBuilder(word2);

        int m = a.length();
        int n = b.length();

        return minStep(m-1,n-1,a,b);
    }
}


