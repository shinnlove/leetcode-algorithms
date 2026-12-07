# LT_0659_堆与TopK_分割数组为连续子序列

[Java（3 解）](<LT0659SplitArrayIntoConsecutiveSubsequences.java>) · [Python（2 解）](<lt0659_split_array_into_consecutive_subsequences.py>) · [C++（2 解）](<LT0659SplitArrayIntoConsecutiveSubsequences.cpp>)

全局 **#1254 / 2000** · **25.53 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 659 · 美国站 659 · Split Array into Consecutive Subsequences · 贪心、数组、哈希表、堆（优先队列）

## 题意与边界

给你一个按 非递减顺序 排列的整数数组 nums 。 

 请你判断是否能在将 nums 分割成 一个或多个子序列 的同时满足下述 两个 条件： 

 
 
 
 每个子序列都是一个 连续递增序列 （即，每个整数 恰好 比前一个整数大 1 ）。 
 所有子序列的长度 至少 为 3 。 
 

 如果可以分割 nums 并满足上述条件，则返回 true ；否则，返回 false 。

给你一个按 非递减顺序 排列的整数数组 nums 。 

 请你判断是否能在将 nums 分割成 一个或多个子序列 的同时满足下述 两个 条件： 

 
 
 
 每个子序列都是一个 连续递增序列 （即，每个整数 恰好 比前一个整数大 1 ）。 
 所有子序列的长度 至少 为 3 。

输入 `[[1,2,3,3,4,5]]` → `true`

输入 `[[1,2,3,3,4,4,5,5]]` → `true`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。 |
| Java 2 | 逐项维护状态 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Java 3 | 哈希表 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 2 · C++ 2 | 逐项维护状态 | 时间 O(n)，空间 O(1) |

### 哈希表 + 优先队列（小根堆）

要把数组拆成若干长度至少为 $3$ 的连续递增子序列。贪心「总是开新序列」可能让短序列无法延长。 哈希表把结尾为 $v$ 的各序列长度放进小根堆。当前值优先接到 $v-1$ 的最短序列上，否则新开长度为 $1$ 的序列。最后堆顶都不小于 $3$ 则可行。

```python
class Solution:
    def isPossible(self, nums: list[int]) -> bool:
        d = defaultdict(list)
        for v in nums:
            if h := d[v - 1]:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappush(d[v], heappop(h) + 1)
            else:
                heappush(d[v], 1)
        return all(not v or v and v[0] > 2 for v in d.values())
```

### 逐项维护状态

完整实现位于本题的 Java 文件。返回处 `return true` 给出了这一版最终取值的位置。

### 哈希表

与首解相比，省去优先队列、显式栈。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

### 逐项维护状态

完整实现位于本题的 Python 文件。返回处 `return cnt1 == 0 and cnt2 == 0` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT0659SplitArrayIntoConsecutiveSubsequences`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `isPossible`。每种语言的编号与上表一致。

`python3 run.py --id 659 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 题面列出的相似题。对照「前 K 个高频元素」的哈希表 + 优先队列（小根堆），观察输入条件与返回值的变化。 |
| [1296 划分数组为连续数字的集合](<../../01_数组与哈希/01_查找与计数/LT_1296_数组与哈希_划分数组为连续数字的集合.md>) | 题面列出的相似题。对照「划分数组为连续数字的集合」的哈希表 + 排序，观察输入条件与返回值的变化。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的哈希表 + 优先队列（小根堆）各自维护什么状态。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的哈希表 + 优先队列（小根堆）各自维护什么状态。 |
| [2099 找到和最大的长度为 K 的子序列](<LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 同一专题。比较「找到和最大的长度为 K 的子序列」的排序与本题的哈希表 + 优先队列（小根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/split-array-into-consecutive-subsequences/) · [美国站](https://leetcode.com/problems/split-array-into-consecutive-subsequences/) · [中文官方正文](https://leetcode.cn/problems/split-array-into-consecutive-subsequences/solutions/fen-ge-shu-zu-wei-lian-xu-zi-xu-lie-by-l-lbs5/)

官方正文列出 方法一：哈希表 + 最小堆、方法二：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0659_split_array_into_consecutive_subsequences/Solution.java) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_659.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-array-into-consecutive-subsequences.cpp)

公司样本命中 Google、Amazon。F 频率 5.93，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。
