class Demo
{
    static int fibonocci(int n)
    {
        if(n==0)
           return 0;
        else if(n==1)
           return 1;
        else
           return fibonocci(n-1)+fibonocci(n-2);      
        
    }
}
class Solution {
    public int fib(int n) {
        return Demo.fibonocci(n);
    }
}