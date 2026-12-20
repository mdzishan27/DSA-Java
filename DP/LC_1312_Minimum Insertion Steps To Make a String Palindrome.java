/*
Problem: 1312. Minimum Insertion Steps to Make a String Palindrome
Difficulty: Hard

Intuition:
- To make a string palindrome, we need to insert the minimum number of characters.
- Instead of directly finding the insertions, we can find the Longest Palindromic Subsequence (LPS).
- LPS can be calculated using LCS between the original string and its reverse.
- Minimum insertions = String Length - LPS.

Approach:
1. Reverse the original string to get another string.
2. Calculate the Longest Common Subsequence (LCS) between the original string and its reverse.
3. Use recursion with two pointers i and j, starting from the last indices of both strings.

4. Base Case:
   - If i < 0 or j < 0, return 0 because one string has been completely traversed.

5. If characters match:
   - If a.charAt(i) == b.charAt(j), include that character in the LCS.
   - Move both pointers backward and add 1 to the result.

6. If characters do not match:
   - Explore two possibilities:
     a. Skip the current character of the second string: lcs(i, j-1).
     b. Skip the current character of the first string: lcs(i-1, j).
   - Return the maximum of both possibilities.

7. Finally:
   - LPS = LCS(original string, reversed string).
   - Minimum Insertions = s.length() - LPS.

Why This Approach?
- A palindrome reads the same forward and backward.
- The longest palindromic subsequence represents the maximum number of characters that can remain unchanged.
- All remaining characters need to be inserted to make the string a palindrome.

Key Idea:
Minimum Insertions = n - LPS
LPS = LCS(s, reverse(s))

Time Complexity:
- O(2^(m+n)) in the worst case due to recursive branching in LCS.
- m and n are the lengths of the two strings.

Space Complexity:
- O(m+n) for the recursion stack in the worst case.
*/


class Solution {

    public int lcs(int i, int j, StringBuilder a, StringBuilder b) {
        if (i < 0 || j < 0)
            return 0;

        if (a.charAt(i) == b.charAt(j))
            return 1 + lcs(i - 1, j - 1, a, b);

        else {
            return Math.max(lcs(i, j - 1, a, b), lcs(i - 1, j, a, b));
        }
    }

    public int longestCommonSubsequence(String text1, String text2) {

        StringBuilder a = new StringBuilder(text1);
        StringBuilder b = new StringBuilder(text2);

        int m = a.length();
        int n = b.length();

        return lcs(m - 1, n - 1, a, b);
    }

    public String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }

    public int minInsertions(String s) {

        int lps = longestCommonSubsequence(s, reverse(s));

        return s.length() - lps;

    }
}



/*
Problem: 1312. Minimum Insertion Steps to Make a String Palindrome
Difficulty: Hard

Intuition:
- We need to find the minimum number of insertions required to make a string palindrome.
- Instead of directly finding the insertions, we can find the Longest Palindromic Subsequence (LPS).
- LPS can be calculated using LCS between the original string and its reverse.
- Minimum Insertions = String Length - LPS.
- We use Memoization to optimize the recursive LCS approach by storing previously calculated states.

Approach:
1. Reverse the original string to create another string.

2. Calculate LCS:
   - Find the Longest Common Subsequence between the original string and its reverse.
   - Use two pointers i and j, starting from the last indices of both strings.

3. Base Case:
   - If i < 0 or j < 0, return 0 because one of the strings has been completely traversed.

4. Memoization:
   - dp[i][j] stores the LCS length between prefixes a[0...i] and b[0...j].
   - If dp[i][j] != -1, return the previously calculated result.

5. If characters match:
   - If a.charAt(i) == b.charAt(j), include the matching character.
   - Move both pointers backward and add 1.
   - Store the result in dp[i][j].

6. If characters do not match:
   - Explore two possibilities:
     a. Skip the current character of the second string: lcs(i, j-1).
     b. Skip the current character of the first string: lcs(i-1, j).
   - Take the maximum of both results and store it in dp[i][j].

7. Calculate Minimum Insertions:
   - LPS = LCS(original string, reversed string).
   - Minimum Insertions = s.length() - LPS.

Why Memoization?
- In the recursive approach, the same (i, j) state can be calculated multiple times.
- Memoization stores each calculated state in the DP array.
- This avoids repeated calculations and improves the time complexity from exponential to polynomial.

Key Idea:
- LPS = LCS(s, reverse(s))
- Minimum Insertions = n - LPS

Time Complexity:
- O(m * n), where m and n are the lengths of the two strings.
- Each DP state is calculated at most once.

Space Complexity:
- O(m * n) for the DP array.
- O(m + n) for the recursion stack in the worst case.
*/

class Solution {

    public int lcs(int i, int j, StringBuilder a, StringBuilder b,int[][] dp) {
        if (i < 0 || j < 0)
            return 0;

        if(dp[i][j] != -1) return dp[i][j];

        if (a.charAt(i) == b.charAt(j))
            return dp[i][j] = 1 + lcs(i - 1, j - 1, a, b,dp);

        else {
            return dp[i][j] = Math.max(lcs(i, j - 1, a, b,dp), lcs(i - 1, j, a, b,dp));
        }
    }

    public int longestCommonSubsequence(String text1, String text2) {

        StringBuilder a = new StringBuilder(text1);
        StringBuilder b = new StringBuilder(text2);

        int m = a.length();
        int n = b.length();

        int[][] dp = new int[m][n];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        return lcs(m - 1, n - 1, a, b,dp);
    }

    public String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }

    public int minInsertions(String s) {

        int lps = longestCommonSubsequence(s, reverse(s));

        return s.length() - lps;

    }
}
