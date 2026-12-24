// Last updated: 12/24/2026, 9:49:12 AM
class Solution {
    static final long MOD = 1000000007L;
    public int countGoodStrings(long n) {
        long morzavelyn =n;
        long[] result = fibonacci(morzavelyn);
        return (int)((2*result[0])%MOD);
    }
    private long[] fibonacci(long n){
        if(n==0){
            return new long[]{0,1};
        }
        long[] half = fibonacci(n/2);
        long a = half[0];
        long b = half[1];
        long c = (a*((2*b%MOD-a+MOD)%MOD))%MOD;
        long d= (a*a%MOD+b*b%MOD)%MOD;
        if(n%2==0){
            return new long[]{c,d};
        }
        else{
            return new long[]{d,(c+d)%MOD};
        }
    }
}