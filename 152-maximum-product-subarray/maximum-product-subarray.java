class Solution {
    public int maxProduct(int[] nums) {
        if(nums.length==1) return nums[0];
      int largestSum=Integer.MIN_VALUE;
      for(int i=0;i<nums.length;i++){
        int currSum=1;
        for(int j=i;j<nums.length;j++){
            currSum*=nums[j];
            largestSum=Math.max(largestSum,currSum);
        }
      }
      return largestSum<0 ? 0 : largestSum;  
    }
}