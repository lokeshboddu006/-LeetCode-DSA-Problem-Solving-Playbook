import java.math.BigInteger;

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), bc = lcm(b, c), ac = lcm(a, c), abc = lcm(ab, c);
        long l = 1, r = 2_000_000_000L;

        while (l < r) {
            long m = (l + r) >>> 1;
            if (m / a + m / b + m / c - m / ab - m / bc - m / ac + m / abc < n) l = m + 1;
            else r = m;
        }
        return (int) l;
    }

    long lcm(long x, long y) {
        return x / BigInteger.valueOf(x).gcd(BigInteger.valueOf(y)).longValue() * y;
    }
}
