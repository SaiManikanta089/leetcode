class Demo
{
    static int grammar(int n,int k)
    {
        if(k==1)
           return 0;
        else if(k<=(1<<(n-2)))
            return grammar(n-1,k);   
        else
            return 1-grammar(n-1,k-(1<<(n-2)));   
    }
}
class Solution {
    public int kthGrammar(int n, int k) {
        return Demo.grammar(n,k);
    }
}