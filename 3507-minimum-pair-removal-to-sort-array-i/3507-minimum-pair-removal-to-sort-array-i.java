class Solution {
    public static boolean isNonDec(List<Integer> list){

        for(int i = 0;i<list.size()-1;i++){
            if(list.get(i)>list.get(i+1)){
                return false;
            }
        }
        return true;

    }
    public int minimumPairRemoval(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int op=0;
        int minIndex=-1;
        int i = 0;
        while(i<nums.length){
            list.add(nums[i++]);
        }
        
        while(!isNonDec(list)){
            int minsum=Integer.MAX_VALUE;
            int sum=0;
            minIndex=0;
            for(i = 0;i<list.size()-1;i++){
                sum=list.get(i)+list.get(i+1);
                if(minsum>sum){
                    minsum=sum;
                    minIndex=i;
                }
              
            }
            list.remove(minIndex);
            list.set(minIndex,minsum);
            op++;
        }
        return op;
        
    }
}