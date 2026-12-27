class Solution {
    public long ceilSum(int nums[], int divisor) {
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += (int) Math.ceil((double) nums[i] / divisor);
        }

        return sum;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }

        int l = 1;
        int r = max;
        int ans = max;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (ceilSum(nums, mid) <= threshold) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }
}
