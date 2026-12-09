class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)
        {
            return nums[0];
        }
        int[] rob=new int[n];
        rob[0]=nums[0];
        rob[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;i++)
        {
            rob[i]=Math.max(nums[i]+rob[i-2],rob[i-1]);
        }
        return rob[n-1];
    }
}