# LT_2598_贪心_执行操作后的最大_MEX

[Java（3 解）](<LT2598SmallestMissingNonNegativeIntegerAfterOperations.java>) · [Python（2 解）](<lt2598_smallest_missing_non_negative_integer_after_operations.py>) · [C++（2 解）](<LT2598SmallestMissingNonNegativeIntegerAfterOperations.cpp>)

全局 **#1874 / 2000** · **19.37 分** · 中等 · 15_贪心 / 01_局部选择与证明

中国站 2598 · 美国站 2598 · Smallest Missing Non-negative Integer After Operations · 贪心、数组、哈希表、数学

## 题意与边界

给你一个下标从 0 开始的整数数组 nums 和一个整数 value 。 

 在一步操作中，你可以对 nums 中的任一元素加上或减去 value 。 

 
 例如，如果 nums = [1,2,3] 且 value = 2 ，你可以选择 nums[0] 减去 value ，得到 nums = [-1,2,3] 。 
 

 数组的 MEX (minimum excluded) 是指其中数组中缺失的最小非负整数。 

 
 例如， [-1,2,3] 的 MEX 是 0 ，而 [1,0,3] 的 MEX 是 2 。 
 

 返回在执行上述操作 任意次 后， nums 的最大 MEX 。

1 <= nums.length, value <= 10^(5) 
 -10^(9) <= nums[i] <= 10^(9)

输入 `[[1,-10,7,13,6,8],5]` → `4`

输入 `[[1,-10,7,13,6,8],7]` → `2`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 计数 | 时间复杂度 O(n)，空间复杂度 O(value)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | Java 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。 ／ Python 时间复杂度：O(n+m)，其中 n 是 nums 的长度。 空间复杂度：O(m)。 ／ C++ 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。 |
| Java 3 | 哈希计数 | 时间 O(n)，空间 O(n) |

### 计数

每个数可加减任意次 $value$，即可以变成与它同余的任意整数。求操作后能达到的最小 $mex$。 同余类 $r$ 能提供 $r,r+value,r+2value,\ldots$。从 $0$ 起依次需要余数 $0,1,\ldots$，某余数用尽时该整数即为 $mex$。统计各余数个数后线性扫描即可。

```python
class Solution:
    def findSmallestInteger(self, nums: list[int], value: int) -> int:
        cnt = Counter(x % value for x in nums)
        for i in range(len(nums) + 1):
            if cnt[i % value] == 0:
                return i
            cnt[i % value] -= 1
```

### 逐项维护状态

- 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。由于加多少个数，就只能减多少个数，所以第二个循环至多循环 $O(n)$ 次。
- 空间复杂度：$O(min(n,m))$。哈希表中至多有 $O(min(n,m))$ 个元素。

此外，把哈希表换成数组更快。

### 哈希计数

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT2598SmallestMissingNonNegativeIntegerAfterOperations`，包名 `com.shinnlove.springall.algorithm.leetcode.greedy_15.choice`。题目入口 `findSmallestInteger`。每种语言的编号与上表一致。

`python3 run.py --id 2598 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [41 缺失的第一个正数](<../../01_数组与哈希/01_查找与计数/LT_0041_数组与哈希_缺失的第一个正数.md>) | 题面列出的相似题。对照「缺失的第一个正数」的原地交换，观察输入条件与返回值的变化。 |
| [781 森林中的兔子](<LT_0781_贪心_森林中的兔子.md>) | 同一专题。比较「森林中的兔子」的贪心 + 哈希表与本题的计数各自维护什么状态。 |
| [3927 可整除替换后的数组最小元素和](<LT_3927_贪心_可整除替换后的数组最小元素和.md>) | 同一专题。比较「可整除替换后的数组最小元素和」的按倍数筛最小可替代值与本题的计数各自维护什么状态。 |
| [846 一手顺子](<LT_0846_贪心_一手顺子.md>) | 同一专题。比较「一手顺子」的哈希表 + 排序与本题的计数各自维护什么状态。 |
| [1386 安排电影院座位](<LT_1386_贪心_安排电影院座位.md>) | 同一专题。比较「安排电影院座位」的哈希表 + 状态压缩与本题的计数各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/smallest-missing-non-negative-integer-after-operations/) · [美国站](https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/) · [中文官方正文](https://leetcode.cn/problems/smallest-missing-non-negative-integer-after-operations/solutions/zhi-xing-cao-zuo-hou-de-zui-da-mex-by-le-dvbj/)

官方正文列出 方法一：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2598.Smallest%20Missing%20Non-negative%20Integer%20After%20Operations/README.md) · [C++2 / Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/337/d/README.md) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2598.%20Smallest%20Missing%20Non-negative%20Integer%20After%20Operations)

公司样本命中 Amazon。F 频率 3.07，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。
