# LT_3462_堆与TopK_提取至多_K_个元素的最大总和

[Java（3 解）](<LT3462MaximumSumWithAtMostKElements.java>) · [Python（2 解）](<lt3462_maximum_sum_with_at_most_k_elements.py>) · [C++（2 解）](<LT3462MaximumSumWithAtMostKElements.cpp>)

全局 **#1464 / 2000** · **22.76 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3462 · 美国站 3462 · Maximum Sum With at Most K Elements · 贪心、数组、矩阵、排序、堆（优先队列）

## 题意与边界

给你一个大小为 n x m 的二维矩阵 grid ，以及一个长度为 n 的整数数组 limits ，和一个整数 k 。你的目标是从矩阵 grid 中提取出 至多 k 个元素，并计算这些元素的最大总和，提取时需满足以下限制 ： 

 
 
 从 grid 的第 i 行提取的元素数量不超过 limits[i] 。 
 
 

 返回最大总和。

给你一个大小为 n x m 的二维矩阵 grid ，以及一个长度为 n 的整数数组 limits ，和一个整数 k 。你的目标是从矩阵 grid 中提取出 至多 k 个元素，并计算这些元素的最大总和，提取时需满足以下限制 ： 

 
 
 从 grid 的第 i 行提取的元素数量不超过 limits[i] 。

输入 `[[[1,2],[3,4]],[1,2],2]` → `7`

输入 `[[[5,3,7],[8,2,6]],[2,2],3]` → `21`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(nm(log m + log k))，空间复杂度 O(k)。其中 n 和 m 分别为矩阵 grid 的行数和列数。 |
| Java 2 | 动态规划、排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Java 3 | 堆、排序 | 时间 O(nmlog nm)，空间 O(k) |
| Python 2 · C++ 2 | 贪心, 快速选择 | 时间 O(n * m)，空间 O(1) |

### 贪心 + 优先队列（小根堆）

每行至多取 $limits[i]$ 个，总共至多 $k$ 个，求和最大。应优先取全局最大的合法格子。 先在行内排序，只保留该行最大的 $limit$ 个，再在这些候选里选 $k$ 个最大。 小根堆维持当前选中的 $k$ 个数：行内从大到小入堆，堆超过 $k$ 就弹出最小值。堆内之和即答案。

```python
class Solution:
    def maxSum(self, grid: list[list[int]], limits: list[int], k: int) -> int:
        pq = []
        for nums, limit in zip(grid, limits):
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            nums.sort()
            for _ in range(limit):
                heappush(pq, nums.pop())
                if len(pq) > k:
                    # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    heappop(pq)
        return sum(pq)
```

### 动态规划、排序

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

### 堆、排序

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 贪心, 快速选择

完整实现位于本题的 Python 文件。返回处 `return sum(candidates[i] for i in range(k))` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT3462MaximumSumWithAtMostKElements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maxSum`。每种语言的编号与上表一致。

`python3 run.py --id 3462 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 同一专题。比较「矩阵中战斗力最弱的 K 行」的题解实现与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [1738 找出第 K 大的异或坐标值](<LT_1738_堆与TopK_找出第_K_大的异或坐标值.md>) | 同一专题。比较「找出第 K 大的异或坐标值」的二维前缀异或 + 排序或快速选择与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/maximum-sum-with-at-most-k-elements/) · [美国站](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/) · [官方正文未核实](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3462_maximum_sum_with_at_most_k_elements/Solution.java) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3462.%20Maximum%20Sum%20With%20at%20Most%20K%20Elements) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-with-at-most-k-elements.cpp)

公司样本命中 Amazon。F 频率 6.46，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。
