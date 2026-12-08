class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long rightsum = 0;
        for(int num : nums){
            rightsum += num;
        }

        long leftsum = 0;
        long min_diff = Long.MAX_VALUE;
        int best_index = 0;

        for(int i = 0; i < n; i++){
            leftsum += nums[i];
            rightsum -= nums[i];

            long leftAvg = leftsum / (i+1);
            long rightAvg = (i == n-1)? 0 : rightsum / (n - 1 -i);
            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < min_diff){
                min_diff = diff;
                best_index = i;
            }
        }
        return best_index;
    }
}
