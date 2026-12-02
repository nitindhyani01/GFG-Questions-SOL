/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/pairs-violating-bst-property--212515/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int pairsViolatingBST(Node root) {
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, list);

        int[] arr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }

        int[] temp = new int[arr.length];
        return (int) mergeSortAndCount(arr, temp, 0, arr.length - 1);
    }

    private void inorder(Node root, ArrayList<Integer> list) {
        if (root == null) return;
        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right, list);
    }

    private long mergeSortAndCount(int[] arr, int[] temp, int left, int right) {
        long invCount = 0;
        if (left < right) {
            int mid = left + (right - left) / 2;

            invCount += mergeSortAndCount(arr, temp, left, mid);
            invCount += mergeSortAndCount(arr, temp, mid + 1, right);
            invCount += merge(arr, temp, left, mid, right);
        }
        return invCount;
    }

    private long merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left;    
        int j = mid + 1; 
        int k = left;    
        long invCount = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                invCount += (mid - i + 1);
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        for (i = left; i <= right; i++) {
            arr[i] = temp[i];
        }
        return invCount;
    }
}
