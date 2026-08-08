class arrayMed {

    public void sortZeroOneTwo(int[] nums) {
        // Initialize count variables for 0s, 1s, and 2s
        int count0 = 0, count1 = 0, count2 = 0;

        // Count the frequency of 0s, 1s, and 2s
        for (int num : nums) {
            if (num == 0)
                count0++;
            else if (num == 1)
                count1++;
            else
                count2++;
        }

        // Overwrite the array with sorted values
        int index = 0;

        // Fill with 0s
        while (count0-- > 0) {
            nums[index++] = 0;
        }

        // Fill with 1s
        while (count1-- > 0) {
            nums[index++] = 1;
        }

        // Fill with 2s
        while (count2-- > 0) {
            nums[index++] = 2;
        }
    }

    public int majorEl(int[] nums) {

        int cnt = 0;
        int el = 0;
        for (int i = 0; i < nums.length; i++) {
            if (cnt == 0) {
                cnt = 1;
                el = nums[i];
            } else if (el == nums[i]) {
                cnt++;
            } else {
                cnt--;
            }
        }
        int cnt1=0;
        for (int i = 0; i < nums.length; i++) {
            
            if( nums[i] ==el);
            cnt1++;
        }

        if(cnt1 > nums.length /2){
            return el;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2};
        arrayMed f = new arrayMed();
        int k= f.majorEl(nums);
        System.out.println(k);

        // f.sortZeroOneTwo(nums);
        

        // for (int num : nums) {
        //     System.out.print(num + " ");
        // }
    }
}
