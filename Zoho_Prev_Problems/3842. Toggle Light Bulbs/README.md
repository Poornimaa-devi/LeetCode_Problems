<h2><a href="https://leetcode.com/problems/toggle-light-bulbs">3842. Toggle Light Bulbs</a></h2>

<p>You are given an array <code>bulbs</code> of integers between 1 and 100.</p>

<p>There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.</p>

<p>For each element <code>bulbs[i]</code> in the array <code>bulbs</code>:</p>

<ul>
	<li>If the <code>bulbs[i]<sup>th</sup></code> light bulb is currently off, switch it on.</li>
	<li>Otherwise, switch it off.</li>
</ul>

<p>Return the list of integers denoting the light bulbs that are on in the end, <strong>sorted</strong> in <strong>ascending</strong> order. If no bulb is on, return an empty list.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> bulbs<span class="example-io"> = [10,30,20,10]</span></p>

<p><strong>Output:</strong> <span class="example-io">[20,30]</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>The <code>bulbs[0] = 10<sup>th</sup></code> light bulb is currently off. We switch it on.</li>
	<li>The <code>bulbs[1] = 30<sup>th</sup></code> light bulb is currently off. We switch it on.</li>
	<li>The <code>bulbs[2] = 20<sup>th</sup></code> light bulb is currently off. We switch it on.</li>
	<li>The <code>bulbs[3] = 10<sup>th</sup></code> light bulb is currently on. We switch it off.</li>
	<li>In the end, the 20<sup>th</sup> and the 30<sup>th</sup> light bulbs are on.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> bulbs<span class="example-io"> = [100,100]</span></p>

<p><strong>Output:</strong> <span class="example-io">[]</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>The <code>bulbs[0] = 100<sup>th</sup></code> light bulb is currently off. We switch it on.</li>
	<li>The <code>bulbs[1] = 100<sup>th</sup></code> light bulb is currently on. We switch it off.</li>
	<li>In the end, no light bulb is on.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= bulbs.length &lt;= 100</code></li>
	<li><code>1 &lt;= bulbs[i] &lt;= 100</code></li>
</ul>


---

# 🛍️ Toggle-Light-Bulbs | Explained

## Approach 1: Frequency Counting
### Intuition
Imagine each bulb number as a light switch that can be flipped multiple times. Only bulbs toggled an odd number of times stay on, while an even number of toggles leaves them off. By counting how many times each bulb appears in the input, we can instantly decide which bulbs remain on.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Count occurrences"] --> B["Iterate over range"] --> C["Check odd count"] --> D["Add to result"] --> E["Return list"]
```

### Approach
1. **Count frequencies** – Create a fixed‑size array (size 101 because bulb numbers range from 1 to 100) and increment the slot for each bulb value in the input list.
2. **Select odd‑frequency bulbs** – Scan the array from 1 to 100; whenever a count is odd, the corresponding bulb number is added to the answer list.
3. **Return the result** – The list now contains exactly those bulbs that would stay lit after all toggles.

### Detailed Code Analysis
The solution starts by allocating an integer array `cnt` of length 101 (line 3). This array acts as a frequency map where the index directly represents a bulb number, eliminating the need for a hash map and guaranteeing O(1) access.

A simple enhanced‑for loop (line 4) walks through the input `bulbs` list and increments the appropriate counter. Because the array size is constant, this step runs in linear time relative to the number of toggles.

Next, an empty `ArrayList<Integer>` is prepared (line 5) to collect the final result. Another loop (lines 6‑8) iterates over the valid bulb numbers (1‑100). The modulo operation (`cnt[i] % 2`) detects odd counts; when true, the bulb index `i` is appended to the answer list. This scan is also O(100) ≈ O(1) due to the fixed range.

Finally, the populated list is returned (line 9). All operations use primitive arrays and simple loops, making the implementation both fast and memory‑efficient.

### Code
```java
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] cnt = new int[101];
        for (int x : bulbs) cnt[x]++;
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if ((cnt[i] % 2) == 1) ans.add(i);
        }
        return ans;
    }
}
```

### Complexity
- **Time:** O(N + M) where N is the number of toggle events (`bulbs.size()`) and M = 100 is the constant range of bulb IDs. Practically O(N).
- **Space:** O(M) = O(1) extra space for the fixed‑size frequency array plus the output list.

## 🕵️‍♂️ Follow-up Questions (Optional)
1. **What if bulb IDs are not limited to 100?**  
   Use a `HashMap<Integer, Integer>` for counting frequencies, which changes the space complexity to O(K) where K is the number of distinct bulb IDs.

2. **Can we solve it without extra counting storage?**  
   Yes—by sorting the input list and scanning it to count consecutive duplicates, achieving O(N log N) time and O(1) additional space (aside from the output list).