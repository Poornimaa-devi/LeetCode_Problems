1class Solution {
2    public List<Integer> majorityElement(int[] nums) {
3        List<Integer> list=new ArrayList<>();
4        int min=nums.length/3 +1, cnt1=0,cnt2=0,ele1=Integer.MIN_VALUE,ele2=Integer.MIN_VALUE;
5        for(int i=0;i<nums.length;i++)
6        {
7            if(cnt1==0 && nums[i]!=ele2)
8            {
9                cnt1=1;
10                ele1=nums[i];
11            }
12            else if(cnt2==0 && nums[i]!=ele1)
13            {
14                cnt2=1;
15                ele2=nums[i];
16            }
17            else if(ele1==nums[i])
18            {
19                cnt1++;
20            }
21            else if(ele2==nums[i])
22            {
23                cnt2++;
24            }
25            else{
26                cnt1--;
27                cnt2--;
28
29            }
30        }
31        //manual check
32        cnt1=0; cnt2=0;
33        for(int i=0;i<nums.length;i++)
34        {
35            if(ele1==nums[i])cnt1++;
36            if(ele2==nums[i])cnt2++;
37        }
38        if(cnt1>=min)list.add(ele1);
39        if(cnt2>=min)list.add(ele2);
40        return list;
41    }
42}