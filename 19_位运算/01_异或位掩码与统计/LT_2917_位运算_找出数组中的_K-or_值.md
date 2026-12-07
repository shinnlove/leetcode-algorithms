# LT_2917_位运算_找出数组中的_K-or_值

[Java（3 解）](<LT2917FindTheKOrOfAnArray.java>) · [Python（2 解）](<lt2917_find_the_k_or_of_an_array.py>) · [C++（2 解）](<LT2917FindTheKOrOfAnArray.cpp>)

全局 **#1905 / 2000** · **19.04 分** · 简单 · 19_位运算 / 01_异或位掩码与统计

中国站 2917 · 美国站 2917 · Find the K-or of an Array · 位运算、数组

## 题意与边界

给你一个整数数组 nums 和一个整数 k 。让我们通过扩展标准的按位或来介绍 K-or 操作。在 K-or 操作中，如果在 nums 中，至少存在 k 个元素的第 i 位值为 1 ，那么 K-or 中的第 i 位的值是 1 。 

 返回 nums 的 K-or 值。

1 <= nums.length <= 50 
 0 <= nums[i] < 2^(31) 
 1 <= k <= nums.length

输入 `[[7,12,9,8,9,15],4]` → `9`

输入 `[[2,12,1,11,4,5],6]` → `0`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 枚举 | 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度以及 nums 的最大值。 |
| Java 2 · Python 2 | 位运算 | 时间 O(30n) = O(n)，空间 O(n) |
| Java 3 | 位掩码、动态规划 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| C++ 2 | 按置位稀疏累加频次 | 时间 O(n+Σ popcount(x))，辅助 O(32)。 |

### 枚举

K-or 在第 $i$ 位为 $1$ 当且仅当至少 $k$ 个数该位为 $1$，各位独立。 $nums[i] < 2^{31}$，枚举 $32$ 位即可。 对每一位统计 $1$ 的个数，达到 $k$ 则把该位置入答案。 $n ≤ 50$，无需位运算加速以外的结构。

```python
class Solution:
    def findKOr(self, nums: list[int], k: int) -> int:
        ans = 0
        for i in range(32):
            cnt = sum(x >> i & 1 for x in nums)
            if cnt >= k:
                ans |= 1 << i
        return ans
```

### 位运算

完整实现位于本题的 Python 文件。返回处 `return sum(2i` 给出了这一版最终取值的位置。

### 位掩码、动态规划

完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。

### 按置位稀疏累加频次

适合二进制表示较稀疏的输入。

## 三语源码与本地验证

Java 类 `LT2917FindTheKOrOfAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `findKOr`。每种语言的编号与上表一致。

`python3 run.py --id 2917 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [338 比特位计数](<../../11_动态规划/01_线性递推/LT_0338_动态规划_比特位计数.md>) | 题面列出的相似题。对照「比特位计数」的位运算，观察输入条件与返回值的变化。 |
| [136 只出现一次的数字](<LT_0136_位运算_只出现一次的数字.md>) | 同一专题。比较「只出现一次的数字」的位运算与本题的枚举各自维护什么状态。 |
| [137 只出现一次的数字 II](<LT_0137_位运算_只出现一次的数字_II.md>) | 同一专题。比较「只出现一次的数字 II」的位运算与本题的枚举各自维护什么状态。 |
| [268 丢失的数字](<LT_0268_位运算_丢失的数字.md>) | 同一专题。比较「丢失的数字」的位运算与本题的枚举各自维护什么状态。 |
| [645 错误的集合](<LT_0645_位运算_错误的集合.md>) | 同一专题。比较「错误的集合」的数学与本题的枚举各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-the-k-or-of-an-array/) · [美国站](https://leetcode.com/problems/find-the-k-or-of-an-array/) · [中文官方正文](https://leetcode.cn/problems/find-the-k-or-of-an-array/solutions/zhao-chu-shu-zu-zhong-de-k-or-zhi-by-lee-kxjc/)

官方正文列出 方法一：枚举每一个二进制位。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2917.Find%20the%20K-or%20of%20an%20Array/README.md) · [Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2917.%20Find%20the%20K-or%20of%20an%20Array) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2917_find_the_k_or_of_an_array/Solution.java)

公司样本命中 Amazon。F 频率 4.74，B 覆盖 3.30，C 官方清单 0，T 迁移 6，E 学习成本 5。
