<h2><a href="https://leetcode.com/problems/longest-palindromic-substring">5. Longest Palindromic Substring</a></h2>

<p>Given a string <code>s</code>, return <em>the longest</em> <span data-keyword="palindromic-string" class=" cursor-pointer relative text-dark-blue-s text-sm"><button type="button" aria-haspopup="dialog" aria-expanded="false" aria-controls="radix-_r_v_" data-state="closed" class=""><em>palindromic</em></button></span> <span data-keyword="substring-nonempty" class=" cursor-pointer relative text-dark-blue-s text-sm"><button type="button" aria-haspopup="dialog" aria-expanded="false" aria-controls="radix-_r_10_" data-state="closed" class=""><em>substring</em></button></span> in <code>s</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> s = "babad"
<strong>Output:</strong> "bab"
<strong>Explanation:</strong> "aba" is also a valid answer.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> s = "cbbd"
<strong>Output:</strong> "bb"
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 1000</code></li>
	<li><code>s</code> consist of only digits and English letters.</li>
</ul>


---

# 🛍️ Longest-Palindromic-Substring | Explained

## Approach 1: Brute‑Force Expansion  
### Intuition  
Imagine checking every possible window of a string, like sliding a magnifying glass over every start‑and‑end pair. If the window spells the same forwards and backwards, it’s a palindrome. By keeping the longest window that satisfies this property, we eventually discover the answer.

### Algorithm Visualized
```mermaid
A["Iterate start index"] --> B["Iterate end index"] --> C["Extract substring"] --> D["Check palindrome"] --> E["Update best"] --> F["Return result"]
```

### Approach  
1. **Outer loop** picks a left boundary `i` (0 … n‑1).  
2. **Inner loop** picks a right boundary `j` (i … n‑1).  
3. The substring `s[i..j]` is taken with `s.substring(i, j+1)`.  
4. `isPalindrome` validates the substring by two‑pointer comparison.  
5. If the substring is a palindrome **and** longer than the current best, replace the stored result.  
6. After all pairs are examined, return the longest palindrome found.

### Detailed Code Analysis  
- **Setup (lines 3‑4).** The method records the input length and declares `result` to hold the longest palindrome found so far. In the original snippet `result` is left uninitialized (`String result = ;`), which would not compile; conceptually it should start as an empty string.  
- **Nested enumeration (lines 5‑12).** Two nested `for` loops generate every possible `(i, j)` pair. The inner loop starts at `i` to avoid duplicate work and ensures `j` never precedes `i`.  
- **Substring extraction (line 7).** `s.substring(i, j+1)` creates the candidate substring. This operation is O(k) where *k* is the substring length, adding overhead to the brute‑force scan.  
- **Palindrome test (lines 8‑10).** The helper `isPalindrome` runs a two‑pointer scan from both ends toward the centre, exiting early on a mismatch. If the candidate passes and is longer than `result`, it becomes the new answer.  
- **Result return (line 13).** After exhaustively checking every interval, the method returns the longest palindrome stored in `result`.

### Code
```java
class Solution {
    public String longestPalindrome(String s) {
        int len = s.length();
        String result = ;                 // should be initialized, e.g., ""
        for (int i = 0; i < len; i++) {
            for (int j = i; j < len; j++) {
                String sub = s.substring(i, j + 1);
                if (isPalindrome(sub) && sub.length() > result.length()) {
                    result = sub;
                }
            }
        }
        return result;
    }

    public boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
```

### Complexity  
- **Time:** O(n³)  
  * The two nested loops generate O(n²) substrings.  
  * Each `isPalindrome` call scans up to O(n) characters, yielding O(n³) total work.  
- **Space:** O(1) auxiliary (ignoring the immutable `String` objects created by `substring`).  

## 🕵️‍♂️ Follow-up Questions (Optional)  
1. **Can we improve the time complexity?**  
   *Yes.* Manacher’s algorithm runs in O(n) time, and a center‑expansion approach runs in O(n²) but with O(1) extra space and no substring creation.  
2. **Why does the current solution use `substring`, and is it costly?**  
   *`substring` creates a new `String` object copying characters, which adds O(k) overhead per check. Avoiding it (e.g., by expanding around centers directly on indices) reduces constant factors.