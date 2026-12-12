int sumIndicesWithKSetBits(int* nums, int numsSize, int k) {
    int t,sum=0,c;
    for(int i=0;i<numsSize;i++)
    {
        t=i;
        c=0;
        while(t!=0)
        {
            if(t%2==1)
               c++;
            t/=2;   
        }
        if(c==k)
        {
            sum+=nums[i];
        }
    }
    return sum;
}