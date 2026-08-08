/**
 * SorrtingII
 */
public class SortingII {

    static void recBubbleSort(int[] arr, int n) {
        if (n == 1)
            return;
        boolean didswap = false;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
                didswap = true;

            }
        }

        // optimal solution is to stop if the arr is already sorting within O[n]
        if (!didswap)
            return;

        recBubbleSort(arr, n - 1);

    }

    static void recInsertionSort(int[] arr, int i, int n) {
        if( i==n)return;
        int j = i;

        while (j > 0 && arr[j - 1] > arr[j]) {
            int temp = arr[j];
            arr[j] = arr[j - 1];
            arr[j - 1] = temp;
            j--;
        }
        recInsertionSort(arr, i+1, n);
    }

    public static void main(String[] args) {
        int[] arr = { 13, 46, 24, 52, 20, 9 };
        int n = arr.length;

        System.out.println("Before Using Bubble Sort:");
        for (int i : arr)
            System.out.print(i + " ");
        System.out.println();

        //recBubbleSort(arr, n);
        recInsertionSort(arr, 1, n);

        System.out.println("After Using Bubble Sort:");
        for (int i : arr)
            System.out.print(i + " ");
    }
}