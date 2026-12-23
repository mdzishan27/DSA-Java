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


/*
Problem: 111. Minimum Depth of Binary Tree
Difficulty: Easy

Intuition:
- Minimum depth is the number of nodes along the shortest path from the root to the nearest leaf node.
- We use DFS (Recursion) to calculate the minimum depth of the left and right subtrees.
- A leaf node must have both left and right children as null.

Approach:
1. Base Case:
   - If root == null, return 0 because there is no node.

2. If the Left Child Is Null:
   - We cannot consider the left subtree because it does not exist.
   - We must follow the right subtree.
   - Return 1 + minDepth(root.right).

3. If the Right Child Is Null:
   - We must follow the left subtree.
   - Return 1 + minDepth(root.left).

4. If Both Children Exist:
   - Recursively calculate the minimum depth of both subtrees.
   - Take the smaller depth using Math.min().
   - Add 1 for the current root node.

Why DFS (Recursion)?
- Each recursive call calculates the minimum depth of a subtree.
- We combine the results of the left and right subtrees to find the minimum depth of the current tree.
- We handle null children separately to ensure that the path always reaches a leaf node.

Key Idea:
- If one child is null, follow the other child.
- If both children exist, choose the smaller subtree depth.
- Add 1 for the current node.

Time Complexity:
- O(N), where N is the total number of nodes.
- Each node is visited at most once.

Space Complexity:
- O(H), where H is the height of the tree.
- This space is used by the recursion call stack.
*/

class Solution {
    public int minDepth(TreeNode root) {
        if (root == null)
            return 0;

        if(root.left == null && root.right == null) return 1;

    
           int left = minDepth(root.left);
           int right = minDepth(root.right);
        

           if(root.left == null) return 1 + right;
           if(root.right == null) return 1 + left;

           return 1 + Math.min(left, right);
    }
}
