int findMaxConsecutiveOnes(int* nums, int numsSize) {
    int count1=0;
    int count2=0;
    for(int i=0;i<numsSize;i++)
    {
        if(nums[i]==1)
            count1++;
        else 
            count1=0;
        if(count1>count2)
            count2=count1;        
    }
    return count2;
}