class Solution {
    public int removeDuplicates(int[] nums) {
        int lengthOfNums = nums.length;           // 数组长度
        int i = 0;
        // 慢指针 i 指向"已经整理好的区域"的最后一个位置
        // 一开始 nums[0] 保留, 因为第一个数字不可能是重复的
        // 所以整理好的区域就是 [0] 这一个格子，i = 0

        for ( int j = 1; j < lengthOfNums; j ++){
        // 快指针 j 是从 1 号格子开始，把后面每个格子都检查一遍

            if ( nums[i] != nums[j]){
            // j 看到的数字，和整理好区域的最后一个数字一样吗
            // 一样 → 重复了，什么都不做，j 继续往后走
            // 不一样 → 是新数字，要把它收进整理好的区域

                i++;     // 整理好的区域往后扩一格，腾出新位置
                nums[i] = nums[j];  // 把新数字覆盖到这个位置上
            }
        }
        return i+1; 
        // i 是最后一个位置的编号，编号从 0 开始，所以个数 = 编号 + 1
        
    }
}