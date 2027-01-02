<h2><a href="https://leetcode.com/problems/second-largest-digit-in-a-string">1796. Second Largest Digit in a String</a></h2>

<p>Given an alphanumeric string <code>s</code>, return <em>the <strong>second largest</strong> numerical digit that appears in </em><code>s</code><em>, or </em><code>-1</code><em> if it does not exist</em>.</p>

<p>An <strong>alphanumeric</strong><strong> </strong>string is a string consisting of lowercase English letters and digits.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> s = "dfa12321afd"
<strong>Output:</strong> 2
<strong>Explanation:</strong> The digits that appear in s are [1, 2, 3]. The second largest digit is 2.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> s = "abc1111"
<strong>Output:</strong> -1
<strong>Explanation:</strong> The digits that appear in s are [1]. There is no second largest digit. 
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length &lt;= 500</code></li>
	<li><code>s</code> consists of only lowercase English letters and digits.</li>
</ul>


---

# 🛍️ Second-Largest-Digit-in-a-String | Explained

## Approach 1: Single‑Pass Max Tracking
### Intuition
Imagine scanning a list of numbers while keeping two hands: one holds the biggest digit seen so far, the other holds the second biggest. As each digit appears, you compare it to the values in your hands and adjust accordingly. This guarantees that after one linear pass you know the top two distinct digits without storing anything else.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Iterate characters"] --> B["Is digit?"] --> C["Update max & secmax"] --> D["Continue loop"] --> E["Return secmax"]
```

### Approach
1. Initialise `max` and `secmax` to sentinel value `-1`.
2. Iterate over every character of the input string.
3. When a character is a digit (`'0'`‑`'9'`), convert it to its integer value.
4. If the digit exceeds the current `max`, shift `max` down to `secmax` and store the new digit as `max`.
5. Otherwise, if the digit is between `max` and `secmax`, replace `secmax` with it.
6. After processing the whole string, `secmax` holds the second‑largest distinct digit, or `-1` if none exists.

### Detailed Code Analysis
- **Initialization (lines 3‑4):** The variables `max` and `secmax` start at `-1` to denote “not found”. This sentinel works because valid digits are `0‑9`, all larger than `-1`.
- **Scanning loop (lines 5‑14):** The `for‑each` loop converts the string to a character array and examines each character. The `if` guard on line 6 filters out non‑digit characters, ensuring only numeric characters influence the state.
- **Digit handling (lines 7‑13):** After extracting the numeric value `d`, the code first checks `d > max`. If true, the previous `max` becomes the new `secmax` (line 9) and `d` becomes the new `max` (line 10). The `else if` branch captures the case where `d` is smaller than `max` but larger than the current `secmax`, updating `secmax` (line 12). This guarantees `max` and `secmax` stay distinct.
- **Result (line 16):** The method returns `secmax`. If no second distinct digit was discovered, the sentinel `-1` propagates as required by the problem statement.

### Code
```java
class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secmax = -1;
        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                int d = ch - '0';
                if (d > max) {
                    secmax = max;
                    max = d;
                } else if (d < max && d > secmax) {
                    secmax = d;
                }
            }
        }
        return secmax;
    }
}
```

### Complexity
- **Time:** O(n) – each character is examined once, where *n* is the length of the input string.
- **Space:** O(1) – only a constant number of integer variables are used regardless of input size.