# LT_2940_高级查询数据结构_找到_Alice_和_Bob_可以相遇的建筑

[Java（3 解）](<LT2940FindBuildingWhereAliceAndBobCanMeet.java>) · [Python（3 解）](<lt2940_find_building_where_alice_and_bob_can_meet.py>) · [C++（3 解）](<LT2940FindBuildingWhereAliceAndBobCanMeet.cpp>)

全局 **#1156 / 2000** · **26.98 分** · 困难 · 22_高级查询数据结构 / 01_线段树与树状数组

中国站 2940 · 美国站 2940 · Find Building Where Alice and Bob Can Meet · 栈、树状数组、线段树、数组、二分查找、单调栈、堆（优先队列）

## 题意与边界

给你一个下标从 0 开始的正整数数组 heights ，其中 heights[i] 表示第 i 栋建筑的高度。 

 如果一个人在建筑 i ，且存在 i < j 的建筑 j 满足 heights[i] < heights[j] ，那么这个人可以移动到建筑 j 。 

 给你另外一个数组 queries ，其中 queries[i] = [a i , b i ] 。第 i 个查询中，Alice 在建筑 a i ，Bob 在建筑 b i 。 

 请你能返回一个数组 ans ，其中 ans[i] 是第 i 个查询中，Alice 和 Bob 可以相遇的 最左边的建筑 。如果对于查询 i ，Alice 和 Bob 不能相遇，令 ans[i] 为 -1 。

1 <= heights.length <= 5 * 10^(4) 
 1 <= heights[i] <= 10^(9) 
 1 <= queries.length <= 5 * 10^(4) 
 queries[i] = [a i , b i ] 
 0 <= a i , b i <= heights.length - 1

输入 `[[6,4,8,5,2,7],[[0,1],[0,3],[2,4],[3,4],[2,2]]]` → `[2,5,-1,5,2]`

输入 `[[5,3,8,2,6,1,4,6],[[0,7],[3,5],[5,2],[3,0],[1,6]]]` → `[7,6,-1,4,6]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 树状数组 | 时间复杂度 O((n + m) log n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别为 heights 和 queries 的长度。 |
| Java 2 · Python 2 · C++ 2 | 二分查找、排序、栈 | 时间 O(sort(q) + (q + n)log n)，空间 O(n + q) |
| Java 3 · Python 3 · C++ 3 | 离线+最小堆 | 时间复杂度：O(n + qlog q)，其中 n 为 heights 的长度，q 为 queries 的长度。 空间复杂度：O(n + q)。 |

### 树状数组

两人要走到某一栋 $j ≥ max(a,b)$ 且严格高于较矮者（若较矮者就在右侧且已更矮，则可直接在右侧会面）。在线对每个询问扫右侧不可行， $q$ 与 $n$ 均为 $5 × 10^4$。 将询问按右端点从大到小处理，指针 $j$ 把 $r$ 右侧的楼插入树状数组：下标为离散化后的「高度后缀」，值是最小下标。查询「高度大于 $heights[l]$ 的最小下标」即为会面楼。

```python
class BinaryIndexedTreeV1:
    __slots__ = ["n", "c"]

    def __init__(self, n: int):
        self.n = n
        self.c = [inf] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] = min(self.c[x], v)
            x += x & -x

    def query(self, x: int) -> int:
        mi = inf
        while x:
            mi = min(mi, self.c[x])
            x -= x & -x
        return -1 if mi == inf else mi


class Solution:
    def leftmostBuildingQueries(
        self, heights: list[int], queries: list[list[int]]
    ) -> list[int]:
        n, m = len(heights), len(queries)
        for i in range(m):
            queries[i] = [min(queries[i]), max(queries[i])]
        j = n - 1
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        s = sorted(set(heights))
        ans = [-1] * m
        tree = BinaryIndexedTreeV1(n)
        for i in sorted(range(m), key=lambda i: -queries[i][1]):
            l, r = queries[i]
            while j > r:
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                k = n - bisect_left(s, heights[j]) + 1
                tree.update(k, j)
                j -= 1
            if l == r or heights[l] < heights[r]:
                ans[i] = r
            else:
                k = n - bisect_left(s, heights[l])
                ans[i] = tree.query(k)
        return ans
```

### 二分查找、排序、栈

搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。

### 离线+最小堆

下文把 $a_i$ 和 $b_i$ 简称为 $a$ 和 $b$。

不妨设 $a ≤ b$。

首先遍历 $queries$。如果 $a = b$ 或者 $heights[a] <heights[b]$，那么 Alice 可以直接跳到 Bob 的位置，即 $ans[i] = b$。

否则 $heights[a] ≥ heights[b]$，我们可以在位置 $b$ 记录「左边有个 $heights[a]$，它属于第 $i$ 个询问」，把数对 $(heights[a],i)$ 加到列表 $qs[b]$ 中。

然后遍历 $heights$，同时用一个最小堆维护上面说的记录：遍历到 $heights[i]$ 时，把 $qs[i]$ 中的数对全部加入最小堆中。

在加到最小堆之前，我们可以回答堆中所有满足 $heights[a] < heights[i]$ 的询问，由于 $heights[b]≤ heights[a] < heights[i]$，所以该询问的答案是 $i$。

算法涉及到三个位置，假定 $a ≤ b$，按照从左到右的顺序，它们分别是：

1. $a$：回答询问时，用其高度 $heights[a]$ 和当前高度 $heights[i]$ 比大小，如果 $heights[a] < heights[i]$ 则找到答案。
2.

## 三语源码与本地验证

Java 类 `LT2940FindBuildingWhereAliceAndBobCanMeet`，包名 `com.shinnlove.springall.algorithm.leetcode.advanced_22.segment`。题目入口 `leftmostBuildingQueries`。每种语言的编号与上表一致。

`python3 run.py --id 2940 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1944 队列中可以看到的人数](<../../06_栈与队列/02_单调栈与队列/LT_1944_栈与队列_队列中可以看到的人数.md>) | 题面列出的相似题。对照「队列中可以看到的人数」的单调栈，观察输入条件与返回值的变化。 |
| [1642 可以到达的最远建筑](<../../09_堆与TopK/04_堆辅助贪心/LT_1642_堆与TopK_可以到达的最远建筑.md>) | 题面列出的相似题。对照「可以到达的最远建筑」的贪心 + 优先队列（小根堆），观察输入条件与返回值的变化。 |
| [218 天际线问题](<LT_0218_高级查询数据结构_天际线问题.md>) | 同一专题。比较「天际线问题」的Merge 排序与本题的树状数组各自维护什么状态。 |
| [3161 物块放置查询](<LT_3161_高级查询数据结构_物块放置查询.md>) | 同一专题。比较「物块放置查询」的树状数组 + 有序集合与本题的树状数组各自维护什么状态。 |
| [2426 满足不等式的数对数目](<LT_2426_高级查询数据结构_满足不等式的数对数目.md>) | 同一专题。比较「满足不等式的数对数目」的树状数组与本题的树状数组各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-building-where-alice-and-bob-can-meet/) · [美国站](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/) · [中文官方正文](https://leetcode.cn/problems/find-building-where-alice-and-bob-can-meet/solutions/zhao-dao-alice-he-bob-ke-yi-xiang-yu-de-x5i0t/)

官方正文列出 方法一：线段树、方法二：离线 + 二分单调栈。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2940.Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2940.%20Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet) · [C++3 / Java3 / Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/372/d/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 6.08，B 覆盖 9.90，C 官方清单 0，T 迁移 9，E 学习成本 2。
