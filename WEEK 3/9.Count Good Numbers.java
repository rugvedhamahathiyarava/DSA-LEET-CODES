class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countGoodNumbers(long n) {
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;

        long evenWays = modPow(5L, evenCount, MOD);
        long oddWays = modPow(4L, oddCount, MOD);

        return (int) ((evenWays * oddWays) % MOD);
    }

    private long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;

        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }

        return result;
    }
}
