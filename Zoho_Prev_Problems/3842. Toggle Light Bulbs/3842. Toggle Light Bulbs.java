1class Solution {
2    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
3        int[] cnt = new int[101];
4        for (int x : bulbs) cnt[x]++;
5        List<Integer> ans = new ArrayList<>();
6        for (int i = 1; i <= 100; i++) {
7            if ((cnt[i] % 2) == 1) ans.add(i);
8        }
9        return ans;
10    }
11}