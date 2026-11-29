<h2><a href="https://leetcode.com/problems/matrix-diagonal-sum">1572. Matrix Diagonal Sum</a></h2>

<p>Given a&nbsp;square&nbsp;matrix&nbsp;<code>mat</code>, return the sum of the matrix diagonals.</p>

<p>Only include the sum of all the elements on the primary diagonal and all the elements on the secondary diagonal that are not part of the primary diagonal.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2020/08/14/sample_1911.png" style="width: 336px; height: 174px;">
<pre><strong>Input:</strong> mat = [[<strong>1</strong>,2,<strong>3</strong>],
&nbsp;             [4,<strong>5</strong>,6],
&nbsp;             [<strong>7</strong>,8,<strong>9</strong>]]
<strong>Output:</strong> 25
<strong>Explanation: </strong>Diagonals sum: 1 + 5 + 9 + 3 + 7 = 25
Notice that element mat[1][1] = 5 is counted only once.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> mat = [[<strong>1</strong>,1,1,<strong>1</strong>],
&nbsp;             [1,<strong>1</strong>,<strong>1</strong>,1],
&nbsp;             [1,<strong>1</strong>,<strong>1</strong>,1],
&nbsp;             [<strong>1</strong>,1,1,<strong>1</strong>]]
<strong>Output:</strong> 8
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre><strong>Input:</strong> mat = [[<strong>5</strong>]]
<strong>Output:</strong> 5
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == mat.length == mat[i].length</code></li>
	<li><code>1 &lt;= n &lt;= 100</code></li>
	<li><code>1 &lt;= mat[i][j] &lt;= 100</code></li>
</ul>


---

# 🛍️ Matrix-Diagonal-Sum | Explained

## Approach 1: Direct Diagonal Traversal
### Intuition
Imagine walking from the top‑left corner of a square garden to the bottom‑right corner, picking a flower at each step (primary diagonal). At the same time, walk from the top‑right corner to the bottom‑left corner, picking a flower at each step (secondary diagonal). The sum of all picked flowers is the answer, but if the garden has an odd size, the centre flower is counted twice and must be removed once.

### Algorithm Visualized
```mermaid
A["Get matrix size"] --> B["Init sum"] --> C["Loop over indices"] --> D["Add both diagonals"] --> E["Fix double‑count"] --> F["Return sum"]
```

### Approach
1. Determine the dimension `n` of the square matrix.
2. Initialise an accumulator `ans` to zero.
3. For each index `i` from `0` to `n‑1`:
   * Add the element on the primary diagonal `mat[i][i]`.
   * Add the element on the secondary diagonal `mat[n‑1‑i][i]`.
4. If `n` is odd, the centre cell belongs to both diagonals; subtract it once.
5. Return the accumulated sum.

### Detailed Code Analysis
The solution first captures the matrix length (`n`) and prepares a running total (`ans`). The single `for` loop iterates exactly `n` times, handling both diagonals in constant work per iteration. Accessing `mat[i][i]` fetches the primary diagonal element, while `mat[n‑1‑i][i]` fetches the symmetric element on the secondary diagonal. This dual addition eliminates the need for two separate loops.

After the loop, the code checks whether the matrix size is odd. In that case the centre element (`mat[n/2][n/2]`) was added twice—once as part of each diagonal—so it is subtracted once to correct the total. Finally, the method returns the computed sum.

The implementation uses only primitive variables (`int n, ans, i`), keeping the memory footprint minimal.

### Code
```java
class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans += mat[i][i];                 // primary diagonal
            ans += mat[n - 1 - i][i];          // secondary diagonal
        }
        if (n % 2 != 0) {
            ans -= mat[n / 2][n / 2];         // remove double‑counted centre
        }
        return ans;
    }
}
```

### Complexity
- **Time:** `O(n)` – one pass over the `n` rows, constant work per iteration.  
- **Space:** `O(1)` – only a few integer variables regardless of matrix size.

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **Can you compute the sum without using a loop?**  
   *No.* The problem requires inspecting each diagonal element, and there are `2n` (or `2n‑1` for odd `n`) such elements, so a loop (or equivalent iteration) is inevitable.

2. **How would you adapt the solution for a non‑square matrix?**  
   The definition of “both diagonals” only makes sense for a square matrix. For a rectangular matrix you would need to define which cells belong to each diagonal, or return an error/handle it separately.