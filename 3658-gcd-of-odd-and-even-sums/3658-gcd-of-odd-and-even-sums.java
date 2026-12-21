class Demo
{
    static int gcd(int a,int b)
    {
        if(b==0)
        {
            return a;
        }
        else
        {
            return gcd(b,a%b);
        }
    }
}
class Solution {
    public int gcdOfOddEvenSums(int n) {
        int oddSum=1,evenSum=2;
        int oddCount=0,evenCount=0;
        int a=1,b=2;
        while(oddCount<n-1)
        {
            a+=2;
            oddSum=oddSum+a;
            oddCount++;
        }
         while(evenCount<n-1)
        {
            b+=2;
            evenSum+=b;
            evenCount++;
        }
        return Demo.gcd(oddSum,evenSum);
    }
}