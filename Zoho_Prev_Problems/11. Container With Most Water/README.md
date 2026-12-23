<h2><a href="https://leetcode.com/problems/container-with-most-water">11. Container With Most Water</a></h2>

<p>You are given an integer array <code>height</code> of length <code>n</code>. There are <code>n</code> vertical lines drawn such that the two endpoints of the <code>i<sup>th</sup></code> line are <code>(i, 0)</code> and <code>(i, height[i])</code>.</p>

<p>Find two lines that together with the x-axis form a container, such that the container contains the most water.</p>

<p>Return <em>the maximum amount of water a container can store</em>.</p>

<p><strong>Notice</strong> that you may not slant the container.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>
<img alt="" src="https://s3-lc-upload.s3.amazonaws.com/uploads/2018/07/17/question_11.jpg" style="width: 600px; height: 287px;">
<pre><strong>Input:</strong> height = [1,8,6,2,5,4,8,3,7]
<strong>Output:</strong> 49
<strong>Explanation:</strong> The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> height = [1,1]
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == height.length</code></li>
	<li><code>2 &lt;= n &lt;= 10<sup>5</sup></code></li>
	<li><code>0 &lt;= height[i] &lt;= 10<sup>4</sup></code></li>
</ul>


---

# 🛍️ Container-With-Most-Water | Explained

## Approach 1: Two‑Pointer Greedy Scan
### Intuition
Imagine the array as a row of vertical walls forming a container. The water held is limited by the shorter wall and the distance between the walls. By starting with the widest possible container (the two ends) and always discarding the shorter side, we guarantee we never miss a better solution because any container that uses the shorter wall cannot be larger than the current width multiplied by a taller wall on the opposite side.

### Algorithm Visualized
```mermaid
graph TD
    A["Initialize pointers"] --> B["Compute area"]
    B --> C["Update max"]
    C --> D["Move shorter pointer"]
    D --> E["Pointers cross?"]
    E -->|No| A
    E -->|Yes| F["Return result"]
```

### Approach
1. **Initialize** two indices, `left` at the start and `right` at the end of the height array, and a variable `maxarea` to track the best container seen so far.  
2. While the two pointers have not met, compute the current container:
   * The **height** is the smaller of the two walls (`min(height[left], height[right])`).
   * The **width** is the distance between the pointers (`right - left`).
   * Multiply to obtain the **area**.
3. Update `maxarea` if this area exceeds the previous best.
4. Move the pointer that points to the shorter wall inward, because only a taller wall could potentially increase the area while the width shrinks.
5. Repeat until the pointers converge; the stored `maxarea` is the answer.

### Detailed Code Analysis
The solution groups the logic into three logical blocks:

* **Setup (lines 3‑5):** `left` and `right` are positioned at the extremes of the array, and `maxarea` starts at zero. This prepares the greedy scan.
* **Main Loop (lines 6‑16):** The `while` condition (`left < right`) guarantees that each pair of walls is examined only once. Inside, the minimum height (`minheight`) and the current width (`width`) are derived, and their product (`area`) is compared with `maxarea`. The crucial decision point (`if (height[left] < height[right])`) decides which pointer to move, ensuring we discard the limiting wall.
* **Result (line 17):** After the loop, `maxarea` holds the maximum possible water container and is returned.

By always advancing the smaller side, the algorithm eliminates all combinations that could never beat the current best, achieving linear time.

### Code
```java
class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxarea = 0;
        while (left < right) {
            int minheight = Math.min(height[left], height[right]);
            int width = right - left;
            int area = width * minheight;
            maxarea = Math.max(area, maxarea);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxarea;
    }
}
```

### Complexity
- **Time:** O(n) – each index is moved at most once, so the loop runs linear in the number of bars.  
- **Space:** O(1) – only a few integer variables are used regardless of input size.

## 🕵️‍♂️ Follow‑up Questions (Optional)

1. **Can we prove the two‑pointer move is optimal?**  
   *Yes.* If `height[left] < height[right]`, any container using `height[left]` with a farther right wall would have the same or smaller height and a larger width, so moving `left` inward is the only way to possibly increase area.

2. **How would the solution change if the input were a linked list of heights?**  
   *We would lose O(1) random access, so the two‑pointer technique would require O(n) extra space to copy heights into an array, or we could use a deque to simulate two ends, still O(n) time but O(n) space.**