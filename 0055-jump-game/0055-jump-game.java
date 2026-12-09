class Solution {
    public boolean canJump(int[] nums) {
        int max_Idx = 0;
        for (int i = 0; i < nums.length; i++) {
            // agar hum at any pt max_idx chota hoga from current then hum move straigh up false return kardege
            if (max_Idx < i) {
                return false;
            }
            int curr = i + nums[i];
            max_Idx = Math.max(max_Idx, curr);
        }
        // agar ye condition (max_Idx < i ) satify nhi hu tab to sure hi hai ki hum true return karege
        return true;
    }
}