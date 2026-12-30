class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<arr.length;i++){
            set.add(arr[i]);
        }
       
        List<Integer> list = new ArrayList<>();
        int n = arr.length+k;
        for(int i = 1;i<=n;i++){
            if(set.contains(i)){
                continue;
            }
            else {
                list.add(i);
            }
        }
        int ans = 0;
        for(int i = 0;i<list.size();i++){
            if(k==i+1){
                return list.get(i);
            }
        }
        return -1;
    }
}