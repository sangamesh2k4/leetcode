class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char c : s.toCharArray()) freq[c-'a']++;
        List<Integer> list=new ArrayList<>();
        for(int i : freq)
        if(i>0) list.add(i);
        int op=0;
        Collections.sort(list);
        while(list.size()>k){
            op+=list.remove(0);
        }
        return op;
    }
}