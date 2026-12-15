class Solution {
    public int digitFrequencyScore(int n) {
        String s=Integer.toString(n);    //String.valueOf(n)
        int[] nums=new int[100];
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            int num=s.charAt(i)-'0';
            sum+=num;
        }
        return sum;


        
    }
}