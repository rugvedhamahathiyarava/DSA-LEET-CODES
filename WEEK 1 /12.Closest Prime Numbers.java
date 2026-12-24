class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] isPrime = new boolean[right + 1];
        java.util.Arrays.fill(isPrime, true);
        if (right >= 0) {
            isPrime[0] = false;
        }
        if (right >= 1) {
            isPrime[1] = false;
        }

        for (int i = 2; (long) i * i <= right; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= right; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int prev = -1;
        int minDiff = Integer.MAX_VALUE;
        int[] ans = new int[] { -1, -1 };

        for (int num = left; num <= right; num++) {
            if (isPrime[num]) {
                if (prev != -1) {
                    int diff = num - prev;
                    if (diff < minDiff) {
                        minDiff = diff;
                        ans[0] = prev;
                        ans[1] = num;
                        if (minDiff <= 2) {
                            return ans;
                        }
                    }
                }
                prev = num;
            }
        }

        return ans;
    }
}
