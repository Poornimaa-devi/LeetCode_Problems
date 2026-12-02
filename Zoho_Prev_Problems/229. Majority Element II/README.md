<h2><a href="https://leetcode.com/problems/majority-element-ii">229. Majority Element II</a></h2>

<p>Given an integer array of size <code>n</code>, find all elements that appear more than <code>⌊n / 3⌋</code> times.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [3,2,3]
<strong>Output:</strong> [3]
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [1]
<strong>Output:</strong> [1]
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> nums = [1,2]
<strong>Output:</strong> [1,2]
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>-10<sup>9</sup> &lt;= nums[i] &lt;= 10<sup>9</sup></code></li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow up:</strong> Could you solve the problem in linear time and in <code>O(1)</code> space?</p>


---

# 🛍️ Majority-Element-II | Explained

## Approach 1: Boyer‑Moore Majority Vote (Generalized to 2 candidates)
### Intuition
If an element appears more than ⌊n/3⌋ times, there can be at most **two** such elements. Imagine two “voting stations”: each station holds a candidate and a vote count. When a new number matches a station’s candidate, it gains a vote; otherwise the stations lose a vote together. After a full pass, any remaining candidates are the only possible majority‑elements, and a second pass confirms their frequencies.

### Algorithm Visualized
```mermaid
flowchart LR
    A["Initialize candidates"] --> B["Iterate array"] --> C["Update candidates / counts"] --> D["Re‑count actual frequencies"] --> E["Collect valid results"]
```

### Approach
1. **First pass (candidate selection)** – Keep two candidate values (`ele1`, `ele2`) and their counters (`cnt1`, `cnt2`).  
   *If a counter is zero, adopt the current number as the new candidate (provided it isn’t the other candidate).  
   *If the current number matches a candidate, increment the corresponding counter.  
   *Otherwise decrement both counters, representing a “vote” taken away from both candidates.

2. **Second pass (validation)** – Reset the counters and count how many times each candidate really occurs in the array.

3. **Result construction** – An element qualifies if its verified count is at least `⌊n/3⌋ + 1`. Add qualifying candidates to the result list and return it.

### Detailed Code Analysis
- **Initialization (lines 4‑5)**: `min` stores the threshold `n/3 + 1`. Counters start at zero, and sentinel values (`Integer.MIN_VALUE`) are used for the two candidate slots.
- **First traversal (lines 6‑30)**: The loop follows the generalized Boyer‑Moore logic.  
  *When `cnt1` is zero and the current number isn’t already `ele2`, it becomes the first candidate (`ele1`).  
  *Similarly for `cnt2`.  
  *If the element equals `ele1` or `ele2`, the respective counter is incremented.  
  *If it matches none, both counters are decremented, effectively discarding a “vote” from both candidates.
- **Manual verification (lines 31‑38)**: After the first pass the algorithm may have kept spurious candidates, so it recomputes the exact frequencies of `ele1` and `ele2`. If either frequency meets the threshold, it is added to the output list.
- **Return (line 40)**: The list contains zero, one, or two majority‑elements.

### Code
```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int min = nums.length / 3 + 1;
        int cnt1 = 0, cnt2 = 0;
        int ele1 = Integer.MIN_VALUE, ele2 = Integer.MIN_VALUE;

        // First pass: find up to two candidates
        for (int num : nums) {
            if (cnt1 == 0 && num != ele2) {
                cnt1 = 1;
                ele1 = num;
            } else if (cnt2 == 0 && num != ele1) {
                cnt2 = 1;
                ele2 = num;
            } else if (num == ele1) {
                cnt1++;
            } else if (num == ele2) {
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        // Second pass: verify actual counts
        cnt1 = 0;
        cnt2 = 0;
        for (int num : nums) {
            if (num == ele1) cnt1++;
            if (num == ele2) cnt2++;
        }

        if (cnt1 >= min) list.add(ele1);
        if (cnt2 >= min) list.add(ele2);
        return list;
    }
}
```

### Complexity
- **Time:** `O(n)` – two linear scans over the input array.  
- **Space:** `O(1)` – only a few integer variables and the output list (which holds at most two elements).  

## 🕵️‍♂️ Follow-up Questions (Optional)
1. **Why can there be at most two elements > n/3?**  
   *Proof by contradiction: if three distinct elements each appeared > n/3 times, their total count would exceed `n`, which is impossible.

2. **How would you adapt the algorithm for the “> n/k” generalization?**  
   *Maintain `k‑1` candidate slots with counters, apply the same vote‑cancelling rule, then verify each candidate in a second pass. The time stays `O(n)` and space becomes `O(k)`.