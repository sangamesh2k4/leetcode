class Solution {
    public int maximumSum(int[] arr) {
        if(arr.length==1) return arr[0];
        int n=arr.length;
        int noDelete=arr[0],oneDelete=arr[0],res=arr[0];
        for(int i=1;i<n;i++){
            int prevDelete=noDelete;
            noDelete=Math.max(noDelete+arr[i],arr[i]);
            oneDelete=Math.max(oneDelete+arr[i],prevDelete);
            res=Math.max(res,Math.max(oneDelete,noDelete));
        }
        return res;
    }
}