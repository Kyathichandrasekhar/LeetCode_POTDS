class Solution {

    public int longestArithmetic(int[] nums) {

        int[] xy = nums;
        int n = xy.length;

        if (n <= 2)
            return n;

        int[] L = new int[n];
        int[] R = new int[n];

        Arrays.fill(L, 1);
        Arrays.fill(R, 1);

        for (int i = 1; i < n; i++) {
            if (i == 1 || xy[i] - xy[i - 1] == xy[i - 1] - xy[i - 2])
                L[i] = L[i - 1] + 1;
            else
                L[i] = 2;
        }

        for (int i = n - 2; i >= 0; i--) {
            if (i == n - 2 || xy[i + 1] - xy[i] == xy[i + 2] - xy[i + 1])
                R[i] = R[i + 1] + 1;
            else
                R[i] = 2;
        }

        int ans = 2;

        for (int i = 0; i < n; i++)
            ans = Math.max(ans, L[i]);

        for (int i = 1; i < n - 1; i++) {

            int sum = xy[i - 1] + xy[i + 1];

            if ((sum & 1) == 0) {

                int d = (xy[i + 1] - xy[i - 1]) / 2;

                int left = 1, right = 1;

                if (i >= 2 && xy[i - 1] - xy[i - 2] == d)
                    left = L[i - 1];

                if (i + 2 < n && xy[i + 2] - xy[i + 1] == d)
                    right = R[i + 1];

                ans = Math.max(ans, left + right + 1);
            }

            ans = Math.max(ans, L[i - 1] + 1);
            ans = Math.max(ans, R[i + 1] + 1);
        }

        ans = Math.max(ans, R[1] + 1);
        ans = Math.max(ans, L[n - 2] + 1);

        return ans;
    }
}