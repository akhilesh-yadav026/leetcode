class Solution {
    public int majorityElement(int[] nums) {
         int count  = 1;
        int majorityElement = nums[0];
        int n = nums.length;

        for(int i = 0; i<n; i++){
           if(majorityElement == nums[i]){
                count++;
           }else{
            count--;
            if(count == 0){
                majorityElement = nums[i];
                count =1;
            }
           }
        }
        return majorityElement;
    }
}
