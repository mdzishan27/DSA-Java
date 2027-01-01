/*
Problem: 96. Unique Binary Search Trees
Difficulty: Medium

Approach: Dynamic Programming (Tabulation - Bottom-Up)

Intuition:
- We need to count the number of structurally unique BSTs that can be formed using values from 1 to n.
- Every node can be selected as the root.
- Once the root is selected, smaller values form the left subtree and larger values form the right subtree.
- The total number of BSTs depends on the number of possible left and right subtrees.

Approach:
1. Base Cases:
   - If n <= 1, return 1.
   - dp[0] = 1: One possible empty tree.
   - dp[1] = 1: One possible BST with one node.
   - dp[2] = 2: Two possible BSTs with two nodes.

2. Create DP Array:
   - Create dp[n+1].
   - dp[i] represents the number of structurally unique BSTs that can be formed using i nodes.

3. Try Every Node as Root:
   - The outer loop considers the number of nodes i, from 3 to n.
   - The inner loop selects each possible root position j, from 1 to i.

4. Calculate Left and Right Subtrees:
   - j-1 nodes will be present in the left subtree.
   - i-j nodes will be present in the right subtree.
   - dp[j-1] gives the number of possible left subtrees.
   - dp[i-j] gives the number of possible right subtrees.

5. Count All Combinations:
   - Multiply dp[j-1] * dp[i-j] because every possible left subtree can combine with every possible right subtree.
   - Add this result to dp[i] to include the combinations for the current root.
   - After trying every root, dp[i] contains the total number of unique BSTs with i nodes.

6. Return dp[n].

Why Dynamic Programming?
- The same smaller subproblems are used repeatedly.
- Instead of recalculating them recursively, we store their results in the dp array.
- Bottom-up tabulation calculates smaller answers first and uses them to build larger answers.

Key Idea:
- For every possible root:
  Total BSTs = Left Subtrees × Right Subtrees.
- Therefore:
  dp[i] = Σ (dp[j-1] * dp[i-j]), for j = 1 to i.
- This is the Catalan Number recurrence.

Time Complexity:
- O(n²)
  - Outer loop runs O(n) times.
  - Inner loop runs O(n) times for each outer iteration.

Space Complexity:
- O(n) for the DP array.
*/

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;
        int result = -1;

        while(low <= high){
            int mid = low + (high-low)/2;

            if(isBadVersion(mid)){
                result = mid;
                high = mid-1;
            }

            else low = mid+1;
        }

        return result;
    }
}
