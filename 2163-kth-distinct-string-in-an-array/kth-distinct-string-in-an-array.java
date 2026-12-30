class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map=new HashMap<>();
        for( String s : arr) map.put(s,map.getOrDefault(s,0)+1);
        for( String s : arr) {
            if(map.getOrDefault(s,0)<2) k--;
            if(0==k) return s;
        }
        return "";
    }
}