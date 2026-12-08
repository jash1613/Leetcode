class Solution {
    public int minimumAverageDifference(int[] nums) {
        int a=0;
        long t=0,l=0,b=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            t+=nums[i];
        }
        for(int i=0;i<nums.length;i++)
        {
             l+=nums[i];
             long l1=l/(i+1);
            long r1 = 0;

            if (i != nums.length - 1) {
                r1 = (t - l) / (nums.length - i - 1);
            }
            long d=Math.abs(l1-r1);
             if(d<b)
             {
                b=d;
                a=i;
             }
        }
        return a;
    }
}