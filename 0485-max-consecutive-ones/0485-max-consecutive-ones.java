class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0;
        int len=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                max=Math.max(len,max);
                len=0;
            }
            else
            len++;
        }
        max=Math.max(len,max);

        return max;
    }
}