class Solution {
    final int MOD = 1000000007;
    public long power (long base, long exponent) {
        if (exponent == 0) {
            return 1;
        }
        long half = power(base, exponent/2);
        long result = (half * half) % MOD;
        if (exponent % 2 != 0) {
            result = (result * base) % MOD;
        }
        return result;
    }
    public int countGoodNumbers(long n) {
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;
        long evenWays = power(5, evenCount);
        long oddWays = power(4, oddCount);
        return (int) ((evenWays * oddWays) % MOD);
    }
}