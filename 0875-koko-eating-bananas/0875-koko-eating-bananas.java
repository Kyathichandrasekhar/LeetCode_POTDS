class Solution {
    public long ceilSum(int[] piles, int k) {
        long sum = 0;

        for (int i = 0; i < piles.length; i++) {
            sum += Math.ceil((double) piles[i] / k);
        }

        return sum;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;

        for (int i = 0; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        int low = 1;
        int high = max;
        int ans = max;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (ceilSum(piles, mid) <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
