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

    public int removeDuplicatesOPS(int[] nums) {
        int i = 0;

        for (int j = 1; j < nums.length; j++) {
            if (nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }

    public void leftROtateArray(int[] nums) {
        int temp = nums[0];
        for (int i = 1; i < nums.length; i++) {
            nums[i - 1] = nums[i];
        }
        nums[nums.length - 1] = temp;
    }

    public int[] moveZeroToEndBF(int[] nums) {
        int index = 0;
        int[] temp = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                temp[index] = nums[i];
                index++;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = temp[i];
        }
        return nums;
    }

    public void moveZeroToEndOPS(int[] nums) {
        int j = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                j = i;
                break;
            }
        }

        if (j == -1)
            return;

        for (int i = j + 1; i < nums.length; i++) {
            if (nums[i] != 0) {
                // swap
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }

    public int maxConsecOnes(int[] nums) {
        int count = 0;
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }

        return max;

    }

    public List<Integer> unionArraysBF(int[] a1, int[] a2) {
        HashSet<Integer> set = new HashSet<>();
        int n1 = a1.length;
        int n2 = a2.length;

        for (int i = 0; i < n1; i++) {
            set.add(a1[i]);
        }
        for (int i = 0; i < n2; i++) {
            set.add(a2[i]);
        }

        return new ArrayList<>(set);
    }

    public int getSingleElemBF(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (num == nums[j]) {
                    count++;
                }
            }

            if (count == 1)
                return num;

        }

        return -1;
    }

    // using hash map to save the number of occurence
    public int getSingleElemBTS(int[] nums) {

        int n = nums.length;

        int maxi = nums[0];
        for (int i = 0; i < n; i++) {
            maxi = Math.max(maxi, nums[i]);
        }

        int[] hash = new int[maxi + 1];

        for (int i = 0; i < n; i++) {
            hash[nums[i]]++;
        }

        for (int i = 0; i < n; i++) {
            if (hash[nums[i]] == 1)
                return nums[i];
        }
        return -1;
    }

    public int getSingleElemOPS(int[] nums) {
        int xor = 0;
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ nums[i];
        }

        return xor;
    }

    public int findMissingBF(int[] arr) {
        int n = arr.length + 1;

        for (int i = 1; i <= n; i++) {
            boolean found = false;
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            // If the current number is not present
            if (!found)
                return i;
        }
        return -1;
    }

    public int findMissingOPS1(int[] arr) {
        int n = arr.length + 1;
        int xor1 = 0, xor2 = 0;
        for (int i = 0; i < n - 1; i++) {
            xor2 ^= arr[i];
        }
        for (int i = 1; i <= n; i++) {
            xor1 ^= i;
        }

        return xor1 ^ xor2;
    }

    public int findMissingOPS2(int[] arr) {
        int n = arr.length + 1;
        int s2 = 0;
        int sum = (n * (n + 1)) / 2;
        for (int i = 0; i < n - 1; i++) {
            s2 += arr[i];
        }

        return sum - s2;
    }

    public int longestSubArraySum(int[] nums, int k) {
        int n = nums.length;
        int maxLength = 0;

        // starting index
        for (int startIndex = 0; startIndex < n; startIndex++) {
            // ending index
            for (int endIndex = startIndex; endIndex < n; endIndex++) {

                /* add all the elements of
                   subarray = nums[startIndex...endIndex] */
                int currentSum = 0;
                for (int i = startIndex; i <= endIndex; i++) {
                    currentSum += nums[i];
                }

                if (currentSum == k) {
                    maxLength = Math.max(maxLength, endIndex - startIndex + 1);
                }
            }
        }
        return maxLength;
       
    }


    public void twoSum(int[] arr){
        
    } 

    public static void main(String args[]) {
        // int[] nums = { 1, 0, 2, 3, 0, 0, 4, 5, 0, 6, 6, 6 };

        arraysEasy f = new arraysEasy();
        // int k = f.removeDuplicatesBF(nums);
        // int k = f.removeDuplicatesOPS(nums);

        // System.out.println("k is " + k);
        // for (int i = 0; i < k; i++) {
        // System.out.print(nums[i] + " ");
        // }

        // System.out.println("Before left rotate by one");
        // for(int num: nums){
        // System.out.print(num+" ");
        // }
        // System.out.println("left rotate by one");
        // f.leftROtateArray(nums);
        // for(int num : nums){
        // System.out.print(num+" ");
        // }

        // System.out.println("Before ");
        // for (int num : nums) {
        // System.out.print(num + " ");
        // }
        // System.out.println("After");
        // // f.moveZeroToEndBF(nums);
        // f.moveZeroToEndOPS(nums);
        // for (int num : nums) {
        // System.out.print(num + " ");
        // }

        // int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // int[] arr2 = {2, 3, 4, 4, 5, 11, 12};

        // List<Integer> result = f.unionArraysBF(arr1, arr2);

        // System.out.print("Union of arr1 and arr2 is: ");
        // for (int val : result) {
        // System.out.print(val + " ");
        // }

        // int[] nums = {1, 1, 0, 0, 1, 1, 1, 0, 0, 1, 1};
        // int k= f.maxConsecOnes(nums);
        // System.out.print(k);

        // int[] arr = { 4, 1, 5, 2 };
        // int ans1 = f.getSingleElemBF(arr);
        // int ans2 = f.getSingleElemBTS(arr);
        // int ans3= f.getSingleElemOPS(arr);
        // System.out.println(ans1);
        // System.out.println(ans2);
        // System.out.println(ans3);

        // int ans = f.findMissingOPS(arr);
        // System.out.println(ans);



        int[] arr = {-1, 1, 1 };
        int k = 1;
        int len = f.longestSubArraySum(arr, k);
        System.out.println(len);

    }
}