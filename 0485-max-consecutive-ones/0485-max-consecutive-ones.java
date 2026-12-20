class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
    
        int maxx = 0;
        int curr = 0;

        for(int i=0;i<nums.length;i++){
            if(nums[i] == 1){
                curr += 1;
            }else{
                curr = 0;
            }
            maxx = Math.max(maxx,curr);
        }
        return maxx;
    }
}