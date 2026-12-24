class Solution {
    public int minElement(int[] nums) {
        int arr[]=new int[nums.length];
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            int temp=nums[i];
            int sum=0;
            while(temp>0)
            {
                int digit=temp%10;
                sum+=digit;
                temp/=10;
            }
            arr[i]=sum;
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        return min;
        
    }
}