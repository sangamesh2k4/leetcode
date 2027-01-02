class Solution {
    public int secondHighest(String s) {
        int firstMax=-1,secondMax=-1;
        for(char c : s.toCharArray()){
            if(c>='0' && c<='9'){
                int n=c-'0';
                if(n>firstMax){
                    secondMax=firstMax;
                    firstMax=n;
                }else if(firstMax > n && secondMax<n) secondMax=n;
            }
        }
        return secondMax;
    }
}