package p872_leaf_similar_trees;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.LinkedList;
import java.util.Queue;

import org.junit.jupiter.api.Test;

import common.TreeNode;

class SolutionTest {

    private TreeNode arrayToBinTree(Integer[] array) {
        if (array == null || array.length == 0 || array[0] == null) {
            return null;
        }

        TreeNode root = new TreeNode(array[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (i < array.length) {
            TreeNode current = queue.poll();

            // Left child
            if (i < array.length && array[i] != null) {
                current.left = new TreeNode(array[i]);
                queue.offer(current.left);
            }
            i++;

            // Right child
            if (i < array.length && array[i] != null) {
                current.right = new TreeNode(array[i]);
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    private final Solution s = new Solution();

    @Test
    void shouldReturnTrueForIdenticalTrees() {
        Integer[] array1 = { 1, 2, 3, 4, 5 };
        Integer[] array2 = { 1, 2, 3, 4, 5 };

        assertTrue(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnTrueForSingleNodeTrees() {
        Integer[] array1 = { 7 };
        Integer[] array2 = { 7 };

        assertTrue(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnFalseForDifferentSingleNodeTrees() {
        Integer[] array1 = { 1 };
        Integer[] array2 = { 2 };

        assertFalse(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnTrueWhenTreesHaveDifferentStructures() {
        Integer[] array1 = { 1, 2, 3, 4, null, null, 5 };
        Integer[] array2 = { 1, 2, 3, null, 4, 5 };

        assertTrue(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnFalseWhenLeafSequencesHaveDifferentLengths() {
        Integer[] array1 = { 1, 2, 3 };
        Integer[] array2 = { 1, 2, 3, 4, 5 };

        assertFalse(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnFalseWhenOnlyLastLeafDiffers() {
        Integer[] array1 = { 1, 2, 3, 4, 5 };
        Integer[] array2 = { 1, 2, 3, 4, 6 };

        assertFalse(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldHandleDuplicateLeafValues() {
        Integer[] array1 = { 1, 2, 3, 4, 4 };
        Integer[] array2 = { 1, 2, 3, 4, 4 };

        assertTrue(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnFalseWhenDuplicateLeafCountsDiffer() {
        Integer[] array1 = { 1, 2, 3, 4, 4 };
        Integer[] array2 = { 1, 2, 3, 4, 5 };

        assertFalse(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldHandleLeftSkewedAndRightSkewedTrees() {
        Integer[] array1 = { 1, 2, null, 3, null, 4 };
        Integer[] array2 = { 1, null, 2, null, 3, null, 4 };

        assertTrue(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

    @Test
    void shouldReturnFalseWhenFirstLeafDiffers() {
        Integer[] array1 = { 1, 2, 3, 4, 5 };
        Integer[] array2 = { 1, 2, 3, 6, 5 };

        assertFalse(s.leafSimilar(arrayToBinTree(array1), arrayToBinTree(array2)));
    }

}
