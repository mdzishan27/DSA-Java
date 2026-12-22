/*
Problem: 583. Delete Operation for Two Strings
Difficulty: Medium

Intuition:
- We need to make both strings equal using the minimum number of deletions.
- Instead of directly trying all deletion possibilities, we can use the Longest Common Subsequence (LCS).
- The LCS represents the characters that can be retained in both strings without changing their relative order.
- All characters outside the LCS must be deleted.

Approach:
1. Calculate the LCS of both strings using the recursive LCS approach with memoization.

2. Find the number of characters to delete from the first string:
   - word1.length() - LCS.

3. Find the number of characters to delete from the second string:
   - word2.length() - LCS.

4. Add both deletion counts to get the minimum total deletions.

5. Return the result using the formula:
   - Minimum Deletions = m + n - 2 * LCS.

Why This Approach?
- The common subsequence can be retained in both strings.
- Characters not included in the LCS must be deleted.
- Using LCS avoids exploring every possible deletion sequence directly.

Key Idea:
- LCS = Maximum number of characters that can remain common.
- Deletions from word1 = m - LCS.
- Deletions from word2 = n - LCS.

Formula:
Minimum Deletions = m + n - 2 * LCS.

Time Complexity:
- O(m * n) for calculating LCS using memoization.
- O(1) for calculating the final answer.

Space Complexity:
- O(m * n) for the DP array.
- O(m + n) for the recursion stack in the worst case.
*/

class Solution {
    public int lcs(int i, int j,StringBuilder a, StringBuilder b,int[][] dp){
       if(i<0 || j<0) return 0;

       if(dp[i][j] != -1) return dp[i][j];

       if(a.charAt(i) == b.charAt(j)) 
           return 1 + lcs(i-1,j-1,a,b,dp);

        else {
            return dp[i][j] = Math.max(lcs(i,j-1,a,b,dp),lcs(i-1,j,a,b,dp));
        }
    }

    public int longestCommonSubsequence(String text1, String text2) {

        StringBuilder a = new StringBuilder(text1);
        StringBuilder b = new StringBuilder(text2);

        int m = a.length();
        int n = b.length();

        //i -> m-1 to 0 | j -> n-1 to 0
        int[][] dp = new int[m][n];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

       return lcs(m-1,n-1,a,b,dp);        
    }
    
    public int minDistance(String word1, String word2) {
      
       int lcs = longestCommonSubsequence(word1,word2);

       return word1.length() + word2.length() - 2 * lcs;
        
    }
}












/*
Problem: 583. Delete Operation for Two Strings
Difficulty: Medium

Intuition:
- We need to make both strings equal by deleting the minimum number of characters.
- We compare characters from the end of both strings using two pointers.
- If characters match, no deletion is required.
- If characters do not match, we have two choices: delete from the first string or delete from the second string.
- We explore both choices and take the minimum number of deletions.

Approach:
1. Convert both strings into StringBuilder objects and start with their last indices i and j.

2. Base Cases:
   - If i == -1, the first string is exhausted. Delete all remaining characters of the second string, so return j + 1.
   - If j == -1, the second string is exhausted. Delete all remaining characters of the first string, so return i + 1.

3. If Characters Match:
   - If a.charAt(i) == b.charAt(j), both characters can be retained.
   - Move both pointers backward without performing any deletion.

4. If Characters Do Not Match:
   - Explore two possibilities:
     a. Delete the current character from the first string:
        deleteStep(i - 1, j)
     b. Delete the current character from the second string:
        deleteStep(i, j - 1)

   - Add 1 for the current deletion.
   - Take the minimum of both possibilities.

5. Return the minimum number of deletions required to make both strings equal.

Why This Approach?
- When characters match, keeping them is always beneficial because no deletion is needed.
- When characters differ, either character can be deleted.
- Recursion explores both possibilities to find the minimum number of deletions.

Key Idea:
- Match: Move both pointers.
- Mismatch: Try deleting from either string.
- Choose the minimum number of operations.

Time Complexity:
- O(2^(m+n)) in the worst case due to repeated recursive branching.

Space Complexity:
- O(m+n) for the recursion stack in the worst case.

*/


class Solution {
    public int deleteStep(int i,int j, StringBuilder a,StringBuilder b){
        if(i == -1) return j+1;
        if(j == -1) return i+1;

        if(a.charAt(i) == b.charAt(j)){
            return deleteStep(i-1,j-1,a,b);
        }

        else {
            int deleteA = deleteStep(i-1,j,a,b);
            int deleteB = deleteStep(i,j-1,a,b);

            return 1 + Math.min(deleteA, deleteB);
        }
    }
    public int minDistance(String word1, String word2) {
        StringBuilder a = new StringBuilder(word1);
        StringBuilder b = new StringBuilder(word2);

        int m = a.length();
        int n = b.length();

        return deleteStep(m-1,n-1,a,b);

        
    }
}


/*
Problem: 583. Delete Operation for Two Strings
Difficulty: Medium

Intuition:
- We need to make both strings equal using the minimum number of deletions.
- We compare characters from the end of both strings using two pointers.
- If characters match, no deletion is required.
- If characters do not match, we can delete from either string.
- We use Memoization to avoid recalculating the same states.

Approach:
1. Convert both strings into StringBuilder objects and start with their last indices i and j.

2. Base Cases:
   - If i == -1, the first string is exhausted. Delete all remaining characters of the second string and return j + 1.
   - If j == -1, the second string is exhausted. Delete all remaining characters of the first string and return i + 1.

3. Memoization:
   - dp[i][j] stores the minimum deletions required to make the prefixes a[0...i] and b[0...j] equal.
   - If dp[i][j] != -1, return the previously calculated result.

4. If Characters Match:
   - If a.charAt(i) == b.charAt(j), no deletion is needed for these characters.
   - Move both pointers backward.
   - Store the result in dp[i][j].

5. If Characters Do Not Match:
   - Explore two possibilities:
     a. Delete the current character from the first string:
        deleteStep(i - 1, j)
     b. Delete the current character from the second string:
        deleteStep(i, j - 1)

   - Add 1 for the current deletion.
   - Take the minimum of both choices and store it in dp[i][j].

6. Return the minimum number of deletions required to make both strings equal.

Why Memoization?
- The recursive approach can calculate the same (i, j) state multiple times.
- Memoization stores the result of each state in the DP array.
- This avoids repeated calculations and improves the time complexity.

Key Idea:
- Matching characters: Move both pointers without deletion.
- Different characters: Try deleting from either string.
- Choose the minimum number of deletions.

Time Complexity:
- O(m * n), where m and n are the lengths of the two strings.
- Each DP state is calculated at most once.

Space Complexity:
- O(m * n) for the DP array.
- O(m + n) for the recursion stack in the worst case.
*/

class Solution {
    public int deleteStep(int i,int j, StringBuilder a,StringBuilder b,int[][] dp){
        if(i == -1) return j+1;
        if(j == -1) return i+1;

        if(dp[i][j] != -1) return dp[i][j];

        if(a.charAt(i) == b.charAt(j)){
            return dp[i][j] = deleteStep(i-1,j-1,a,b,dp);
        }

        else {
            int deleteA = deleteStep(i-1,j,a,b,dp);
            int deleteB = deleteStep(i,j-1,a,b,dp);

            return dp[i][j] =  1 + Math.min(deleteA, deleteB);
        }
    }
    public int minDistance(String word1, String word2) {
        StringBuilder a = new StringBuilder(word1);
        StringBuilder b = new StringBuilder(word2);

        int m = a.length();
        int n = b.length();

        int[][] dp = new int[m][n];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }

        return deleteStep(m-1,n-1,a,b,dp);

        
    }
}



