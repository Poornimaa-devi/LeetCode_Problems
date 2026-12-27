<h2><a href="https://leetcode.com/problems/traffic-signal-color">3894. Traffic Signal Color</a></h2>

<p>You are given an integer <code>timer</code> representing the remaining time (in seconds) on a traffic signal.</p>

<p>The signal follows these rules:</p>

<ul>
	<li>If <code>timer == 0</code>, the signal is <code>"Green"</code></li>
	<li>If <code>timer == 30</code>, the signal is <code>"Orange"</code></li>
	<li>If <code>30 &lt; timer &lt;= 90</code>, the signal is <code>"Red"</code></li>
</ul>

<p>Return the current state of the signal. If none of the above conditions are met, return <code>"Invalid"</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">timer = 60</span></p>

<p><strong>Output:</strong> <span class="example-io">"Red"</span></p>

<p><strong>Explanation:</strong></p>

<p>Since <code>timer = 60</code>, and <code>30 &lt; timer &lt;= 90</code>, the answer is <code>"Red"</code>.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">timer = 5</span></p>

<p><strong>Output:</strong> <span class="example-io">"Invalid"</span></p>

<p><strong>Explanation:</strong></p>

<p>Since <code>timer = 5</code>, it does not satisfy any of the given conditions, the answer is <code>"Invalid"</code>.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= timer &lt;= 1000</code></li>
</ul>


---

# 🛍️ Traffic-Signal-Color | Explained

## Approach 1: Simple Conditional Mapping
### Intuition
Think of a traffic light that changes color at fixed times: green at the start, orange exactly at 30 seconds, red for the interval (30, 90], and any other value is invalid. By directly checking the timer against these boundaries we can instantly decide the color without any iteration or extra storage.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Start"] --> B["Timer is 0?"]
    B -->|yes| C["Return Green"]
    B -->|no| D["Timer is 30?"]
    D -->|yes| E["Return Orange"]
    D -->|no| F["Timer >30 and ≤90?"]
    F -->|yes| G["Return Red"]
    F -->|no| H["Return Invalid"]
```

### Approach
1. **Zero‑second check** – If the timer equals 0, the signal is green.
2. **Exact‑30‑second check** – If the timer equals 30, the signal turns orange.
3. **Red interval check** – If the timer lies strictly greater than 30 and at most 90, the signal is red.
4. **Fallback** – Any other timer value does not correspond to a valid state, so return “Invalid”.

All checks are performed sequentially; the first matching condition determines the output.

### Detailed Code Analysis
The method `trafficSignal` receives an integer `timer`. The first `if` clause (`timer == 0`) handles the special case where the light just turned green. Because this condition is mutually exclusive with the others, returning immediately avoids unnecessary work.

The second `else if` (`timer == 30`) captures the exact moment the light switches to orange. It is placed after the green check because the value 0 and 30 are distinct, and ordering ensures the more specific exact‑match cases are evaluated first.

The third `else if` (`timer > 30 && timer <= 90`) covers the entire red interval. The strict `>` on 30 prevents overlapping with the orange case, while the `<= 90` respects the problem’s upper bound.

Finally, the default `return Invalid` clause handles any timer outside the defined ranges (negative values, values greater than 90, etc.). This guarantees a deterministic return for every possible integer input.

### Code
```java
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) return "Green";
        else if (timer == 30) return "Orange";
        else if (timer > 30 && timer <= 90) return "Red";
        return "Invalid";
    }
}
```

### Complexity
- **Time:** O(1) – only a constant number of comparisons are performed regardless of input size.  
- **Space:** O(1) – no additional data structures are allocated; only a few primitive values are used.  