class Solution {
    long gcd( long a, long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    long lcm(long a,long b){
        return (a/gcd(a,b)*b);
    }
    long count(long x,int a, int b, int c){
        long total=x/a+x/b+x/c;
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ac=lcm(a,c);
        long abc=lcm(a,bc);
        total-=x/ab;
        total-=x/bc;
        total-=x/ac;
        total+=x/abc;
        return total;

    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low=1,high=2_000_000_000L;
        while(low<high){
            long mid=low+(high-low)/2;
            if(count(mid,a,b,c)>=n){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return (int) low;
        }

}