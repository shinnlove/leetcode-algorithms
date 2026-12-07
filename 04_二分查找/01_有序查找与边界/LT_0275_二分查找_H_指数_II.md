# LT_0275_二分查找_H_指数_II

[Java（1 解）](<LT0275HIndexIi.java>) · [Python（1 解）](<lt0275_h_index_ii.py>) · [C++（1 解）](<LT0275HIndexIi.cpp>)

全局 **#1453 / 2000** · **22.88 分** · 中等 · 04_二分查找 / 01_有序查找与边界

中国站 275 · 美国站 275 · H-Index II · 数组、二分查找

## 题意与边界

给你一个整数数组 citations ，其中 citations[i] 表示研究者的第 i 篇论文被引用的次数， citations 已经按照 非降序排列 。计算并返回该研究者的 h 指数。 

 h 指数的定义 ：h 代表“高引用次数”（high citations），给定研究者至少发表了 h 篇论文，且每篇论文至少被引用了 h 次的最大的 h 值。 

 请你设计并实现对数时间复杂度的算法解决此问题。

n == citations.length 
 1 <= n <= 10^(5) 
 0 <= citations[i] <= 1000 
 citations 按 升序排列

输入 `[[0,1,3,5,6]]` → `3`

输入 `[[1,2,100]]` → `2`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 二分查找 | 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。 |

### 二分查找

数组已升序，上一题的排序可以省去。 $citations[n-h]≥ h$ 当且仅当 $h$ 可行，对 $h$ 二分即可在对数时间内得到最大 $h$。

```python
class Solution:
    def hIndex(self, citations: list[int]) -> int:
        n = len(citations)
        left, right = 0, n
        while left < right:
            mid = (left + right + 1) >> 1
            if citations[n - mid] >= mid:
                left = mid
            else:
                right = mid - 1
        return left
```

## 三语源码与本地验证

Java 类 `LT0275HIndexIi`，包名 `com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary`。题目入口 `hIndex`。每种语言的编号与上表一致。

`python3 run.py --id 275 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [274 H 指数](<../../21_排序与分治/01_排序实现与比较器/LT_0274_排序与分治_H_指数.md>) | 题面列出的相似题。对照「H 指数」的排序，观察输入条件与返回值的变化。 |
| [33 搜索旋转排序数组](<LT_0033_二分查找_搜索旋转排序数组.md>) | 同一专题。比较「搜索旋转排序数组」的二分查找与本题的二分查找各自维护什么状态。 |
| [162 寻找峰值](<LT_0162_二分查找_寻找峰值.md>) | 同一专题。比较「寻找峰值」的二分查找与本题的二分查找各自维护什么状态。 |
| [34 在排序数组中查找元素的第一个和最后一个位置](<LT_0034_二分查找_在排序数组中查找元素的第一个和最后一个位置.md>) | 同一专题。比较「在排序数组中查找元素的第一个和最后一个位置」的两次边界二分与本题的二分查找各自维护什么状态。 |
| [4 寻找两个正序数组的中位数](<LT_0004_二分查找_寻找两个正序数组的中位数.md>) | 同一专题。比较「寻找两个正序数组的中位数」的分治与本题的二分查找各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/h-index-ii/) · [美国站](https://leetcode.com/problems/h-index-ii/) · [中文官方正文](https://leetcode.cn/problems/h-index-ii/solutions/h-zhi-shu-ii-by-leetcode-solution-si7h/)

官方正文列出 方法一：二分查找。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md)

公司样本命中 Google、Meta。F 频率 6.28，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
