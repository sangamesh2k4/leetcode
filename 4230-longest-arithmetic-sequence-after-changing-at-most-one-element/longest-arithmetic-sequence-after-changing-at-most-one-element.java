class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;
        int[] diff=new int[n];
        int[] left=new int[n];
        int[] right=new int[n];

        for(int i=1;i<n;i++) diff[i]=nums[i]-nums[i-1];
        Arrays.fill(left,2);
        Arrays.fill(right,2);
        left[0]=1;
        right[n-1]=1;
        for(int i=2;i<n;i++){
            if(diff[i]==diff[i-1]) left[i]=left[i-1]+1;
            if(diff[n-i+1]==diff[n-i]) right[n-i-1]=right[n-i]+1;
        }
        int ans=3;
        for(int i=0;i<n;i++){
            ans=Math.max(ans,Math.max(left[i],right[i]));
            if(i>0) ans=Math.max(ans,left[i-1]+1);
            if(i<n-1) ans=Math.max(ans,right[i+1]+1);
            if(i>0 && i<n-1){
                int gap=nums[i+1]-nums[i-1];
                if(gap%2==0){
                    int d=gap/2;
                    int len=3;
                    if(i>1 && diff[i-1]==d) len+=left[i-1]-1;
                    if(i<n-2 && diff[i+2]==d)len+=right[i+1]-1;
                    ans=Math.max(ans,len);
                }
            }

        }
        return ans;
    }
}