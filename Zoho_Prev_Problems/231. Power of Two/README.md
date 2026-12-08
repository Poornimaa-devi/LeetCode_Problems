<h2><a href="https://leetcode.com/problems/power-of-two">231. Power of Two</a></h2>

<p>Given an integer <code>n</code>, return <em><code>true</code> if it is a power of two. Otherwise, return <code>false</code></em>.</p>

<p>An integer <code>n</code> is a power of two, if there exists an integer <code>x</code> such that <code>n == 2<sup>x</sup></code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> n = 1
<strong>Output:</strong> true
<strong>Explanation: </strong>2<sup>0</sup> = 1
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> n = 16
<strong>Output:</strong> true
<strong>Explanation: </strong>2<sup>4</sup> = 16
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> n = 3
<strong>Output:</strong> false
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>-2<sup>31</sup> &lt;= n &lt;= 2<sup>31</sup> - 1</code></li>
</ul>

<p>&nbsp;</p>
<strong>Follow up:</strong> Could you solve it without loops/recursion?

---

# 🛍️ Power-of-Two | Explained

## Approach 1: Bit Manipulation
### Intuition
Think of a power‑of‑two number as a single `1` followed by only `0`s in binary (e.g., `1000`). Subtracting `1` flips that `1` to `0` and turns all lower bits to `1`. Performing a bitwise AND between the original number and one less than it clears the only set bit, leaving `0`. If the result is `0`, the original number had exactly one set bit ⇒ it was a power of two.

### Algorithm Visualized
```mermaid
flowchart TD
A["Check positive"] --> B["Subtract one"] --> C["Bitwise AND"] --> D["Zero check"] --> E["Return result"]
```

### Approach
1. Verify the input `n` is greater than 0 (negative numbers and zero cannot be powers of two).
2. Compute `n‑1` and apply the bitwise AND operator: `n & (n‑1)`.
3. If the AND result equals 0, `n` had a single `1` bit ⇒ return `true`; otherwise return `false`.

### Detailed Code Analysis
The method consists of a single return statement that combines the two logical checks.  
- The first condition `n > 0` filters out non‑positive inputs early, ensuring the bit‑wise trick works safely.  
- The expression `(n & (n - 1)) == 0` is the core of the bit‑manipulation trick: `n - 1` flips the lowest set bit of `n`; the AND operation clears that bit, yielding `0` only when `n` originally contained exactly one set bit.  
- The logical AND `&&` short‑circuits: if `n` is non‑positive, the second expression is never evaluated, avoiding unnecessary work.

Overall, the method is concise, constant‑time, and leverages low‑level CPU operations for maximum efficiency.

### Code
```java
class Solution {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
```

### Complexity
- **Time:** O(1) – a fixed number of primitive operations.  
- **Space:** O(1) – no additional data structures are allocated.

## 🕵️‍♂️ Follow-up Questions (Optional)
1. **Why does `n & (n‑1)` work only for positive numbers?**  
   For `n ≤ 0`, the binary representation includes sign bits (two's complement). The trick assumes a single leading `1` followed by zeros, which only holds for positive powers of two. Hence the `n > 0` guard is required.

2. **Can you solve it without bitwise operators?**  
   Yes—by repeatedly dividing `n` by 2 until it becomes 1 (checking remainder each step) or by using logarithms: `Math.log10(n) / Math.log10(2)` must be an integer. Both alternatives are slower (O(log n) time) and prone to floating‑point errors.