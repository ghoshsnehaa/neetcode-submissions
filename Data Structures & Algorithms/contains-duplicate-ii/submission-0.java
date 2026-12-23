

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> lastSeen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            if (lastSeen.containsKey(val) && i - lastSeen.get(val) <= k) {
                return true;
            }
            lastSeen.put(val, i);
        }

        return false;
    }
}
