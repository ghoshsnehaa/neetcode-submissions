class Solution {
    public int majorityElement(int[] nums) {
        int cnt = 0;
        int ele = 0; // Must initialize in Java

        // Step 1: Find candidate using Boyer-Moore Voting Algorithm
        for (int i = 0; i < nums.length; i++) {
            if (cnt == 0) {
                ele = nums[i];
                cnt = 1;
            } else if (nums[i] == ele) {
                cnt++;
            } else {
                cnt--;
            }
        }

        // Step 2: Verify if candidate actually appears > n/2 times
        int cnt1 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == ele) {
                cnt1++;
            }
        }

        // Check outside the loop!
        if (cnt1 > nums.length / 2) {
            return ele;
        }
        return -1;
    }
}
