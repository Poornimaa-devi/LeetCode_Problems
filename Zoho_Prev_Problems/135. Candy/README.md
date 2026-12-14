<h2><a href="https://leetcode.com/problems/candy">135. Candy</a></h2>

<p>There are <code>n</code> children standing in a line.</p>

<p>Each child is assigned a rating value given in the integer array <code>ratings</code>.</p>

<p>You are giving candies to these children subjected to the following requirements:</p>

<ul>
	<li>Each child must have <strong>at least</strong> one candy.</li>
	<li>Children with a <strong>higher</strong> rating get more candies than their neighbors.</li>
</ul>

<p>Return the <strong>minimum</strong> number of candies you need to have to distribute the candies to the children.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> ratings = [1,0,2]
<strong>Output:</strong> 5
<strong>Explanation:</strong> You can allocate to the first, second and third child with 2, 1, 2 candies respectively.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> ratings = [1,2,2]
<strong>Output:</strong> 4
<strong>Explanation:</strong> You can allocate to the first, second and third child with 1, 2, 1 candies respectively.
The third child gets 1 candy because it satisfies the above two conditions.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= n == ratings.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>0 &lt;= ratings[i] &lt;= 5 * 10<sup>4</sup></code></li>
</ul>


---

# 🛍️ Candy | Explained

## Approach 1: Two‑Pass Greedy Scan  
### Intuition  
Think of each child as a hill that must get more candy than its lower neighbor. By walking left‑to‑right we satisfy the “greater than left” rule, then walking right‑to‑left we enforce the “greater than right” rule, keeping the larger of the two requirements. This guarantees the minimum candies while respecting both directions.

### Algorithm Visualized
```mermaid
A["Initialize candies"] --> B["Left‑to‑right pass"] --> C["Right‑to‑left pass"] --> D["Sum result"] --> E["Return total"]
```

### Approach  
1. **Initialize** an array `candy` with 1 for every child (each must receive at least one).  
2. **Left‑to‑right pass**: for each child `i` (starting at 1), if `ratings[i] > ratings[i‑1]` set `candy[i] = candy[i‑1] + 1`. This ensures every child that is higher than its left neighbor gets more candy.  
3. **Right‑to‑left pass**: for each child `i` (starting at `n‑2` down to 0), if `ratings[i] > ratings[i+1]` update `candy[i]` to the maximum of its current value and `candy[i+1] + 1`. This step fixes any violations of the “greater than right” rule while preserving the left‑side requirement.  
4. **Aggregate** the total candies by summing the `candy` array and return the sum.

### Detailed Code Analysis  
- **Lines 3‑6** compute `n`, set the accumulator `total`, allocate the `candy` array, and fill it with 1s, establishing the baseline requirement.  
- **Lines 7‑11** constitute the first (left‑to‑right) scan. Only when a child’s rating exceeds the previous child’s rating do we increase its candy count to one more than the left neighbor, propagating increasing sequences forward.  
- **Lines 12‑16** are the second (right‑to‑left) scan. If a child’s rating is higher than the child to its right, we may need to raise its candy count. Using `Math.max` guarantees we never lower a value already set by the first pass, thus satisfying both directions simultaneously.  
- **Lines 18‑21** iterate through the `candy` array, accumulate the total, and return it as the minimal number of candies required.

### Code
```java
class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int total = 0;
        int[] candy = new int[n];
        Arrays.fill(candy, 1);

        // left‑to‑right
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candy[i] = candy[i - 1] + 1;
            }
        }

        // right‑to‑left
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candy[i] = Math.max(candy[i], candy[i + 1] + 1);
            }
        }

        // sum result
        for (int c : candy) {
            total += c;
        }
        return total;
    }
}
```

### Complexity  
- **Time:** O(n) – each of the three loops traverses the `ratings` array once.  
- **Space:** O(n) – the extra `candy` array stores one integer per child.  

## 🕵️‍♂️ Follow‑up Questions (Optional)  
1. **Can we achieve O(1) extra space?**  
   Yes. By using the rating array itself (or two counters) to store temporary counts and a single pass to accumulate the answer, we can reduce auxiliary space to O(1) while still maintaining linear time.  

2. **How would you handle ties (equal ratings)?**  
   The algorithm already treats equal ratings as no constraint; children with equal ratings receive the minimum of 1 candy unless increased by a neighbor’s requirement, which satisfies the problem’s “only strictly greater” rule.