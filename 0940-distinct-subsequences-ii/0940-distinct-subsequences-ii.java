class Solution {
    public int distinctSubseqII(String s) {
        int MOD = 1_000_000_007;
        int n = s.length();

        long[] dp = new long[n+1];
        dp[0] = 1; 

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen,-1);
        for (int i = 1; i <= n; i++) {
            int charIdx = s.charAt(i - 1) - 'a';
            dp[i] = (dp[i - 1] * 2) % MOD;
            if (lastSeen[charIdx] != -1) {
                dp[i] = (dp[i] - dp[lastSeen[charIdx]] + MOD) % MOD;
            }
            lastSeen[charIdx] = i - 1;
        }
        return (int) (dp[n] - 1 + MOD) % MOD;
    }
}