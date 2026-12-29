class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int maxc = 0;
        int l = 0;
        int c = 0;
        int prefix = 0;

        for (int r = 0; r < nums.length; r++) {

            if (nums[r] % 2 != 0) {
                c++;
                prefix = 0;
            }

            while (c == k) {
                prefix++;

                if (nums[l] % 2 != 0) {
                    c--;
                }

                l++;
            }

            maxc += prefix;
        }

        return maxc;
    }
}