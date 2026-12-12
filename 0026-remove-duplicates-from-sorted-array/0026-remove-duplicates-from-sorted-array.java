class Solution {
    public int removeDuplicates(int[] nums) {
        int lengthOfNums = nums.length;
        int i = 0;
        for ( int j = 1; j < lengthOfNums; j ++){
            if ( nums[i] != nums[j]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
        
    }
}