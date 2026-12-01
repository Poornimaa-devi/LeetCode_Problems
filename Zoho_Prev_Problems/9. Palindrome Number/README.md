<h2><a href="https://leetcode.com/problems/palindrome-number">9. Palindrome Number</a></h2>

<p>Given an integer <code>x</code>, return <code>true</code> if <code>x</code> is a <span data-keyword="palindrome-integer" class=" cursor-pointer relative text-dark-blue-s text-sm"><button type="button" aria-haspopup="dialog" aria-expanded="false" aria-controls="radix-_r_u_" data-state="closed" class=""><strong>palindrome</strong></button></span>, and <code>false</code> otherwise.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> x = 121
<strong>Output:</strong> true
<strong>Explanation:</strong> 121 reads as 121 from left to right and from right to left.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> x = -121
<strong>Output:</strong> false
<strong>Explanation:</strong> From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> x = 10
<strong>Output:</strong> false
<strong>Explanation:</strong> Reads 01 from right to left. Therefore it is not a palindrome.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>-2<sup>31</sup>&nbsp;&lt;= x &lt;= 2<sup>31</sup>&nbsp;- 1</code></li>
</ul>

<p>&nbsp;</p>
<strong>Follow up:</strong> Could you solve it without converting the integer to a string?

---

# 🛍️ Palindrome-Number | Explained

## Approach 1: Reverse‑Half (Full Reverse)  

### Intuition  
Think of a number as a string of digits written on a strip of paper.  
If you flip the strip and read it backwards, the original and the flipped
versions will match only when the number is a palindrome.  
The algorithm simply builds that flipped version (the reversed integer) and
checks equality.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Negative check"] --> B["Copy original"] --> C["Build reverse"] --> D["Compare"] --> E["Return result"]
```

### Approach  
1. **Reject negatives** – any negative integer cannot be a palindrome because
   the minus sign has no counterpart at the end.  
2. **Copy the input** into a temporary variable `n` so the original value `x`
   remains unchanged for the final comparison.  
3. **Iteratively extract the last digit** of `n` (`n % 10`), append it to the
   growing reversed number `rev` (`rev = rev * 10 + digit`), and shrink `n`
   (`n /= 10`). This loop runs until all digits are consumed.  
4. **Compare** the constructed `rev` with the original `x`. Equality means the
   digit sequence reads the same forward and backward.  
5. **Return** the Boolean result.

### Detailed Code Analysis  
- **Lines 4‑6** perform the early exit for negative inputs, guaranteeing the
  algorithm only processes non‑negative numbers.  
- **Lines 8‑14** form the core reversal loop. `n` holds the mutable copy of the
  input, while `rev` accumulates the reversed digits. Multiplying `rev` by 10
  shifts existing digits left, making room for the new least‑significant digit
  extracted from `n`.  
- **Line 16** carries out the final equality check. Because `x` is unchanged,
  this single comparison determines palindrome status.  
- The surrounding braces (`else` block) simply scope the reversal logic;
  they have no functional impact beyond grouping.

### Code
```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        } else {
            int n = x;
            int rev = 0;
            while (n > 0) {
                int a = n % 10;
                rev = rev * 10 + a;
                n /= 10;
            }
            return rev == x;
        }
    }
}
```

### Complexity  
- **Time:** O(d) where *d* is the number of digits in `x`. Each digit is visited once in the while‑loop.  
- **Space:** O(1) – only a few integer variables are used regardless of input size.  



## 🕵️‍♂️ Follow-up Questions (Optional)  
1. **Can you avoid integer overflow when reversing?**  
   *Yes.* Instead of building the full reversed integer, reverse only half of the digits and compare the two halves, or check for overflow before each multiplication (`if (rev > Integer.MAX_VALUE/10) …`).  

2. **How would you solve it without converting the integer to a string?**  
   *The presented solution already avoids strings; an alternative is the half‑reversal technique, which stops when the reversed half becomes greater than or equal to the remaining original half.*