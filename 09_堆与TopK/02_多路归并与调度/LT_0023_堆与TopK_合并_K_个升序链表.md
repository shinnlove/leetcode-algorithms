# LT_0023_堆与TopK_合并_K_个升序链表

[Java（3 解）](<LT0023MergeKSortedLists.java>) · [Python（3 解）](<lt0023_merge_k_sorted_lists.py>) · [C++（3 解）](<LT0023MergeKSortedLists.cpp>)

全局 **#0028 / 2000** · **82.50 分** · 困难 · 09_堆与TopK / 02_多路归并与调度

中国站 23 · 美国站 23 · Merge k Sorted Lists · 链表、分治、堆（优先队列）、归并排序、锦标赛排序

## 题意与边界

给你一个链表数组，每个链表都已经按升序排列。 

 请你将所有链表合并到一个升序链表中，返回合并后的链表。

k == lists.length 
 0 <= k <= 10^4 
 0 <= lists[i].length <= 500 
 -10^4 <= lists[i][j] <= 10^4 
 lists[i] 按 升序 排列 
 lists[i].length 的总和不超过 10^4

输入 `[[[1,4,5],[1,3,4],[2,6]]]` → `[1,1,2,3,4,4,5,6]`

输入 `[[]]` → `[]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 是所有链表节点数目的总和，而 k 是题目给定的链表数目。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间: O(n * k) 空间: O(1) |
| Java 3 · Python 3 · C++ 3 | 逐条顺序归并 | 时间: O(n * k) 空间: O(1) |

### 优先队列（小根堆）

若将 $k$ 条链表依次两两合并，总节点 $n ≤ 10^4$ 时最坏时间 $O(nk)$。在 $k ≤ 10^4$ 的范围下无法通过。全部取出排序再建表虽为 $O(n log n)$，却没有利用每条链表已经有序这一条件。
任意时刻，下一步该接到答案上的节点只可能是各链表当前的头。若每次线性扫描这 $k$ 个候选，乘上 $n$ 个节点便回到 $O(nk)$。
因此用小根堆维护至多 $k$ 个候选头：每次取出最小者接到结果尾部，再把它的后继（若存在）入堆。每个节点进出堆各一次，时间 $O(n log k)$。

我们可以创建一个小根堆来 $pq$ 维护所有链表的头节点，每次从小根堆中取出值最小的节点，添加到结果链表的末尾，然后将该节点的下一个节点加入堆中，重复上述步骤直到堆为空。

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

### 逐项维护状态

We repeatedly pick the smallest head node among all the lists and attach it to our result list.
At every step:

- Look at the first node of each non-empty list.
- Choose the one with the smallest value.
- Move that list's pointer forward.
- Append the chosen node to our merged list.

This is similar to merging `k` sorted arrays by always picking the smallest available element.

### 逐条顺序归并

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

## 手写时容易漏掉

- 推广到 K 路，堆或分治控制比较次数。

## 三语源码与本地验证

Java 类 `LT0023MergeKSortedLists`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `mergeKLists`。每种语言的编号与上表一致。

`python3 run.py --id 23 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [21 合并两个有序链表](<../../08_链表/02_合并与排序/LT_0021_链表_合并两个有序链表.md>) | 从两条升序链表中取较小头，复用节点 |
| [148 排序链表](<../../08_链表/02_合并与排序/LT_0148_链表_排序链表.md>) | 链表归并排序，重点是切断与合并 |
| [373 查找和最小的 K 对数字](<LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [355 设计推特](<LT_0355_堆与TopK_设计推特.md>) | 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10 |
| [2 两数相加](<../../08_链表/02_合并与排序/LT_0002_链表_两数相加.md>) | 低位在前逐位相加，处理最终进位 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/merge-k-sorted-lists/) · [美国站](https://leetcode.com/problems/merge-k-sorted-lists/) · [中文官方正文](https://leetcode.cn/problems/merge-k-sorted-lists/solutions/he-bing-kge-pai-xu-lian-biao-by-leetcode-solutio-2/)

官方正文列出 方法一：顺序合并、方法二：分治合并、方法三：使用优先队列合并。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0023.Merge%20k%20Sorted%20Lists/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-k-sorted-linked-lists.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、ByteDance。F 频率 34.25，B 覆盖 14.25，C 官方清单 17.0，T 迁移 15.0，E 学习成本 2.0。
