class Solution {
    public void bubblesort(int[] arr){
        int n=arr.length;
        for(int i =0; i<n-1;i++){
            for(int j=0; j<n-1;j++){
                if(arr[j] > arr[j+1]){
                    int temp= arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        
    }
    public int heightChecker(int[] heights) {
        int[] sortedHeights = heights.clone();
        bubblesort(sortedHeights);

        int c=0;
        for(int i=0;i<sortedHeights.length;i++){
            if(sortedHeights[i]!=heights[i]){
                c++;
            }
        }
        return c;
        
    }
}