class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        ArrayList<Integer> list=new ArrayList<>();
        for(int x:asteroids) list.add(x);
        int i=0;
        while(i<list.size()-1){

         if(list.get(i)>0 && list.get(i+1)<0){
           if(list.get(i)>-list.get(i+1)){
            list.remove(i+1);
            if(i>0)i--;
           }
           else if(list.get(i)<-list.get(i+1)){
            list.remove(i);
            if(i>0)i--;
           }else{
            list.remove(i+1);
            list.remove(i);
            if(i>0)i--;
           }
         }
           else{
            i++;
           }
            
           }

        int[] ans=new int[list.size()];
        for(int j=0;j<list.size();j++){
            ans[j]=list.get(j);
        }
      return ans;
     }
 }