class Solution {
    public int smallestNumber(int n, int t) {
        while(true)
        {
            String str=String.valueOf(n);    //Integer.toString()
            int mult=1;
            for(int i=0;i<str.length();i++)
            {
                mult*=(str.charAt(i)-'0');
            }
            if(mult%t==0)
            {
                return n;
            }
            else
            {
                n++;
            }

        }
        
    }
}