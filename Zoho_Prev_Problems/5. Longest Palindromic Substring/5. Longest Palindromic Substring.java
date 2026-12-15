1class Solution {
2    public String longestPalindrome(String s) {
3        int len = s.length();
4        String result = ;
5        for(int i=0;i<len;i++){
6            for(int j=i;j<len;j++){
7                String sub = s.substring(i,j+1);
8                if(isPalindrome(sub) && sub.length()>result.length()){
9                    result=sub;
10                }
11            }
12        }
13        return result;
14    }
15
16    public boolean isPalindrome(String str){
17        int left = 0;
18        int right = str.length()-1;
19        while(left<right){
20            if(str.charAt(left)!=str.charAt(right)) return false;
21            left++;
22            right--;
23        }
24        return true;
25    }
26
27}