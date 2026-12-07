# LT_1424_堆与TopK_对角线遍历_II

[Java（3 解）](<LT1424DiagonalTraverseII.java>) · [Python（2 解）](<lt1424_diagonal_traverse_ii.py>) · [C++（3 解）](<LT1424DiagonalTraverseII.cpp>)

全局 **#0764 / 2000** · **34.41 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 1424 · 美国站 1424 · Diagonal Traverse II · 数组、排序、堆（优先队列）

## 题意与边界

给你一个列表 nums ，里面每一个元素都是一个整数列表。请你依照下面各图的规则，按顺序返回 nums 中对角线上的整数。

1 <= nums.length <= 10^5 
 1 <= nums[i].length <= 10^5 
 1 <= nums[i][j] <= 10^9 
 nums 中最多有 10^5 个数字。

输入 `[[[1,2,3],[4,5,6],[7,8,9]]]` → `[1,4,2,7,5,3,8,6,9]`

输入 `[[[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]]` → `[1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 中元素的个数。 |
| Java 2 | 队列 | 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。 |
| Java 3 | 哈希表 | 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。 |
| Python 2 · C++ 2 | 广度优先搜索 | 时间 O(m * n)，空间 O(m) |
| C++ 3 | 位运算 | 时间 O(m * n)，空间 O(m * n) |

### 排序

矩阵行长度不一，总元素达 $10^5$，按对角线模拟指针容易越界。同一对角线上 $i+j$ 相同，对角线按 $i+j$ 递增，同一条内按 $j$ 递增（即从上到下、从右到左的遍历顺序）。
把每个值做成三元组 $(i+j,j,v)$ 排序后取出第三维，即可得到题目要求的顺序。

我们观察到：

- 每一条对角线上的 $i + j$ 的值都是相同的；
- 下一条对角线的 $i + j$ 的值比前一条对角线的大；
- 在同一条对角线中的 $i + j$ 是相同的，而 $j$ 值是从小到大递增。

因此，我们将所有数字以 $(i, j, nums[i][j])$ 的形式存进 $arr$，然后按照前两项排序。最后返回 $arr$ 所有元素下标为 $2$ 的值组成的数组即可。

```python
class Solution:
    def findDiagonalOrder(self, nums: list[list[int]]) -> list[int]:
        arr = []
        for i, row in enumerate(nums):
            for j, v in enumerate(row):
                arr.append((i + j, j, v))
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr.sort()
        return [v[2] for v in arr]
```

### 队列

用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 哈希表

完整实现位于本题的 Java 文件。返回处 `return list.stream().mapToInt(Integer -> Integer).toArray()` 给出了这一版最终取值的位置。

### 广度优先搜索

用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 位运算

完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。

## 手写时容易漏掉

- 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序。

## 三语源码与本地验证

Java 类 `LT1424DiagonalTraverseII`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `findDiagonalOrder`。每种语言的编号与上表一致。

`python3 run.py --id 1424 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [355 设计推特](<LT_0355_堆与TopK_设计推特.md>) | 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/diagonal-traverse-ii/) · [美国站](https://leetcode.com/problems/diagonal-traverse-ii/) · [中文官方正文](https://leetcode.com/problems/diagonal-traverse-ii/editorial/)

官方正文列出 Approach 1: Group Elements by the Sum of Row and Column Indices、Approach 2: Breadth First Search。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1424_diagonal_traverse_ii/Solution.java) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1424.java) · [C++2 / C++3 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/diagonal-traverse-ii.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 11.51，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。
