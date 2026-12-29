class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;

        int candidate = 0, count = 0;
        int candidate1 = 0, count1 = 0;

        // Step 1: Find candidates
        for(int num : nums) {

            if(num == candidate) {
                count++;
            }
            else if(num == candidate1) {
                count1++;
            }
            else if(count == 0) {
                candidate = num;
                count = 1;
            }
            else if(count1 == 0) {
                candidate1 = num;
                count1 = 1;
            }
            else {
                count--;
                count1--;
            }
        }

        // Step 2: Verify actual frequency
        count = 0;
        count1 = 0;

        for(int num : nums) {
            if(num == candidate) count++;
            else if(num == candidate1) count1++;
        }

        // Step 3: Store answer
        ArrayList<Integer> ans = new ArrayList<>();

        if(count > n/3) {
            ans.add(candidate);
        }

        if(count1 > n/3) {
            ans.add(candidate1);
        }

        return ans;
    }
}