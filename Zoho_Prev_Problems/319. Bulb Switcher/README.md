<h2><a href="https://leetcode.com/problems/bulb-switcher">319. Bulb Switcher</a></h2>

<p>There are <code>n</code> bulbs that are initially off. You first turn on all the bulbs, then&nbsp;you turn off every second bulb.</p>

<p>On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the <code>i<sup>th</sup></code> round, you toggle every <code>i</code> bulb. For the <code>n<sup>th</sup></code> round, you only toggle the last bulb.</p>

<p>Return <em>the number of bulbs that are on after <code>n</code> rounds</em>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/11/05/bulb.jpg" style="width: 421px; height: 321px;">
<pre><strong>Input:</strong> n = 3
<strong>Output:</strong> 1
<strong>Explanation:</strong> At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off]. 
So you should return 1 because there is only one bulb is on.</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> n = 0
<strong>Output:</strong> 0
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> n = 1
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= n &lt;= 10<sup>9</sup></code></li>
</ul>


---

# 🛍️ Bulb-Switcher | Explained

## Approach 1: Math‑Square‑Root Shortcut
### Intuition
Each bulb toggles once for every divisor of its index. Only bulbs whose indices are perfect squares have an odd number of divisors, so they end up ON. Counting perfect squares ≤ n is exactly ⌊√n⌋, which can be obtained with a single square‑root call.

### Algorithm Visualized
```mermaid
A["Receive n"] --> B["Compute sqrt"] --> C["Cast to int"] --> D["Return result"]
```

### Approach
1. Receive the integer `n`, the number of bulbs.
2. Compute the square root of `n` using `Math.sqrt`.
3. Convert the floating‑point result to an integer, effectively taking the floor.
4. Return that integer as the count of bulbs that remain on.

### Detailed Code Analysis
- **Method signature (line 2)** – declares `bulbSwitch` that takes the total number of bulbs `n` and returns an `int`.
- **Core computation (line 3)** – `Math.sqrt(n)` yields the real‑valued square root of `n`. Wrapping it with `(int)` truncates the decimal part, which corresponds to the floor of √n. This directly gives the number of perfect squares ≤ n, i.e., the bulbs left on.
- **Return (implicit in line 3)** – the casted integer is returned immediately; no additional variables or loops are needed, making the solution both concise and optimal.

### Code
```java
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
```

### Complexity
- **Time:** **O(1)** – a single arithmetic operation regardless of `n`.
- **Space:** **O(1)** – only constant‑size primitives are used.

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **Why does casting to `int` correctly implement floor?**  
   In Java, casting a positive `double` to `int` truncates the fractional part, which is equivalent to `Math.floor` for non‑negative numbers.

2. **Can this approach handle the maximum input size (`n = 2^31‑1`)?**  
   Yes. `Math.sqrt` works with `double` values up to ~9 × 10^15 with sufficient precision, and casting the result to `int` yields the correct floor for any `int` input.