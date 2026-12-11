class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        // dp[0]: matched characters without replacement
        // dp[1]: matched characters with at most one replacement
        int[] dp = new int[2];

        for (int i = 0; i < m; i++) {
            char c = t.charAt(i);

            // Update replacement state first
            if (dp[1] < n && c == s.charAt(dp[1])) {
                dp[1]++;
            }

            // Use replacement at the current position
            if (dp[0] < n) {
                dp[1] = Math.max(dp[1], dp[0] + 1);
            }

            // Match without replacement
            if (dp[0] < n && c == s.charAt(dp[0])) {
                dp[0]++;
            }

            if (dp[1] == n) {
                return true;
            }
        }

        return dp[1] == n;
    }
}