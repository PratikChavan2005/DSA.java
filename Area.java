class Area{
	
	public static void main(String[] args){
		
		int[] arr={2,1,5,6,2,3};
		int max=0;
		int area=0;
		
		for(int i=0;i<arr.length;i++){
			int minHeight=arr[i];
			for(int j=i;j<arr.length;j++){
			
				if(minHeight>arr[j]){
					minHeight=arr[j];
				}
				int width=j-i+1;
				area=minHeight*width;
				max=Math.max(max,area);
			}
		
		}
		System.out.println(max);
	}	
}