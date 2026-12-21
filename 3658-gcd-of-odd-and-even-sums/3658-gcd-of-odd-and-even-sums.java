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
        int oddSum=0,evenSum=0;
        int oddCount=0,evenCount=0;
        int odd=1,even=2;
        for(int i=1;i<=n*2;i++)
        {
            if(i%2==0)
            {
                evenSum+=i;
            }
            else
            {
                oddSum+=i;
            }
        }
        return Demo.gcd(oddSum,evenSum);
    }
}