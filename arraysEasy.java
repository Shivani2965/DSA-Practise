import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

class arraysEasy {

    public int removeDuplicatesBF(int[] nums) {
        int index = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.contains(num)) {
                set.add(num);
                nums[index] = num;
                index++;

            }
        }
        return index;
    }

    public int removeDuplicatesOPS(int[] nums){
        int i= 0;
        
        for(int j =1; j<nums.length;j++){
            if(nums[i]!= nums[j]){
                i++;
                nums[i]= nums[j];
            }
        }
        return i+1;
    }

    public void leftROtateArray(int[] nums){
        int temp= nums[0];
        for (int i =1; i<nums.length; i++){
            nums[i-1] = nums[i];
        }
        nums[nums.length -1] = temp;
    }

    public void moveZeroToEndBF(int[] nums){
        int i=0;
        for(int j=0; j<nums.length; j++){
            if(nums[j]!=0){
                i++;
                
            }
            else{
                nums[j]=nums[j+1];
                j++;
            }

            
        }
        // int d=nums.length-i;
        // for (int k=d; i<nums.length; i++){
        //     nums[k] =0;
        // }
    }

    public void moveZeroToEndOPS(int[] nums){}

    public int maxConsecOnes(int[] nums){
        int count=0; 
        int max=0;

        for(int i=0; i<nums.length; i++){
            if(nums[i]==1){
                count++;
                if(count>max){
                    max=count;
                }
            }
            else{
                count=0;
            }
        }


        return max;

    }

    public List<Integer> unionArraysBF(int[] a1, int[] a2){
        HashSet<Integer> set = new HashSet<>();
        int n1= a1.length;
        int n2 = a2.length;

        for (int i=0; i<n1; i++){
            set.add(a1[i]);
        }
        for(int i=0; i<n2; i++){
            set.add(a2[i]);
        }

        
        return new ArrayList<>(set);
    }
    public static void main(String args[]) {
        //int[] nums = { 1, 0, 2, 3, 0, 0, 4,5, 0,  6, 6, 6 };

        arraysEasy f = new arraysEasy();
        // int k = f.removeDuplicatesBF(nums);
        // int k = f.removeDuplicatesOPS(nums);

        // System.out.println("k is " + k);
        // for (int i = 0; i < k; i++) {
        //     System.out.print(nums[i] + " ");
        // }

        // System.out.println("Before left rotate by one");
        // for(int num: nums){
        //     System.out.print(num+" ");
        // }
        //         System.out.println("left rotate by one");
        // f.leftROtateArray(nums);
        // for(int num : nums){
        //     System.out.print(num+" ");
        // }

        

        // System.out.println("Before ");
        // for(int num: nums){
        //     System.out.print(num+" ");
        // }
        //         System.out.println("After");
        // f.moveZeroToEndBF(nums);
        // for(int num : nums){
        //     System.out.print(num+" ");
        // }


        // int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // int[] arr2 = {2, 3, 4, 4, 5, 11, 12};

        
        // List<Integer> result = f.unionArraysBF(arr1, arr2);

        // System.out.print("Union of arr1 and arr2 is: ");
        // for (int val : result) {
        //     System.out.print(val + " ");
        // }


        int[] nums = {1, 1, 0, 0, 1, 1, 1, 0, 0, 1, 1};
        int k= f.maxConsecOnes(nums);
        System.out.print(k);
    }
}