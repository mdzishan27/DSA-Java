/*
Problem: 96. Unique Binary Search Trees
Difficulty: Medium

Approach: Recursion (Catalan Number Pattern)

Intuition:
- We need to find the number of structurally unique Binary Search Trees (BSTs) that can be formed using values from 1 to n.
- In a BST, all values smaller than the root must be in the left subtree, and all values greater than the root must be in the right subtree.
- We try every possible value as the root and count the combinations formed by its left and right subtrees.

Approach:
1. Base Case:
   - If n == 0 or n == 1, return 1.
   - With zero nodes, there is one empty tree.
   - With one node, only one BST is possible.

2. Try Every Node as Root:
   - Run a loop from i = 0 to n-1.
   - Each i represents the number of nodes placed in the left subtree.
   - The remaining n-1-i nodes are placed in the right subtree.
   - One node is reserved for the root.

3. Calculate Combinations:
   - ways(i) gives the number of possible left subtrees.
   - ways(n-1-i) gives the number of possible right subtrees.
   - Multiply both because every possible left subtree can combine with every possible right subtree.

4. Add All Possibilities:
   - Add the product to sum for every possible root position.
   - Return sum after considering all possible roots.

Why Recursion?
- The number of BSTs for n nodes depends on the number of BSTs possible with smaller groups of nodes.
- This creates overlapping subproblems and a recursive pattern.

Key Idea:
- If the root has i nodes on the left, it has n-1-i nodes on the right.
- Total ways = ways(i) * ways(n-1-i).
- This follows the Catalan Number recurrence:
  C(n) = C(0)C(n-1) + C(1)C(n-2) + ... + C(n-1)C(0).

Time Complexity:
- O(3^n) — the recursive calls repeatedly solve the same subproblems.
- Each call also performs a loop over possible root positions.

Space Complexity:
- O(n) — maximum recursion stack depth.
*/

class Solution {

    int ways(int n){
        if(n == 0 || n == 1) return 1;

        int sum = 0;
        for(int i=0; i<n; i++){
            sum += ways(i) * ways(n-1-i);
        }

       return sum;
    }
    public int numTrees(int n) {
       return ways(n);
    }
}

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

class Solution {
    public int numTrees(int n) {
        if(n <= 1) return 1;

        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2;

        for(int i=3; i<=n; i++){
            for(int j=1; j<=i; j++){
                dp[i] += dp[j-1]*dp[i-j];
            }
        }

        return dp[n];
    }
}
