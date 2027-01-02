1class Solution {
2    public int secondHighest(String s) {
3        int max = -1;
4        int secmax = -1;
5        for(char ch : s.toCharArray()){
6            if(ch >= '0' && ch <= '9'){
7                int d = ch - '0';
8                if(d>max){
9                    secmax = max;
10                    max = d;
11                }else if(d<max && d > secmax){
12                    secmax = d;
13                }
14            }
15        }
16        return secmax;
17    }
18}