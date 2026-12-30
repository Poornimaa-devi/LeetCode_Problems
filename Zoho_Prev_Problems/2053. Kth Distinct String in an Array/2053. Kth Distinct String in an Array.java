1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        HashMap<String,Integer> map = new HashMap<>();
4        for(String s : arr){
5            map.put(s,map.getOrDefault(s,0)+1);
6        }
7        int distinctcount=0;
8        for(String s: arr){
9             if(map.get(s)==1){
10                distinctcount++;
11
12                if(distinctcount==k){
13                    return s;
14                }
15             }
16        }
17        return ;
18    }
19}
20