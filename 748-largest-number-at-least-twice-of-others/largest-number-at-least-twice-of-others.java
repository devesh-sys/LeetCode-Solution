class Solution {
    public int dominantIndex(int[] nums) {
       int large=Integer.MIN_VALUE;
       int index=-1;
       for(int i=0;i<nums.length;i++){
        if(nums[i]>large){
            large=nums[i];
            index=i;
        }
       }
       for(int i=0;i<nums.length;i++){
        if(i==index){
            continue;
        }else if(nums[i]+nums[i]>large){
            return -1;
        }
       }
        return index;
    }
}