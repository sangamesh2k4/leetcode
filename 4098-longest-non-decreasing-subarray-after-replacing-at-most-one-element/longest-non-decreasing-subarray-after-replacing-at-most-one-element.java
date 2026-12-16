class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] left=new int[n];
        int[] right=new int[n];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]) left[i]=left[i-1]+1;
            if(nums[n-1-i]<=nums[n-i]) right[n-1-i]=right[n-i]+1;
        }
        int ans=0;
        for(int i=0;i<n;i++) ans=Math.max(ans,left[i]);
        for(int i=0;i<n;i++){
            if(i>0) ans=Math.max(ans,left[i-1]+1);
            if(i<n-1) ans=Math.max(ans,right[i+1]+1);
            if(i>0 && i<n-1 && nums[i-1]<=nums[i+1]) ans=Math.max(right[i+1]+1+left[i-1], ans); 
        }
        return ans;
    }
}