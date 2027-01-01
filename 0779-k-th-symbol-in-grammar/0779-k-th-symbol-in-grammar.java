class Demo
{
    static int grammar(int n,int k)
    {
        if(k==1)
           return 0;
        else if(k<=Math.pow(2,n-1)/2)
            return grammar(n-1,k);   
        else
            return 1-grammar(n-1,k-(int)(Math.pow(2,n-1)/2));   
    }
}
class Solution {
    public int kthGrammar(int n, int k) {
        return Demo.grammar(n,k);
    }
}