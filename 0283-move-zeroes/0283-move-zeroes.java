class Solution {
    public void moveZeroes(int[] nums) {  // void: change the array, return nothing
        int k = 0;
        for (int x : nums) {
            if (x != 0) nums[k++] = x;    // write, then move k
        }
        while (k < nums.length) nums[k++] = 0;
    }
}