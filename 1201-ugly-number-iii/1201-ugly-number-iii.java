class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1;
        long h = 2000000000L;
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);        
        while (l < h) {
            long mid = l + (h - l) / 2;
            long co = (mid / a) + (mid / b) + (mid / c) - (mid / ab) - (mid / bc) - (mid / ac) + (mid / abc);            
            if (co < n) {
                l = mid + 1;
            }
            else {
                h = mid;
            }
        }        
        return (int)l;
    }    
    long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
    
    long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}