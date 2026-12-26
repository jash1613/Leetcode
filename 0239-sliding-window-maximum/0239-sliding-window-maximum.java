class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] r = new int[n - k + 1];
        ArrayList<Integer> a1=new ArrayList<>();
        for(int i=0;i<k;i++)
        {
             while (!a1.isEmpty() && nums[a1.get(a1.size() - 1)] < nums[i]) 
              {
                   a1.remove(a1.size() - 1);
              }
            a1.add(i);

        }
        r[0]=nums[a1.get(0)];
        int j=1;
        for(int i=k;i<n;i++)
        {
             if(!a1.isEmpty() && a1.get(0)<=i-k)
             {
              a1.remove(0);
             }
              while (!a1.isEmpty() && nums[a1.get(a1.size() - 1)] < nums[i]) 
              {
                   a1.remove(a1.size() - 1);
              }
              a1.add(i);
              r[j++]=nums[a1.get(0)];
        }
        return r;
    }
}