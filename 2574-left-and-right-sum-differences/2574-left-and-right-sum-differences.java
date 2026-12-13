class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] leftSum=new int[nums.length];
        int[] rightSum=new int[nums.length];
        int[] arr=new int[nums.length];
        int left=0,right=0;
        leftSum[0]=0;
        for(int i=0;i<nums.length;i++)
        {
             if(i==0)
             {
                leftSum[i]=0;
             }
             else
             {
                leftSum[i]=leftSum[i-1]+nums[i-1];
             }
        }
        for(int i=nums.length-1;i>=0;i--)
        {
            if(i==nums.length-1)
            {
                rightSum[i]=0;
            }
            else
            {
                rightSum[i]=rightSum[i+1]+nums[i+1];
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            arr[i]=leftSum[i]-rightSum[i];
            if(arr[i]<0)
            {
                arr[i]=-arr[i];
            }
        }
        return arr;
    }
}