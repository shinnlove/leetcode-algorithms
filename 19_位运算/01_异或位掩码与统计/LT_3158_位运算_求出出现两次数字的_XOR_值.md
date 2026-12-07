# LT_3158_位运算_求出出现两次数字的_XOR_值

[Java（3 解）](<LT3158FindTheXorOfNumbersWhichAppearTwice.java>) · [Python（3 解）](<lt3158_find_the_xor_of_numbers_which_appear_twice.py>) · [C++（3 解）](<LT3158FindTheXorOfNumbersWhichAppearTwice.cpp>)

全局 **#1535 / 2000** · **22.01 分** · 简单 · 19_位运算 / 01_异或位掩码与统计

中国站 3158 · 美国站 3158 · Find the XOR of Numbers Which Appear Twice · 位运算、数组、哈希表

## 题意与边界

给你一个数组 nums ，数组中的数字 要么 出现一次， 要么 出现两次。 

 请你返回数组中所有出现两次数字的按位 XOR 值，如果没有数字出现过两次，返回 0 。

1 <= nums.length <= 50 
 1 <= nums[i] <= 50 
 nums 中每个数字要么出现过一次，要么出现过两次。

输入 `[[1,2,1,3]]` → `1`

输入 `[[1,2,3]]` → `0`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 计数 | 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值或数组 nums 不同数字的个数。 |
| Java 2 · Python 2 · C++ 2 | 位运算 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。 |
| Java 3 · Python 3 · C++ 3 | 哈希表 | 时间 O(n)，空间 O(n) |

### 计数

只把出现恰好两次的数异或起来。值域很小，计数后筛选即可。 一次遍历统计频次，再把频次为 $2$ 的键异或。空则得到 $0$。 用 `Counter` 后 `reduce(xor, ...)` 得到答案，时间为线性。

```python
class Solution:
    def duplicateNumbersXOR(self, nums: list[int]) -> int:
        cnt = Counter(nums)
        return reduce(xor, [x for x, v in cnt.items() if v == 2], 0)
```

### 位运算

方法一使用哈希表，在 $1≤ nums[i]≤ 50$ 时空间可再压到常数。 一个 $64$ 位掩码足以标记每个值是否出现过；第二次见到便异或进答案。 遍历时若 $mask$ 第 $x$ 位已立则 $ans\oplus=x$，否则置位。无需额外数组。

### 哈希表

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT3158FindTheXorOfNumbersWhichAppearTwice`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `duplicateNumbersXOR`。每种语言的编号与上表一致。

`python3 run.py --id 3158 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [136 只出现一次的数字](<LT_0136_位运算_只出现一次的数字.md>) | 题面列出的相似题。对照「只出现一次的数字」的位运算，观察输入条件与返回值的变化。 |
| [137 只出现一次的数字 II](<LT_0137_位运算_只出现一次的数字_II.md>) | 题面列出的相似题。对照「只出现一次的数字 II」的位运算，观察输入条件与返回值的变化。 |
| [260 只出现一次的数字 III](<LT_0260_位运算_只出现一次的数字_III.md>) | 题面列出的相似题。对照「只出现一次的数字 III」的位运算，观察输入条件与返回值的变化。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/) · [美国站](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/) · [中文官方正文](https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/solutions/qiu-chu-chu-xian-liang-ci-shu-zi-de-xor-ppck7/)

官方正文列出 方法一：模拟。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3158.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-xor-of-numbers-which-appear-twice.cpp)

公司样本命中 Google、Meta。F 频率 4.41，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 5。
