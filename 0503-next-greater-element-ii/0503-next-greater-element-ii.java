class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] ans=new int[nums.length];
        for(int i=2*(nums.length)-1;i>=0;i--){
             while(!stack.isEmpty() && stack.peek()<=nums[i%nums.length]){
                stack.pop();
             }
            if(i<nums.length){
                if(!stack.isEmpty()){
                  ans[i]=stack.peek();
                }else{
                    ans[i]=-1;
                }
                
            }
            stack.push(nums[i%nums.length]);
        }
        return ans;
    }
}