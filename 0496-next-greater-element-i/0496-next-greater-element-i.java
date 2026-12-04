class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums2.length;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(-1);
        }
        Stack<Integer> stack=new Stack<>();
        
        for(int i=n-1;i>=0;i--){

            while(!stack.isEmpty() && stack.peek()<nums2[i]){
                stack.pop();
            }
            if(!stack.isEmpty()){
                list.set(i,stack.peek());
            }
            stack.push(nums2[i]);
        }
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<=nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    ans[i]=list.get(j);
                    break;
                }
            }
            
        }
        return ans;
    }
}