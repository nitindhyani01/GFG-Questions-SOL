/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/print-common-nodes-in-bst/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Structure of a Binary Search Tree node
class Node {
  public int data;
  public Node left;
  public Node right;

  public Node(int val) {
      data = val;
      left = right = null;
  }
};
*/

class Solution {
    public ArrayList<Integer> findCommon(Node r1, Node r2) {
        ArrayList<Integer> result = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        storeBSTNodes(r1, set);
        findCommonNodes(r2, set, result);
        Collections.sort(result);
        return result;
    }
    private void storeBSTNodes(Node root, HashSet<Integer> set) {
        if (root == null) return;
        set.add(root.data);
        storeBSTNodes(root.left, set);
        storeBSTNodes(root.right, set);
    }

    private void findCommonNodes(Node root, HashSet<Integer> set, ArrayList<Integer> result) {
        if (root == null) return;
        if (set.contains(root.data)) {
            result.add(root.data);
        }
        findCommonNodes(root.left, set, result);
        findCommonNodes(root.right, set, result);
    }
}
