# Tree - Complete Guide for Interviews

## What is Tree?

**Tree** is a core topic in data structures and algorithms. In interviews you are expected to know its definition, typical operations, time and space costs, and common patterns that show up in coding problems.

### Key characteristics

- **Purpose** — Hierarchical data structure for efficient search, insertion, deletion; models relationships like file systems or hierarchies.
- **Trade-offs** — Balanced trees (e.g., BST) offer O(log n) operations vs. unbalanced O(n); recursion common but can cause stack overflow.
- **Patterns** — DFS (pre/in/post-order), BFS, recursion, divide-and-conquer.

---

## Core concepts

### 1. Basic operations

- insert (add node)
- delete (remove node)
- search (find node by value)
- traverse (inorder, preorder, postorder, level-order)
- height/depth (max depth, node depth)

### 2. Time complexities (fill in for your topic)

| Operation | Time (typical) | Time (worst) | Space (auxiliary) |
|-----------|----------------|--------------|-------------------|
| Insert (BST) | O(log n) | O(n) | O(1) |
| Delete (BST) | O(log n) | O(n) | O(1) |
| Search (BST) | O(log n) | O(n) | O(1) |
| Traverse | O(n) | O(n) | O(h) recursion |
| Max Depth | O(n) | O(n) | O(h) recursion |

### 3. Common patterns

1. **Recognition** — "tree", "binary tree", "root", "left/right child", hierarchical data.
2. **Implementation** — Recursive for DFS, iterative with stack/queue; handle null nodes.
3. **Optimization** — Use BFS for level-order, DFS for path problems; memoization for repeated subproblems.

---

## Interview problems (easy to hard)

### Easy

1. [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) — recursive DFS, O(n) time
2. [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) — recursive DFS, O(n) time

### Medium

1. [94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) — DFS with recursion or an explicit stack
2. [101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) — compare mirrored subtrees

### Hard

1. [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) — postorder DFS with a global best
2. [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) — recursive subtree search

---

## Learning path

1. Write the core API or algorithm from memory on paper.
2. Code it in Python and Java without looking at notes.
3. Solve two easy problems, then one medium, then revisit failures.
4. Drill one hard problem slowly; focus on proof of correctness.

See [python/01_basics.py](python/01_basics.py) and [java/TreeBasics.java](java/TreeBasics.java) for implementations.
Run Python tests with `pytest python/test_tree_basics.py`. Java tests use JUnit 5 and are in [java/test/TreeBasicsTest.java](java/test/TreeBasicsTest.java). Run them from this topic directory with `mvn test`.
