class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        int p = 0;
        int ne = 1;

        for(int num : nums){
            if(num > 0){
                temp[p] = num;
                p += 2;
            }else {
                temp[ne] = num;
                ne += 2;
            }
        }
        return temp;
        
    }
}