<h2><a href="https://leetcode.com/problems/intersection-of-two-linked-lists">160. Intersection of Two Linked Lists</a></h2>

<p>Given the heads of two singly linked-lists <code>headA</code> and <code>headB</code>, return <em>the node at which the two lists intersect</em>. If the two linked lists have no intersection at all, return <code>null</code>.</p>

<p>For example, the following two linked lists begin to intersect at node <code>c1</code>:</p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/03/05/160_statement.png" style="width: 500px; height: 162px;">
<p>The test cases are generated such that there are no cycles anywhere in the entire linked structure.</p>

<p><strong>Note</strong> that the linked lists must <strong>retain their original structure</strong> after the function returns.</p>

<p><strong>Custom Judge:</strong></p>

<p>The inputs to the <strong>judge</strong> are given as follows (your program is <strong>not</strong> given these inputs):</p>

<ul>
	<li><code>intersectVal</code> - The value of the node where the intersection occurs. This is <code>0</code> if there is no intersected node.</li>
	<li><code>listA</code> - The first linked list.</li>
	<li><code>listB</code> - The second linked list.</li>
	<li><code>skipA</code> - The number of nodes to skip ahead in <code>listA</code> (starting from the head) to get to the intersected node.</li>
	<li><code>skipB</code> - The number of nodes to skip ahead in <code>listB</code> (starting from the head) to get to the intersected node.</li>
</ul>

<p>The judge will then create the linked structure based on these inputs and pass the two heads, <code>headA</code> and <code>headB</code> to your program. If you correctly return the intersected node, then your solution will be <strong>accepted</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/03/05/160_example_1_1.png" style="width: 500px; height: 162px;">
<pre><strong>Input:</strong> intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3
<strong>Output:</strong> Intersected at '8'
<strong>Explanation:</strong> The intersected node's value is 8 (note that this must not be 0 if the two lists intersect).
From the head of A, it reads as [4,1,8,4,5]. From the head of B, it reads as [5,6,1,8,4,5]. There are 2 nodes before the intersected node in A; There are 3 nodes before the intersected node in B.
- Note that the intersected node's value is not 1 because the nodes with value 1 in A and B (2<sup>nd</sup> node in A and 3<sup>rd</sup> node in B) are different node references. In other words, they point to two different locations in memory, while the nodes with value 8 in A and B (3<sup>rd</sup> node in A and 4<sup>th</sup> node in B) point to the same location in memory.
</pre>

<p><strong class="example">Example 2:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/03/05/160_example_2.png" style="width: 500px; height: 194px;">
<pre><strong>Input:</strong> intersectVal = 2, listA = [1,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1
<strong>Output:</strong> Intersected at '2'
<strong>Explanation:</strong> The intersected node's value is 2 (note that this must not be 0 if the two lists intersect).
From the head of A, it reads as [1,9,1,2,4]. From the head of B, it reads as [3,2,4]. There are 3 nodes before the intersected node in A; There are 1 node before the intersected node in B.
</pre>

<p><strong class="example">Example 3:</strong></p>
<img alt="" src="https://assets.leetcode.com/uploads/2021/03/05/160_example_3.png" style="width: 300px; height: 189px;">
<pre><strong>Input:</strong> intersectVal = 0, listA = [2,6,4], listB = [1,5], skipA = 3, skipB = 2
<strong>Output:</strong> No intersection
<strong>Explanation:</strong> From the head of A, it reads as [2,6,4]. From the head of B, it reads as [1,5]. Since the two lists do not intersect, intersectVal must be 0, while skipA and skipB can be arbitrary values.
Explanation: The two lists do not intersect, so return null.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes of <code>listA</code> is in the <code>m</code>.</li>
	<li>The number of nodes of <code>listB</code> is in the <code>n</code>.</li>
	<li><code>1 &lt;= m, n &lt;= 3 * 10<sup>4</sup></code></li>
	<li><code>1 &lt;= Node.val &lt;= 10<sup>5</sup></code></li>
	<li><code>0 &lt;= skipA &lt;= m</code></li>
	<li><code>0 &lt;= skipB &lt;= n</code></li>
	<li><code>intersectVal</code> is <code>0</code> if <code>listA</code> and <code>listB</code> do not intersect.</li>
	<li><code>intersectVal == listA[skipA] == listB[skipB]</code> if <code>listA</code> and <code>listB</code> intersect.</li>
</ul>

<p>&nbsp;</p>
<strong>Follow up:</strong> Could you write a solution that runs in <code>O(m + n)</code> time and use only <code>O(1)</code> memory?

---

# 🛍️ Intersection-of-Two-Linked-Lists | Explained

## Approach 1: Two‑Pointer Swapping

### Intuition
Imagine two runners starting at the heads of two tracks that may have different lengths. When a runner reaches the end of its track, it instantly teleports to the start of the other track and keeps running. Because both runners travel the combined length of the two tracks, they will meet exactly at the first common node (the intersection) or finish together at `null` if there is none.

### Algorithm Visualized
```mermaid
flowchart TD
    A["Start"] --> B["Check null heads"]
    B --> C["Init pointers"]
    C --> D["Traverse until equal"]
    D --> E["Switch list when null"]
    E --> D
    D --> F["Return intersection"]
```

### Approach
1. **Edge check** – If either list is empty, there is no intersection.  
2. **Initialize** two pointers `a` and `b` at the heads of List A and List B.  
3. **Traverse** both pointers step‑by‑step. When a pointer reaches the end of its list, redirect it to the head of the opposite list.  
4. **Terminate** when the two pointers reference the same node. That node is either the intersection or `null` (both reached the end simultaneously).  
5. **Return** the meeting node.

The swapping guarantees that each pointer walks exactly `lenA + lenB` steps, aligning the remaining distances to the intersection for both pointers.

### Detailed Code Analysis
- **Lines 3‑4** perform the early‑exit guard: if either head is `null`, the method returns `null` immediately, handling the degenerate case.
- **Lines 5‑6** create two traversal pointers `a` and `b`, each starting at its respective list head. This isolates the original heads from being modified.
- **Lines 7‑10** constitute the core loop. The condition `a != b` continues until the pointers converge. Inside the loop, each pointer moves to its next node; if it becomes `null` (i.e., the end of its original list), it is reassigned to the head of the opposite list (`headB` for `a`, `headA` for `b`). This “swap” ensures both pointers traverse the combined length of the two lists.
- **Line 12** returns the node where `a` and `b` met. If the lists intersect, this is the intersection node; otherwise both pointers will be `null`, correctly indicating no intersection.

The logic is compact yet robust: it never requires explicit length calculation, extra memory, or modifying the input lists.

### Code
```java
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode a = headA;
        ListNode b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }

        return a;
    }
}
```

### Complexity
- **Time:** O(m + n) – each pointer traverses at most the sum of the two list lengths once.  
- **Space:** O(1) – only a constant number of pointers are used; no extra data structures.

## 🕵️‍♂️ Follow-up Questions (Optional)

1. **What if the lists are cyclic?**  
   The two‑pointer swap technique would loop indefinitely. Detect cycles first (e.g., Floyd’s algorithm) and handle them separately.

2. **Can we solve it without modifying pointers?**  
   Yes—by first measuring the lengths of both lists, advancing the longer list’s pointer by the length difference, then moving both pointers together until they meet. This also runs in O(m + n) time and O(1) space.