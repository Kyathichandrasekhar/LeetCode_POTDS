class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count = 0;

        for(int l = 0; l < nums.length; l++) {
            int r = l + 1;

            while(r < nums.length) {
                if(nums[l] == nums[r]) {
                    count++;
                }
                r++;
            }
        }

        return count;
    }
}