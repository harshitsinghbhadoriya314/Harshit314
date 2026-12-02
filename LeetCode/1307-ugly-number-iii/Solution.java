class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab, c);
        long s = 1;
        long l = 2000000000L;
        while(s < l){
             long mid = s + (l - s)/2;         
            long count = (mid/(long)a) + (mid/(long)b) + (mid/(long)c) - (mid/(long)ab) -(mid/(long)bc) -(mid/(long)ac) + (mid/(long)abc);
            
            if (count >= n){
                l = mid;
            }
            else {
                s = mid + 1;
            }
        }
        return (int) s;
        
    }
    long lcm(long a , long b){
        return (a * b)/gcd(a,b);
    }
    long gcd(long n, long m) {
        if (m == 0){
            return n;
        }
        return gcd(m , n % m);
    }
}