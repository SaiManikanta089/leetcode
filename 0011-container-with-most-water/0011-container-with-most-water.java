class Solution {
    public int maxArea(int[] height) {
        int maxArea=0;
        int area=height[0];
            int left=0;
            int right=height.length-1;
            while(left<right)
            {
                area=(right-left)*Math.min(height[right],height[left]);
                if(area>maxArea)
                {
                    maxArea=area;
                }
                if(height[left]<height[right])
                {
                    left++;
                }
                else
                {
                    right--;
                }
            }
        return maxArea;
    }
}