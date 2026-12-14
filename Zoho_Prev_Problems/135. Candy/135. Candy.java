1class Solution {
2    public int candy(int[] ratings) {
3        int n = ratings.length;
4        int total = 0;
5        int candy [] = new int[n];
6        Arrays.fill(candy,1);
7        for(int i=1;i<n;i++){
8            if(ratings[i] > ratings[i-1]){
9                candy[i]=candy[i-1]+1;
10            }
11        }
12        for(int i=n-2;i>=0;i--){
13            if(ratings[i] > ratings[i+1]){
14                candy[i] = Math.max(candy[i],candy[i+1]+1);
15            }
16        }
17
18        for(int i=0;i<n;i++){
19            total+=candy[i];
20        }
21        return total;
22    }
23}