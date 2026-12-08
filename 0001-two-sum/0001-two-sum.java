class Solution {
    public int[] twoSum(int[] nums, int target) {
        int lengths = nums.length;
        for (int i = 0; i< lengths-1; i++){
            for (int j = i+1; j<lengths; j++){
                if(nums[i]+nums[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
        
        
    }
}