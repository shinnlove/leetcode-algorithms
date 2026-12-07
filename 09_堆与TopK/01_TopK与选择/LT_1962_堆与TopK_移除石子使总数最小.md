# LT_1962_堆与TopK_移除石子使总数最小

[Java（2 解）](<LT1962RemoveStonesToMinimizeTheTotal.java>) · [Python（1 解）](<lt1962_remove_stones_to_minimize_the_total.py>) · [C++（2 解）](<LT1962RemoveStonesToMinimizeTheTotal.cpp>)

全局 **#1563 / 2000** · **21.81 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 1962 · 美国站 1962 · Remove Stones to Minimize the Total · 贪心、数组、堆（优先队列）

## 题意与边界

给你一个整数数组 piles ，数组 下标从 0 开始 ，其中 piles[i] 表示第 i 堆石子中的石子数量。另给你一个整数 k ，请你执行下述操作 恰好 k 次： 

 
 选出任一石子堆 piles[i] ，并从中 移除 floor(piles[i] / 2) 颗石子。 
 

 注意： 你可以对 同一堆 石子多次执行此操作。 

 返回执行 k 次操作后，剩下石子的 最小 总数。 

 floor(x) 为 小于 或 等于 x 的 最大 整数。（即，对 x 向下取整）。

1 <= piles.length <= 10^(5) 
 1 <= piles[i] <= 10^(4) 
 1 <= k <= 10^(5)

输入 `[[5,4,9],2]` → `12`

输入 `[[4,3,6,7],3]` → `12`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 piles 的长度。 |
| Java 2 | 堆 | 时间 O(klog n)，空间 O(n) |
| C++ 2 | 堆 | 时间 O(n + klogn)，空间 O(1) |

### 贪心 + 优先队列（大根堆）

每次把某一堆减半向下取整，要让剩余总和最小，应总是操作当前最大堆。 $k$ 次选择用大根堆维护。 堆内存堆石数的相反数，每次把堆顶替换为减半后的值。 $k$ 次后求和取负。

```python
class Solution:
    def minStoneSum(self, piles: list[int], k: int) -> int:
        pq = [-x for x in piles]
        heapify(pq)
        for _ in range(k):
            heapreplace(pq, pq[0] // 2)
        return -sum(pq)
```

### 堆

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 堆

完整实现位于本题的 C++ 文件。返回处 `return accumulate(cbegin(piles), cend(piles), 0)` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT1962RemoveStonesToMinimizeTheTotal`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minStoneSum`。每种语言的编号与上表一致。

`python3 run.py --id 1962 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2558 从数量最多的堆取走礼物](<../05_优先队列模拟/LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 题面列出的相似题。对照「从数量最多的堆取走礼物」的优先队列（大根堆），观察输入条件与返回值的变化。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [871 最低加油次数](<LT_0871_堆与TopK_最低加油次数.md>) | 同一专题。比较「最低加油次数」的贪心 + 优先队列（大根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/remove-stones-to-minimize-the-total/) · [美国站](https://leetcode.com/problems/remove-stones-to-minimize-the-total/) · [中文官方正文](https://leetcode.cn/problems/remove-stones-to-minimize-the-total/solutions/yi-chu-shi-zi-shi-zong-shu-zui-xiao-by-l-9lsg/)

官方正文列出 方法一：贪心 + 优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1962.%20Remove%20Stones%20to%20Minimize%20the%20Total) · [C++2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/remove-stones-to-minimize-the-total.cpp)

公司样本命中 Google、Amazon。F 频率 2.21，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。
