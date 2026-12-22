class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int gre[]=new int[nums.length];
        gre[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--)
        {
            gre[i]=Math.max(nums[i],gre[i+1]);
        }
        int max=0;
        for(int i=0;i<nums.length;i++)
        {
            int j=i+k;
            if(j<nums.length)
            {
                   int greatest=gre[j];
                   System.out.println(greatest);
                //System.out.println(greatest+nums[i]);
         
            max=Math.max(max,greatest+nums[i]);
            }
        }
        return max;
    }
}