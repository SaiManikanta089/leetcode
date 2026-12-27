class Demo
{
    static String rev(String S)
    {
        if(S==null ||S.length()==1)
            return S;
        else
            return rev(S.substring(1))+S.charAt(0); 
    }
}
class Solution {
    public int firstMatchingIndex(String s) {
      String rev=Demo.rev(s);
      for(int i=0;i<s.length();i++)
      {
        if(s.charAt(i)==rev.charAt(i))
             return i;
      }
      return -1;
    }
}