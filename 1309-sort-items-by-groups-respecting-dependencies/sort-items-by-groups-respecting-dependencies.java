class Solution {
    List<Integer> toposort(List<List<Integer>> before){
        int n=before.size();
        List<List<Integer>> after=new ArrayList<>();
        for(int v=0;v<n;v++) after.add(new ArrayList<>());
        int[] need=new int[n];
        List<Integer> ready=new ArrayList<>();
        for(int v=0;v<n;v++){
            need[v]=before.get(v).size();
            for(int u : before.get(v)) after.get(u).add(v);
            if(need[v]==0) ready.add(v);
        }
        for(int k=0;k<ready.size();k++)
        for(int v : after.get(ready.get(k)))
        if(--need[v]==0) ready.add(v);
        return ready.size()==n ? ready : List.of(); 
    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0;i<n;i++){
         if(group[i]==-1){
            group[i]=m;
            m++;
         }
        }
        List<List<Integer>> beforeGroups=new ArrayList<>();
        for(int i=0;i<m;i++) beforeGroups.add(new ArrayList<>());
        for(int i=0;i<n;i++)
        for(int j : beforeItems.get(i))
        if(group[i]!= group[j]) beforeGroups.get(group[i]).add(group[j]);
        List<Integer> items=toposort(beforeItems),groups=toposort(beforeGroups);
        if(items.isEmpty() || groups.isEmpty()) return new int[]{};
        List<List<Integer>> itemsInGroups=new ArrayList<>();
        for(int i=0;i<m;i++) itemsInGroups.add(new ArrayList<>());
        for(int item :items) itemsInGroups.get(group[item]).add(item);
        List<Integer> result=new ArrayList<>();
        for(int g : groups) result.addAll(itemsInGroups.get(g));
        int[] results=new int[items.size()];
        for(int i=0;i<items.size();i++) results[i]=result.get(i);
        return results;
    }
}