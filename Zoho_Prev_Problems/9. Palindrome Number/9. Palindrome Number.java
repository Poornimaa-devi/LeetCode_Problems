1class Solution {
2    public boolean isPalindrome(int x) {
3        
4        if(x<0){
5            return false;
6        }
7        else{
8        int n = x;
9        int rev = 0;
10        while(n>0){
11            int a = n%10;
12            rev = (rev*10)+a;
13            n/=10;
14        }
15        
16           return (rev==x);
17        
18        }
19        
20        
21    }
22    
23}