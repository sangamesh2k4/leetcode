class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char c : s.toCharArray()) freq[c-'a']++;
        int op=0;
        Arrays.sort(freq);
        for(int i=0;i+k<26;i++) op+=freq[i];
        return op;
    }
}