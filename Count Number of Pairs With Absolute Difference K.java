class Solution {
    public int countKDifference(int[] nums, int k) {
        int n=nums.length;
        int count=0;
        for(int i=0;i<n;i++){
                if(Math.abs(nums[i]-nums[i+1])==k){
                    count++;
                }
        }
        return count;


    }
}
