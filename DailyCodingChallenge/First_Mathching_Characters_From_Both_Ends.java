/*
Problem: First Matching Index
Difficulty: Easy

Intuition:
- We use two pointers to compare characters from both ends of the string.
- If the characters at both positions match, we return the smaller index.
- Otherwise, we move both pointers towards the middle to check the next pair.

Approach: Two Pointers
1. Initialize i = 0 to start from the beginning of the string.
2. Initialize j = n - 1 to start from the end of the string.
3. Use a while loop while i <= j because we need to compare characters until the pointers cross or meet.
4. Compare s.charAt(i) and s.charAt(j) because we need to check whether the characters at both positions are equal.
5. If both characters match, return Math.min(i, j) to get the smaller of the two indices.
6. Otherwise, increment i and decrement j because we need to move both pointers towards the middle.
7. If no matching characters are found, return -1.

Why Two Pointers?
- Instead of checking characters using separate loops, we compare characters from both ends simultaneously.
- This reduces unnecessary comparisons and allows us to traverse the string in a single pass.

Key Idea:
- Compare characters from the beginning and end.
- If they match, return the smaller index.
- Otherwise, move both pointers towards the middle.

Time Complexity: O(n)
- In the worst case, both pointers traverse approximately half of the string.

Space Complexity: O(1)
- Only two pointers are used without any additional data structure.
*/

class Solution {
    public int firstMatchingIndex(String s) {
        
        int n = s.length();

        int i = 0;
        int j = n-i-1;

        while(i<=j){
            if(s.charAt(i) == s.charAt(j))  return Math.min(i,j);
            else {
                i++;
                j--;
            }
        }
        return -1;
    }
}
