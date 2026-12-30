class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0 , best = 0;
        for(int x : nums){
            if (x==1)count++;
            else count =0;
            best =Math.max(best,count);
        }
        return best;
    }
}