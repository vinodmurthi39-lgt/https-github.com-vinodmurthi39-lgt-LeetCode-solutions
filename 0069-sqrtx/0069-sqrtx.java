class Solution {
    public int mySqrt(int x) {
        long left=1;
        long right=x/2;
        if(x==0){
            return 0;
        }
        if(x==1){
            return 1;
        }
        while(left<=right){
            long mid=left+(right-left)/2;
            long squre=mid*mid;
            if(squre==x){
                return (int)mid;
            }
            else if(squre>x){
                right=mid-1;
            }
            else{
                left=mid+1;
            }

            
        }
        
     return (int)right;   
    }
}