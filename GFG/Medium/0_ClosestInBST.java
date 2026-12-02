/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-the-closest-element-in-bst/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public static int minDiff(Node root, int k) {
        int minDiff = Integer.MAX_VALUE;

        while (root != null) {
            minDiff = Math.min(minDiff, Math.abs(root.data - k));

            if (root.data == k) {
                return 0;
            } else if (k < root.data) {
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return minDiff;
    }
}
