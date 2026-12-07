# LT_3097_滑动窗口_或值至少为_K_的最短子数组_II

[Java（3 解）](<LT3097ShortestSubarrayWithOrAtLeastKIi.java>) · [Python（3 解）](<lt3097_shortest_subarray_with_or_at_least_k_ii.py>) · [C++（3 解）](<LT3097ShortestSubarrayWithOrAtLeastKIi.cpp>)

全局 **#1586 / 2000** · **21.70 分** · 中等 · 03_滑动窗口 / 01_变长窗口

中国站 3097 · 美国站 3097 · Shortest Subarray With OR at Least K II · 位运算、数组、滑动窗口

## 题意与边界

给你一个 非负 整数数组 nums 和一个整数 k 。 

 如果一个数组中所有元素的按位或运算 OR 的值 至少 为 k ，那么我们称这个数组是 特别的 。 

 请你返回 nums 中 最短特别非空 子数组 的长度，如果特别子数组不存在，那么返回 -1 。

1 <= nums.length <= 2 * 10^(5) 
 0 <= nums[i] <= 10^( 9 ) 
 0 <= k <= 10^(9)

输入 `[[1,2,3],2]` → `1`

输入 `[[2,1,8],10]` → `3`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 双指针 + 计数 | 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 n 和 M 分别是数组的长度和数组中元素的最大值。 |
| Java 2 · Python 2 · C++ 2 | 哈希计数、位运算 | 时间 O(30n) = O(n)，空间 O(30) = O(1) |
| Java 3 · Python 3 · C++ 3 | LogTrick | 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)。由于 10^9<2^{30}，二进制数对应集合的大小不会超过 30，因此在或运算下，每个数字至多可以增大 30 次（从空集增大到有 30 个元素）。总体上看，二重循环的总循环次数等于每个数字可以增大的次数之和，即 O(nlog U)。 |

### 双指针 + 计数

题意与 I 相同，但 $n ≤ 2 × 10^5$，枚举子数组不再可行。 I 中「或值随右端单调、用位计数支持左端删除」的做法已是 $O(n log M)$，直接套用即可。 同一套双指针加 $32$ 位计数维护当前或值。

```python
class Solution:
    def minimumSubarrayLength(self, nums: list[int], k: int) -> int:
        n = len(nums)
        cnt = [0] * 32
        ans = n + 1
        s = i = 0
        for j, x in enumerate(nums):
            s |= x
            for h in range(32):
                if x >> h & 1:
                    cnt[h] += 1
            while s >= k and i <= j:
                ans = min(ans, j - i + 1)
                y = nums[i]
                for h in range(32):
                    if y >> h & 1:
                        cnt[h] -= 1
                        if cnt[h] == 0:
                            s ^= 1 << h
                i += 1
        return -1 if ans > n else ans
```

### 哈希计数、位运算

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

### LogTrick

本题和 3171. 找到按位或最接近 K 的子数组 思路是一样的，我的题解 详细解释了两个方法的原理。本文只留代码。

## 三语源码与本地验证

Java 类 `LT3097ShortestSubarrayWithOrAtLeastKIi`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `minimumSubarrayLength`。每种语言的编号与上表一致。

`python3 run.py --id 3097 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [325 和等于 k 的最长子数组长度](<../../13_前后缀与差分/02_前缀和与哈希/LT_0325_前后缀与差分_和等于_k_的最长子数组长度.md>) | 题面列出的相似题。对照「和等于 k 的最长子数组长度」的哈希表 + 前缀和，观察输入条件与返回值的变化。 |
| [862 和至少为 K 的最短子数组](<../../13_前后缀与差分/03_前后缀统计与区间和/LT_0862_前后缀与差分_和至少为_K_的最短子数组.md>) | 题面列出的相似题。对照「和至少为 K 的最短子数组」的前缀和 + 单调队列，观察输入条件与返回值的变化。 |
| [2411 按位或最大的最小子数组长度](<LT_2411_滑动窗口_按位或最大的最小子数组长度.md>) | 同一专题。比较「按位或最大的最小子数组长度」的逆序遍历与本题的双指针 + 计数各自维护什么状态。 |
| [2401 最长优雅子数组](<LT_2401_滑动窗口_最长优雅子数组.md>) | 同一专题。比较「最长优雅子数组」的双指针与本题的双指针 + 计数各自维护什么状态。 |
| [3191 使二进制数组全部等于 1 的最少操作次数 I](<LT_3191_滑动窗口_使二进制数组全部等于_1_的最少操作次数_I.md>) | 同一专题。比较「使二进制数组全部等于 1 的最少操作次数 I」的顺序遍历 + 模拟与本题的双指针 + 计数各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/shortest-subarray-with-or-at-least-k-ii/) · [美国站](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/) · [中文官方正文](https://leetcode.cn/problems/shortest-subarray-with-or-at-least-k-ii/solutions/huo-zhi-zhi-shao-wei-k-de-zui-duan-zi-sh-rzf8/)

官方正文列出 方法一：滑动窗口。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3097.Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3097.%20Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II) · [C++3 / Java3 / Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/127/c/README.md)

公司样本命中 Google、Meta。F 频率 5.10，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
