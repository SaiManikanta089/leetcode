class Solution {
    public int findKthLargest(int[] nums, int k) {

        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            ar.add(nums[i]);
        }
        Collections.sort(ar);
        return ar.get(nums.length-k);
    }
}