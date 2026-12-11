class Solution {
        public static int[] relativeSortArray(int[] arr1, int[] arr2) {

        int[] arr = new int[arr1.length];
        boolean[] visited = new boolean[arr1.length];
        int k = 0;

        // Step 1: Add elements according to arr2
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr1.length; j++) {

                if (arr1[j] == arr2[i]) {
                    arr[k] = arr1[j];
                    visited[j] = true;
                    k++;
                }
            }
        }

        // Step 2: Collect remaining elements
        int[] remaining = new int[arr1.length - k];
        int x = 0;

        for (int j = 0; j < arr1.length; j++) {
            if (!visited[j]) {
                remaining[x++] = arr1[j];
            }
        }

        // Step 3: Sort remaining elements
        Arrays.sort(remaining);

        // Step 4: Add remaining elements
        for (int i = 0; i < remaining.length; i++) {
            arr[k++] = remaining[i];
        }

        return arr;
    
    }
}