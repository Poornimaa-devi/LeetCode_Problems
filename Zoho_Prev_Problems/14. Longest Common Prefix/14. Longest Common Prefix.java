1class Solution {
2    public String longestCommonPrefix(String[] str) {
3        if(str==null || str.length==0) return ;
4        if(str.length==1) return str[0];
5        Arrays.sort(str);
6        
7        String first = str[0];
8        String last = str[str.length-1];
9        int minlen = Math.min(first.length(),last.length());
10        
11        int i = 0;
12        while(i<minlen && first.charAt(i)==last.charAt(i)){
13            i++;
14        }
15        String prefix = first.substring(0,i);
16        return prefix.isEmpty() ?  : prefix;
17    }
18}