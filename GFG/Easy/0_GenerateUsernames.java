/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/new-registration-system--150419/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<String> generateUsernames(String[] arr) {
        ArrayList<String> result = new ArrayList<>();
        HashSet<String> reserved = new HashSet<>();
        HashMap<String, Integer> countMap = new HashMap<>();

        for (String name : arr) {
            reserved.add(name);
        }

        for (String name : arr) {
            if (!result.contains(name) && !isAssigned(result, name)) {
                result.add(name);
            } else {
                int k = countMap.getOrDefault(name, 1);
                String newName = name + k;
                while (reserved.contains(newName) || result.contains(newName)) {
                    k++;
                    newName = name + k;
                }
                countMap.put(name, k + 1);
                result.add(newName);
            }
        }
        return result;
    }

    private boolean isAssigned(ArrayList<String> result, String name) {
        for (String assigned : result) {
            if (assigned.equals(name)) {
                return true;
            }
        }
        return false;
    }
}
