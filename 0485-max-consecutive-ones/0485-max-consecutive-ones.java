class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int max=0;
        int count=0;
        int j=0;
        while(j<nums.length){
            if(nums[j]==1){
                count++;
            }else{
                max=Math.max(max,count);
                count=0;
            }
            j++;
        }

      return max=Math.max(max,count);
    }
}