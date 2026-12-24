class Solution {
    public int minimumBuckets(String s) {
        int food = 0;
        
        int n = s.length();
       for(int i = 0;i<n;i++){
        if(s.charAt(i)=='H'){
            if(i+1<n && s.charAt(i+1)=='.'){
                food++;
                i=i+2;
            }else if(i-1>=0 && s.charAt(i-1)=='.'){
                food++;
            }
            else {
                return -1;
            }
            
        }
       }
         
       
        
        return food;
    }
}