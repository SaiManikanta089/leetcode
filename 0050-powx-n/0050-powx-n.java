class Demo
{
    static double power(double x,long n)
    {
        if(n==0)
           return 1; 
        double a= power(x,n/2);    
        if(n%2==0)
           return a*a;
        else 
           return x*a*a;
              
    }
}
class Solution {
    public double myPow(double x, int n) {
          long num=n;
         if(num<0)
         {
            num=-num;
            return 1/Demo.power(x,num);
         }
         return Demo.power(x,num);

        
    }
}