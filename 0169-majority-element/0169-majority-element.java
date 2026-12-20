class Solution {
    public int majorityElement(int[] nums) {
        int candi = 0;
        int count = 0;
        
        for(int num : nums){
            if(count == 0){
            candi = num;
            count = 1;
            }else if(candi == num){
                count += 1;
            }else{
                count -= 1;
            }
        }
         return candi;
    }
}