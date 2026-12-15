/*
Problem: 72. Edit Distance
Difficulty: Medium

Intuition:
We need to convert word1 into word2 using the minimum number of operations.
At every position, we compare the characters of both strings.

If the characters match, no operation is required.
If they do not match, we have three choices:
1. Delete a character.
2. Insert a character.
3. Replace a character.

We explore all three choices and select the one requiring the minimum
number of operations.

Approach:
1. Convert both strings into StringBuilder objects so that we can easily
   access characters using their indices.

2. Start recursion from the last indices of both strings:
   i = word1.length() - 1
   j = word2.length() - 1

3. Base Cases:
   - If i == -1, word1 is exhausted. We need to insert all remaining
     characters of word2, so return j + 1.
   - If j == -1, word2 is exhausted. We need to delete all remaining
     characters of word1, so return i + 1.

4. Character Matching:
   If a.charAt(i) == b.charAt(j), both characters already match.
   No operation is required, so move both indices backwards.

5. Character Mismatch:
   If the characters are different, explore three operations:

   - Delete:
     Remove the current character from word1.
     Move i to i - 1 while j remains unchanged.

   - Insert:
     Insert the required character into word1.
     Move j to j - 1 while i remains unchanged.

   - Replace:
     Replace the current character of word1 with the required character.
     Move both i and j to i - 1 and j - 1.

6. Add 1 for the operation performed and return the minimum
   among delete, insert and replace.

Why These Three Operations?
- Delete reduces the length of word1.
- Insert satisfies one character of word2 without consuming a character
  from word1.
- Replace satisfies both current characters in one operation.

Key Idea:
If characters match, move both pointers without increasing the operation
count. Otherwise, try all three possible operations and choose the minimum.

Time Complexity: O(3^(m+n)) in the worst case, as each mismatch can
generate three recursive calls. Matching characters generate one call.

Space Complexity: O(m+n) for the maximum recursion stack depth.

Here, m and n represent the lengths of word1 and word2 respectively.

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
