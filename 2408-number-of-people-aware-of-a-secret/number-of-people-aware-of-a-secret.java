class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        int MOD = 1_000_000_007;

        long[] dp = new long[n + 1];
        dp[1] = 1;

        long sharing = 0;

        for (int day = 2; day <= n; day++) {

            // People who start sharing today
            if (day - delay >= 1) {
                sharing = (sharing + dp[day - delay]) % MOD;
            }

            // People who forget today
            if (day - forget >= 1) {
                sharing = (sharing - dp[day - forget] + MOD) % MOD;
            }

            dp[day] = sharing;
        }

        long ans = 0;

        // Count people who still remember on day n
        for (int day = n - forget + 1; day <= n; day++) {
            if (day >= 1) {
                ans = (ans + dp[day]) % MOD;
            }
        }

        return (int) ans;
    }
}