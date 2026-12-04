class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreaterMap = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        
        // 1. Find next greater element for every element in nums2
        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums2[i]) {
                stack.pop();
            }
            
            int nextGreater = stack.isEmpty() ? -1 : stack.peek();
            nextGreaterMap.put(nums2[i], nextGreater);
            
            stack.push(nums2[i]);
        }
        
        // 2. Map results to nums1
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = nextGreaterMap.get(nums1[i]);
        }
        
        return ans;
    }
}