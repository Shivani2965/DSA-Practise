class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int sum = 0;

        // Calculate first window
        for(int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxS = sum;

        int l = 0;
        int r = k - 1;

        while(r < nums.length - 1) {

            sum = sum - nums[l];
            l++;

            r++;
            sum += nums[r];

            maxS = Math.max(maxS, sum);
        }

        return (double) maxS / k;
    }
}