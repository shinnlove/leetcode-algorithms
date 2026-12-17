# LT_0023_堆与TopK_合并_K_个升序链表

[Java（3 解）](<java/LT0023MergeKSortedLists.java>) · [Python（3 解）](<python/lt0023_merge_k_sorted_lists.py>) · [C++（3 解）](<cpp/LT0023MergeKSortedLists.cpp>)

全局 **#0028 / 2000** · **82.50 分** · 困难 · 09_堆与TopK / 02_多路归并与调度

中国站 23 · 美国站 23 · Merge k Sorted Lists · 链表、分治、堆（优先队列）、归并排序、锦标赛排序

[中国站](https://leetcode.cn/problems/merge-k-sorted-lists/) · [美国站](https://leetcode.com/problems/merge-k-sorted-lists/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个链表数组，每个链表都已经按升序排列。

请你将所有链表合并到一个升序链表中，返回合并后的链表。

k == lists.length
0 <= k <= 10^4
0 <= lists[i].length <= 500
-10^4 <= lists[i][j] <= 10^4
lists[i] 按 升序 排列
lists[i].length 的总和不超过 10^4

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `lists = [[1,4,5],[1,3,4],[2,6]]` | `[1,1,2,3,4,4,5,6]` |
| 2 | `lists = []` | `[]` |

三条链表最初露出的值是 1、1、2。取走任一 1 后，只需补进同一条链表的下一个值，另一个 1 仍然最小。最终得到 [1,1,2,3,4,4,5,6]。

## 03 · 先想一个直接做法

每次扫描所有链表的当前头节点，将其中最小的节点接到结果尾部，并推进这条链表。

## 04 · 找到瓶颈

若共有 N 个节点和 k 条链，逐次扫描最多要做 O(Nk) 次比较。每轮只更新一条链的候选头节点，其他候选的大小关系可以复用。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

若将 $k$ 条链表依次两两合并，总节点 $n ≤ 10^4$ 时最坏时间 $O(nk)$。在 $k ≤ 10^4$ 的范围下无法通过。全部取出排序再建表虽为 $O(n log n)$，却没有利用每条链表已经有序这一条件。
任意时刻，下一步该接到答案上的节点只可能是各链表当前的头。若每次线性扫描这 $k$ 个候选，乘上 $n$ 个节点便回到 $O(nk)$。
因此用小根堆维护至多 $k$ 个候选头：每次取出最小者接到结果尾部，再把它的后继（若存在）入堆。每个节点进出堆各一次，时间 $O(n log k)$。

我们可以创建一个小根堆来 $pq$ 维护所有链表的头节点，每次从小根堆中取出值最小的节点，添加到结果链表的末尾，然后将该节点的下一个节点加入堆中，重复上述步骤直到堆为空。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `lists = [[1,4,5],[1,3,4],[2,6]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pq = [head for head in lists if head]` | `lists=[节点(1),节点(1),节点(2)]` | `pq=[节点(1),节点(1),节点(2)]` |
| `heapify(pq)` | `pq=[节点(1),节点(1),节点(2)]` | `pq=[节点(1),节点(1),节点(2)]` |
| `heappush(pq, node.next)` | `pq=[节点(1),节点(2)], node.next=3→4, node=1→3→4` | `pq=[节点(1),节点(2),节点(3)]` |
| `heappush(pq, node.next)` | `pq=[节点(2),节点(3)], node.next=4→5, node=1→4→5` | `pq=[节点(2),节点(3),节点(4)]` |
| `heappush(pq, node.next)` | `pq=[节点(3),节点(4)], node.next=6, node=2→6` | `pq=[节点(3),节点(4),节点(6)]` |
| `cur = cur.next` | `cur.next=3→4, cur=2→3→4` | `cur=3→4` |
| `cur.next = node` | `node=5` | `cur.next=5` |
| 返回 `dummy.next` | `lists=[节点(1),节点(1),节点(2)], dummy=0→1→1→2→3→4→…` | `1→1→2→3→4→4→…` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每条非空链只放一个候选进堆。它后面的值都不小于它，即使两个头节点的值一样，两者也都要保留。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

每个节点进出堆各一次，时间 $O(n log k)$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 比较各候选节点的值，让最小者先出队
2. 空链表能否提供首个候选？
3. 取出并移除当前最小节点
4. 只补入与出队节点同一条链上的下一个候选

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = /* TODO 1 · 比较各候选节点的值，让最小者先出队 */;
        for (ListNode head : lists) {
            if (/* TODO 2 · 空链表能否提供首个候选？ */) {
                pq.offer(head);
            }
        }
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        while (!pq.isEmpty()) {
            ListNode node = /* TODO 3 · 取出并移除当前最小节点 */;
            if (node.next != null) {
                /* TODO 4 · 只补入与出队节点同一条链上的下一个候选 */;
            }
            cur.next = /* TODO 5 · 把选中的节点接到结果链尾 */;
            cur = cur.next;
        }
        return dummy.next;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode head : lists) {
            if (head != null) {
                pq.offer(head);
            }
        }
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            if (node.next != null) {
                pq.offer(node.next);
            }
            cur.next = node;
            cur = cur.next;
        }
        return dummy.next;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0023MergeKSortedLists`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `mergeKLists`。各语言的实现编号见第 11 节。

`python3 run.py --id 23 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

```sh
python3 run.py --id 23 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 推广到 K 路，堆或分治控制比较次数。

每条非空链只放一个候选进堆。它后面的值都不小于它，即使两个头节点的值一样，两者也都要保留。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 是所有链表节点数目的总和，而 k 是题目给定的链表数目。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间: O(n * k) 空间: O(1) |
| Java 3 · Python 3 · C++ 3 | 逐条顺序归并 | 时间: O(n * k) 空间: O(1) |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **逐项维护状态**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def mergeKLists(self, lists: list[Optional[ListNode]]) -> Optional[ListNode]:
        setattr(ListNode, "__lt__", lambda a, b: a.val < b.val)
        pq = [head for head in lists if head]
        heapify(pq)
        dummy = cur = ListNode()
        while pq:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            node = heappop(pq)
            if node.next:
                heappush(pq, node.next)
            cur.next = node
            cur = cur.next
        return dummy.next
```

</details>

<details>
<summary>逐项维护状态</summary>

We repeatedly pick the smallest head node among all the lists and attach it to our result list.
At every step:

- Look at the first node of each non-empty list.
- Choose the one with the smallest value.
- Move that list's pointer forward.
- Append the chosen node to our merged list.

This is similar to merging `k` sorted arrays by always picking the smallest available element.

</details>

<details>
<summary>逐条顺序归并</summary>

Instead of merging all `k` lists at once, we can merge them one by one.

- First merge list `0` and list `1` → get a sorted list.
- Then merge that result with list `2`.
- Then merge that result with list `3`.
- Repeat until all lists are merged.

Each merge operation is just like the standard "merge two sorted linked lists" problem:

- Compare the heads.
- Attach the smaller one.
- Move that list's pointer forward.
- Continue until one list is empty, then attach the rest of the other list.

</details>

## 13 · 面试追问

**如果只有两条链表，仍需要堆吗？**

<details>
<summary>展开参考思路</summary>

只需直接比较两个头节点，每次取较小者，某一条用尽后接上另一条的剩余部分。这样只用常数个辅助指针。

</details>

## 14 · 英文回答

> I keep one node from each nonempty list in a min-heap. The smallest remaining value must be at one of these heads. After removing a head, I push its successor and append the removed node to the output.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [21 合并两个有序链表](<../../08_链表/02_合并与排序/LT_0021_链表_合并两个有序链表.md>) | 从两条升序链表中取较小头，复用节点 |
| [148 排序链表](<../../08_链表/02_合并与排序/LT_0148_链表_排序链表.md>) | 链表归并排序，重点是切断与合并 |
| [373 查找和最小的 K 对数字](<LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [355 设计推特](<LT_0355_堆与TopK_设计推特.md>) | 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10 |
| [2 两数相加](<../../08_链表/02_合并与排序/LT_0002_链表_两数相加.md>) | 低位在前逐位相加，处理最终进位 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/merge-k-sorted-lists/) · [美国站](https://leetcode.com/problems/merge-k-sorted-lists/) · [中文官方正文](https://leetcode.cn/problems/merge-k-sorted-lists/solutions/he-bing-kge-pai-xu-lian-biao-by-leetcode-solutio-2/)

官方正文列出 方法一：顺序合并、方法二：分治合并、方法三：使用优先队列合并。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0023.Merge%20k%20Sorted%20Lists/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-k-sorted-linked-lists.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、ByteDance。F 频率 34.25，B 覆盖 14.25，C 官方清单 17.0，T 迁移 15.0，E 学习成本 2.0。

</details>
