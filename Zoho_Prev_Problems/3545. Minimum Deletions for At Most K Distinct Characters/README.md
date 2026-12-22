<h2><a href="https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters">3545. Minimum Deletions for At Most K Distinct Characters</a></h2>

<p>You are given a string <code>s</code> consisting of lowercase English letters, and an integer <code>k</code>.</p>

<p>Your task is to delete some (possibly none) of the characters in the string so that the number of <strong>distinct</strong> characters in the resulting string is <strong>at most</strong> <code>k</code>.</p>

<p>Return the <strong>minimum</strong> number of deletions required to achieve this.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "abc", k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">1</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li><code>s</code> has three distinct characters: <code>'a'</code>, <code>'b'</code> and <code>'c'</code>, each with a frequency of 1.</li>
	<li>Since we can have at most <code>k = 2</code> distinct characters, remove all occurrences of any one character from the string.</li>
	<li>For example, removing all occurrences of <code>'c'</code> results in at most <code>k</code> distinct characters. Thus, the answer is 1.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "aabb", k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li><code>s</code> has two distinct characters (<code>'a'</code> and <code>'b'</code>) with frequencies of 2 and 2, respectively.</li>
	<li>Since we can have at most <code>k = 2</code> distinct characters, no deletions are required. Thus, the answer is 0.</li>
</ul>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = "yyyzz", k = 1</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li><code>s</code> has two distinct characters (<code>'y'</code> and <code>'z'</code>) with frequencies of 3 and 2, respectively.</li>
	<li>Since we can have at most <code>k = 1</code> distinct character, remove all occurrences of any one character from the string.</li>
	<li>Removing all <code>'z'</code> results in at most <code>k</code> distinct characters. Thus, the answer is 2.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 16</code></li>
	<li><code>1 &lt;= k &lt;= 16</code></li>
	<li><code>s</code> consists only of lowercase English letters.</li>
</ul>

<p> </p>


---

# 🛍️ Minimum-Deletions-for-At-Most-K-Distinct-Characters | Explained

## Approach 1: Frequency‑Bucket Greedy

### Intuition  
Think of each character as a stack of bricks, where the height of the stack equals how many times the character appears. If we must keep at most **k** distinct stacks, we should start removing the smallest stacks first – they cost the fewest deletions per distinct character eliminated. By repeatedly “flattening” the shortest stacks we reach the desired number of distinct characters with minimal deletions.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Count characters"] --> B["Compute distinct count"]
    B --> C["If distinct ≤ k return 0"]
    C --> D["Build frequency buckets"]
    D --> E["Remove smallest frequencies"]
    E --> F["Accumulate deletions"]
    F --> G["Return answer"]
```

### Approach  
1. **Count frequencies** of all letters in `s`. While counting, also track the number of distinct characters (`distinct`).  
2. Compute how many distinct characters must be eliminated: `remove = distinct - k`. If this value is ≤ 0 we are already within the limit, so answer is 0.  
3. **Bucket frequencies**: create an array `cnt` where `cnt[f]` stores how many characters appear exactly `f` times. The maximum possible frequency is `s.length() ≤ 10⁵`, but because there are only 26 letters we can safely size the bucket to 17 (the largest frequency any letter can have given constraints).  
4. Starting from the smallest frequency `f = 1`, take as many characters as needed from the current bucket (`take = min(cnt[f], remove)`). Each taken character contributes `f` deletions, so add `take * f` to the answer and decrease `remove` accordingly.  
5. Continue increasing `f` until `remove` becomes zero. The accumulated deletions in `ans` is the minimal number required.

### Detailed Code Analysis  

*Lines 3‑7* build the frequency array `freq[26]`. The post‑increment inside the `if` simultaneously records the first occurrence of a character, allowing `distinct` to be incremented only when a new letter is seen.

*Lines 8‑9* compute how many distinct characters must be removed (`remove`). An early exit returns `0` when the string already satisfies the constraint.

*Lines 11‑12* construct the bucket array `cnt`. For every non‑zero frequency `f` we increment `cnt[f]`. Because there are at most 26 non‑zero entries, the bucket remains tiny.

*Lines 14‑19* perform the greedy removal. The loop iterates over increasing frequencies (`f`). For each frequency we can eliminate up to `cnt[f]` distinct characters; we only need `remove` of them, so `take = min(cnt[f], remove)`. Each eliminated character costs `f` deletions, which are added to `ans`. The loop stops as soon as `remove` drops to zero.

*Line 20* returns the accumulated minimal deletions.

### Code
```java
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a']++ == 0) distinct++;
        }
        int remove = distinct - k;
        if (remove <= 0) return 0;

        int[] cnt = new int[17];
        for (int f : freq) if (f > 0) cnt[f]++;

        int ans = 0;
        for (int f = 1; remove > 0; f++) {
            int take = Math.min(cnt[f], remove);
            ans += take * f;
            remove -= take;
        }
        return ans;
    }
}
```

### Complexity  
- **Time:** `O(n + 26 + maxFreq)` → `O(n)`, where `n = s.length()`. Counting is linear, bucket construction touches at most 26 entries, and the greedy loop runs at most up to the highest frequency (≤ n) but stops early once `remove` is satisfied.  
- **Space:** `O(1)` – fixed‑size arrays of length 26 and 17, independent of input size.

## 🕵️‍♂️ Follow‑up Questions (Optional)

1. **What if the alphabet size were larger (e.g., Unicode)?**  
   *Answer:* The bucket array would need to be sized up to the maximum possible frequency (`s.length()`), turning the bucket step into `O(n)` space. An alternative is to use a priority queue (max‑heap) of frequencies, which remains `O(m log m)` where `m` is the number of distinct characters.

2. **Can we solve it without extra buckets?**  
   *Answer:* Yes. Sort the non‑zero frequencies in descending order, then iterate from the smallest side, removing characters until only `k` remain. Sorting costs `O(m log m)` (with `m ≤ 26`), still constant for English letters, but the bucket method is faster in practice.