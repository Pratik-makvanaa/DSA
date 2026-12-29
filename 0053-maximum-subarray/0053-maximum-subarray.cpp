class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int n = nums.size();
        int curr_sum = 0;
        int max_sum = INT_MIN;
        if(n == 1) {
            return nums[0];
        }
        for(int i = 0;i<n;i++) {
            if(curr_sum < 0) {
                curr_sum = 0;
            }
            curr_sum = curr_sum + nums[i];
            max_sum = max(max_sum , curr_sum);
        }
        return max_sum;
    }
};