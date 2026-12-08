class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefix=new long[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++) prefix[i]=prefix[i-1]+(long)nums[i];
        long minAvg=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            long left=Math.abs(prefix[i]/(i+1));
            long right=(n-i-1==0)? 0 : (prefix[n-1]-prefix[i])/(n-i-1);
            long currAvg=Math.abs(left-right);
            if(currAvg<minAvg){
                minAvg=currAvg;
                ans=i;
                }
        }
        return ans;
    }
}