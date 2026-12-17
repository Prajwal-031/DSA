import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TreeBasicsTest {

    @Test
    void inorderTraversalReturnsValuesInSortedOrderForBst() {
        TreeBasics.TreeNode root = new TreeBasics.TreeNode(2);
        root.left = new TreeBasics.TreeNode(1);
        root.right = new TreeBasics.TreeNode(3);

        assertEquals(java.util.Arrays.asList(1, 2, 3), TreeBasics.inorderTraversal(root));
    }

    @Test
    void inorderTraversalReturnsEmptyListForNullRoot() {
        assertEquals(java.util.Collections.emptyList(), TreeBasics.inorderTraversal(null));
    }

    @Test
    void maxDepthReturnsZeroForEmptyTree() {
        assertEquals(0, TreeBasics.maxDepth(null));
    }

    @Test
    void maxDepthReturnsOneForSingleNode() {
        assertEquals(1, TreeBasics.maxDepth(new TreeBasics.TreeNode(5)));
    }

    @Test
    void maxDepthCountsLongestSkewedPath() {
        TreeBasics.TreeNode root = new TreeBasics.TreeNode(1);
        root.left = new TreeBasics.TreeNode(2);
        root.left.left = new TreeBasics.TreeNode(3);

        assertEquals(3, TreeBasics.maxDepth(root));
    }
}
