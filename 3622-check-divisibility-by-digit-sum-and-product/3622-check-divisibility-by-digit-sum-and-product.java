class Solution {
    public boolean checkDivisibility(int n) {
        String str=Integer.toString(n);
        int sum=0,mult=1;
       
        for(int i=0;i<str.length();i++)
        {
            sum=sum+(str.charAt(i)-'0');
            mult=mult*(str.charAt(i)-'0');
        }
         if(n%(sum+mult)==0)
        {
            return true;
        }    
        else
        {
            return false;
        }
    }
}