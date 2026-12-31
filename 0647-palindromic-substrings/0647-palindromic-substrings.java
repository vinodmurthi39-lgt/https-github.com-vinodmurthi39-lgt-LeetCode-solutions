class Solution {
    public int countSubstrings(String s) {
        
        int count=0;
        for(int i=0;i<s.length();i++){
            count +=ispalindrome(s,i,i);
            count +=ispalindrome(s,i,i+1);
            }
        
        return count;
    }

  private int ispalindrome(String s,int i,int j){
    int count=0;
   while(i>=0 && j<s.length() && s.charAt(i)==s.charAt(j) ){
    i--;
    j++;
    count++;
   }
   return count;
  } 
}