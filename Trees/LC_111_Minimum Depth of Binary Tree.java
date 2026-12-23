/*
Problem: 111. Minimum Depth of Binary Tree
Difficulty: Easy

Intuition:
- Minimum depth is the number of nodes along the shortest path from the root to the nearest leaf node.
- We use Breadth-First Search (BFS) because it visits the tree level by level.
- The first leaf node encountered during BFS will always have the minimum depth.

Approach:
1. If the root is null, return 0 because the tree is empty.

2. Initialize a Queue:
   - Add the root node to the queue.
   - Initialize depth = 1 because the root itself is the first level.

3. Perform BFS:
   - While the queue is not empty:
     a. Store the current queue size in a variable.
     b. Process exactly that many nodes to complete the current level.

4. For Each Node:
   - Remove the front node from the queue.
   - Check whether both its left and right children are null.
   - If both are null, it is a leaf node. Return the current depth.
   - Otherwise, add its non-null left and right children to the queue.

5. After Processing a Complete Level:
   - Increment depth by 1.
   - Continue BFS until the nearest leaf node is found.

Why BFS?
- BFS explores all nodes at the current depth before moving to the next level.
- Therefore, the first leaf node found is guaranteed to have the shortest root-to-leaf path.
- It avoids unnecessarily traversing deeper levels after finding the nearest leaf.

Key Idea:
- Process the tree level by level.
- Increase depth only after completing an entire level.
- Return immediately when the first leaf node is found.

Time Complexity:
- O(N), where N is the total number of nodes.
- Each node is visited at most once.

Space Complexity:
- O(N) for the queue in the worst case.
*/

class Solution {
    public int minDepth(TreeNode root) {
        if (root == null)
            return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int depth = 1;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                TreeNode front = q.remove();
                if (front.left == null && front.right == null)
                    return depth;

                if (front.left != null)
                    q.add(front.left);

                if (front.right != null)
                    q.add(front.right);
            }

            depth++;
        }
        return -1;
    }
}
