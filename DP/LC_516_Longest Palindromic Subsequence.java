/*
Problem: 516. Longest Palindromic Subsequence
Difficulty: Medium

Intuition:
A palindrome reads the same forwards and backwards.
Instead of directly finding the longest palindromic subsequence,
we use the Longest Common Subsequence (LCS) pattern.

The key observation is that the Longest Palindromic Subsequence (LPS)
of a string is equal to the LCS of the original string and its reverse.

Approach:
1. Reverse the given string using StringBuilder's reverse() method.

2. Apply the Longest Common Subsequence (LCS) algorithm between:
   - Original string (s)
   - Reversed string (reverse(s))

3. Start recursion from the last indices of both strings.

4. Base Case:
   If i < 0 or j < 0, return 0 because one of the strings has
   no characters left to compare.

5. Character Matching:
   If a.charAt(i) == b.charAt(j), both characters are part of the
   common subsequence.
   Add 1 and move both pointers backwards.

6. Character Mismatch:
   If the characters are different, explore two possibilities:
   - Move j backwards and keep i unchanged.
   - Move i backwards and keep j unchanged.

   Return the maximum of both choices.

7. The LCS length obtained between the original string and its reverse
   gives the length of the Longest Palindromic Subsequence.

Why Use LCS?
A palindromic subsequence reads the same in both forward and reverse
directions. Therefore, finding the common subsequence between the
original string and its reverse gives the LPS length.

Key Idea:
LPS(s) = LCS(s, reverse(s))

We reuse the same LCS recursion pattern and simply provide the reversed
string as the second input.

Time Complexity:
O(2^(m+n)) in the worst case for the recursive LCS approach,
where m and n are the lengths of the two strings.
Since both strings have length n, this is O(2^(2n)).

Space Complexity:
O(m+n) for the recursion stack.
String reversal also takes O(n) extra space.

Note: This is the recursive solution without memoization.
*/

 public int lcs(int i,int j, StringBuilder a, StringBuilder b){
        if(i<0 || j<0) return 0;
        
        if(a.charAt(i) == b.charAt(j)) {
            return 1 + lcs(i-1,j-1,a,b);
        }

        else {
            return Math.max(lcs(i,j-1,a,b),lcs(i-1,j,a,b));
        }

        
    }

    public int longestCommonSubsequence(String text1, String text2) {
        StringBuilder a = new StringBuilder(text1);
        StringBuilder b = new StringBuilder(text2);

        int m = a.length();
        int n = b.length();

        return lcs(m-1,n-1,a,b);
    }




    public String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }

    public int longestPalindromeSubseq(String s) {

        return longestCommonSubsequence(s,reverse(s));
    }
}


/*
Problem: 1143. Longest Common Subsequence
Difficulty: Medium

Intuition:
We need to find the length of the longest subsequence common to both strings.
At every index, we compare the current characters of both strings.

If characters match, include that character in the LCS.
If they do not match, explore two possibilities and choose the maximum length.

We use memoization to avoid solving the same pair of indices repeatedly.

Approach:
1. Convert both strings into StringBuilder objects and start recursion
   from their last indices.

2. Base Case:
   If i < 0 or j < 0, return 0 because one of the strings has no
   characters left to compare.

3. Memoization:
   Define dp[i][j] as the length of the LCS between the prefixes
   a[0...i] and b[0...j].

   If dp[i][j] != -1, return the previously calculated result.

4. Character Matching:
   If a.charAt(i) == b.charAt(j):
   - Include the matching character.
   - Move both pointers backwards.
   - Add 1 to the recursive result.

5. Character Mismatch:
   If the characters are different, explore two possibilities:
   - Move j backwards while keeping i unchanged.
   - Move i backwards while keeping j unchanged.

   Store and return the maximum of both results.

6. Store the calculated result in dp[i][j] so that the same state
   is not calculated again.

Why Memoization?
Different recursive paths can reach the same pair of indices.
Memoization stores the answer for each pair and avoids repeated work.

Key Idea:
- Matching characters: 1 + lcs(i-1, j-1).
- Different characters: max(lcs(i, j-1), lcs(i-1, j)).
- Each DP state represents a pair of indices.

Time Complexity: O(m * n)
There are m * n possible states, and each state is calculated once.

Space Complexity: O(m * n)
O(m * n) for the DP array and O(m + n) for the recursion stack.
*/

class Solution {

    public int lcs(int i,int j, StringBuilder a, StringBuilder b,int[][] dp){
        if(i<0 || j<0) return 0;
        
        if(dp[i][j] != -1) return dp[i][j];

        if(a.charAt(i) == b.charAt(j)) {
            return 1 + lcs(i-1,j-1,a,b,dp);
        }

        else {
            return dp[i][j] = Math.max(lcs(i,j-1,a,b,dp),lcs(i-1,j,a,b,dp));
        }

        
    }

    public int longestCommonSubsequence(String text1, String text2) {
        StringBuilder a = new StringBuilder(text1);
        StringBuilder b = new StringBuilder(text2);

        int m = a.length();
        int n = b.length();

        int[][] dp = new int[m][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                dp[i][j] = -1;
            }
        }

        return lcs(m-1,n-1,a,b,dp);
    }
