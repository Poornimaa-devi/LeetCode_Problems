1class Solution {
2    public int minDeletion(String s, int k) {
3        int[] freq = new int[26];
4        int distinct = 0;
5        for (int i = 0; i < s.length(); i++) {
6            if (freq[s.charAt(i) - 'a']++ == 0) distinct++;
7        }
8        int remove = distinct - k;
9        if (remove <= 0) return 0;
10
11        int[] cnt = new int[17];
12        for (int f : freq) if (f > 0) cnt[f]++;
13
14        int ans = 0;
15        for (int f = 1; remove > 0; f++) {
16            int take = Math.min(cnt[f], remove);
17            ans += take * f;
18            remove -= take;
19        }
20        return ans;
21    }
22}