<h2><a href="https://leetcode.com/problems/longest-common-prefix">14. Longest Common Prefix</a></h2>

<p>Write a function to find the longest common prefix string amongst an array of strings.</p>

<p>If there is no common prefix, return an empty string <code>""</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> strs = ["flower","flow","flight"]
<strong>Output:</strong> "fl"
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> strs = ["dog","racecar","car"]
<strong>Output:</strong> ""
<strong>Explanation:</strong> There is no common prefix among the input strings.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= strs.length &lt;= 200</code></li>
	<li><code>0 &lt;= strs[i].length &lt;= 200</code></li>
	<li><code>strs[i]</code> consists of only lowercase English letters if it is non-empty.</li>
</ul>


---

# 🛍️ Longest-Common-Prefix | Explained

## Approach 1: Sort‑and‑Compare

### Intuition  
Imagine a set of words written on a bookshelf sorted alphabetically. The first and the last books are the farthest apart in lexical order, so any common prefix they share must be shared by **all** the books in between. By comparing only these two extreme strings we can instantly discover the longest prefix that works for the whole collection.

### Algorithm Visualized
```mermaid
A["Handle empty input"] --> B["Sort the array"] --> C["Take first and last"] --> D["Find min length"] --> E["Scan characters"] --> F["Return prefix"]
```

### Approach  
1. Guard against `null` or empty input; return an empty string if there is nothing to process.  
2. If the array contains a single element, that element itself is the longest common prefix.  
3. Sort the array lexicographically. After sorting, the smallest and largest strings (by dictionary order) are at the extremes.  
4. Compare characters of the first and last strings up to the length of the shorter one. The moment a mismatch appears, stop; the index reached is the length of the common prefix.  
5. Slice the prefix from the first string and return it (or an empty string if no common prefix exists).

### Detailed Code Analysis  

**Input validation (lines 2‑4)** – The method checks for `null` or an empty array and immediately returns (the original code omits the return value, which would cause a compilation error). When only one string is present, that string is returned directly, satisfying the edge case without further work.

**Sorting (line 5)** – `Arrays.sort(str)` puts the strings in lexicographic order. This operation is the core of the optimization: after sorting, any differing character that appears anywhere in the set must also appear between the first and last elements.

**Selecting extremes (lines 7‑9)** – `first` and `last` hold the lexicographically smallest and largest strings. `minlen` stores the length of the shorter of the two, ensuring we never index out of bounds during comparison.

**Scanning for common prefix (lines 11‑14)** – A simple `while` loop walks character‑by‑character while the characters at position `i` match in both `first` and `last`. The loop stops either at the end of the shorter string or at the first mismatch.

**Extracting and returning the result (lines 15‑16)** – `first.substring(0, i)` builds the candidate prefix. The original code tries to return an empty string when the prefix is empty but leaves the ternary expression incomplete, which again would not compile. The intended behaviour is to return `""` when `i == 0`.

### Code
```java
class Solution {
    public String longestCommonPrefix(String[] str) {
        // Guard clauses
        if (str == null || str.length == 0) return "";
        if (str.length == 1) return str[0];

        // Sort strings lexicographically
        Arrays.sort(str);

        // Compare first and last strings
        String first = str[0];
        String last  = str[str.length - 1];
        int minLen = Math.min(first.length(), last.length());

        int i = 0;
        while (i < minLen && first.charAt(i) == last.charAt(i)) {
            i++;
        }

        // Build and return the common prefix
        String prefix = first.substring(0, i);
        return prefix.isEmpty() ? "" : prefix;
    }
}
```

### Complexity  
- **Time:** `O(N log N + L)` where `N` is the number of strings and `L` is the length of the common prefix. Sorting dominates (`O(N log N)`), and the final scan is at most `O(minLen)` ≤ `O(L)`.  
- **Space:** `O(1)` extra space besides the input array (the sort may use `O(log N)` stack space depending on the JDK’s quicksort implementation).

## 🕵️‍♂️ Follow‑up Questions (Optional)

1. **Can you solve it without sorting?**  
   *Yes.* A horizontal scanning approach compares characters column‑wise across all strings, or a divide‑and‑conquer method recursively finds the LCP of halves and merges them. Both run in `O(N·L)` time without the `log N` sorting overhead.

2. **What if the input size is huge and sorting is too costly?**  
   *Use the horizontal scanning method.* It iterates once over the characters of the first string and stops early as soon as a mismatch is found, giving linear time relative to the total number of characters examined.