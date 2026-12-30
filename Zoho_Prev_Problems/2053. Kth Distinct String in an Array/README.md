<h2><a href="https://leetcode.com/problems/kth-distinct-string-in-an-array">2053. Kth Distinct String in an Array</a></h2>

<p>A <strong>distinct string</strong> is a string that is present only <strong>once</strong> in an array.</p>

<p>Given an array of strings <code>arr</code>, and an integer <code>k</code>, return <em>the </em><code>k<sup>th</sup></code><em> <strong>distinct string</strong> present in </em><code>arr</code>. If there are <strong>fewer</strong> than <code>k</code> distinct strings, return <em>an <strong>empty string </strong></em><code>""</code>.</p>

<p>Note that the strings are considered in the <strong>order in which they appear</strong> in the array.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> arr = ["d","b","c","b","c","a"], k = 2
<strong>Output:</strong> "a"
<strong>Explanation:</strong>
The only distinct strings in arr are "d" and "a".
"d" appears 1<sup>st</sup>, so it is the 1<sup>st</sup> distinct string.
"a" appears 2<sup>nd</sup>, so it is the 2<sup>nd</sup> distinct string.
Since k == 2, "a" is returned. 
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> arr = ["aaa","aa","a"], k = 1
<strong>Output:</strong> "aaa"
<strong>Explanation:</strong>
All strings in arr are distinct, so the 1<sup>st</sup> string "aaa" is returned.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> arr = ["a","b","a"], k = 3
<strong>Output:</strong> ""
<strong>Explanation:</strong>
The only distinct string is "b". Since there are fewer than 3 distinct strings, we return an empty string "".
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= k &lt;= arr.length &lt;= 1000</code></li>
	<li><code>1 &lt;= arr[i].length &lt;= 5</code></li>
	<li><code>arr[i]</code> consists of lowercase English letters.</li>
</ul>


---

# 🛍️ Kth-Distinct-String-in-an-Array | Explained

## Approach 1: Frequency‑Map Scan
### Intuition
Think of the array as a crowd where each person (string) may appear multiple times. By first counting how many times each person shows up, we can later walk through the crowd once more and pick the *k‑th* person who appears exactly once. The two‑pass strategy guarantees the original order is respected while still allowing O(1) checks for “unique”.

### Algorithm Visualized
```mermaid
flowchart LR
    A["Count frequencies"] --> B["Iterate original order"]
    B --> C["Check if frequency is 1"]
    C --> D["Increment distinct counter"]
    D --> E["If counter equals k, return"]
    E --> F["End – no k‑th distinct"]
```

### Approach
1. **First pass – build frequency map**  
   Iterate over `arr` and store each string’s occurrence count in a `HashMap<String, Integer>`.
2. **Second pass – locate the k‑th distinct**  
   Walk `arr` again; for every element whose map count equals `1`, increase a running `distinctcount`.  
   When `distinctcount` matches `k`, return that string immediately.
3. **Fallback**  
   If the loop finishes without reaching `k`, the method should return an empty string (the provided code has a placeholder).

### Detailed Code Analysis
- **Lines 3‑6** create a `HashMap` and populate it using `map.getOrDefault(s,0)+1`. This compactly handles both first‑time and repeated appearances without extra conditionals.
- **Lines 7‑15** constitute the second scan. The variable `distinctcount` tallies how many unique strings have been seen so far. The `if (map.get(s) == 1)` guard isolates strings that occur exactly once, mirroring the “unique” definition.
- **Lines 12‑14** perform the early‑exit check: as soon as the count matches `k`, the current string `s` is returned, preserving the original ordering.
- **Line 17** is intended to handle the “not found” case. In a correct implementation it would return `""` (empty string) as specified by the problem statement, but the placeholder `return ;` is a compilation error and should be fixed.

### Code
```java
class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        int distinctcount = 0;
        for (String s : arr) {
            if (map.get(s) == 1) {
                distinctcount++;
                if (distinctcount == k) {
                    return s;
                }
            }
        }
        return ""; // fallback when k‑th distinct does not exist
    }
}
```

### Complexity
- **Time:**  
  - First pass visits each element once → O(n).  
  - Second pass also O(n).  
  - Overall O(n) where *n* = `arr.length`.
- **Space:**  
  - The hash map stores at most one entry per distinct string → O(m) where *m* ≤ *n* (worst‑case all strings are unique).

## 🕵️‍♂️ Follow‑up Questions (Optional)

1. **Can we solve it in a single pass?**  
   Yes, by maintaining a linked hash map that preserves insertion order and updates counts on the fly. After processing the array, iterate over the linked hash map entries to find the *k‑th* entry with count 1. This still uses O(n) time and O(m) space but avoids a second explicit scan of the original array.

2. **What if the input size is huge and memory is constrained?**  
   Use a two‑phase streaming approach: first count frequencies with an external sort or a count‑min sketch to approximate frequencies, then make a second pass to locate the exact *k‑th* distinct. This trades exactness for reduced memory usage.