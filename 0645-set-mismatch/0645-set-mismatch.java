class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
int sum=0; int actualSum=0; 
int duplicate=0; int missing=0;
int n = nums.length;

for(int i=0; i <n ; i++){
sum =n * (n+1)/2;
actualSum+= nums[i];
if(! set.add(nums[i]) ){
duplicate = nums[i];}
}
missing = sum-actualSum + duplicate;
return new int[] { duplicate, missing};
    }
}