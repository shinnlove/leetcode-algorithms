# LT_2233_堆与TopK_K_次增加后的最大乘积

[Java（2 解）](<LT2233MaximumProductAfterKIncrements.java>) · [Python（2 解）](<lt2233_maximum_product_after_k_increments.py>) · [C++（3 解）](<LT2233MaximumProductAfterKIncrements.cpp>)

全局 **#1504 / 2000** · **22.34 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 2233 · 美国站 2233 · Maximum Product After K Increments · 贪心、数组、堆（优先队列）

## 题意与边界

给你一个非负整数数组 nums 和一个整数 k 。每次操作，你可以选择 nums 中 任一 元素并将它 增加 1 。 

 请你返回 至多 k 次操作后，能得到的 nums 的 最大乘积 。由于答案可能很大，请你将答案对 10^(9) + 7 取余后返回。

1 <= nums.length, k <= 10^(5) 
 0 <= nums[i] <= 10^(6)

输入 `[[0,4],5]` → `20`

输入 `[[6,3,3,2],2]` → `216`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(k log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。 |
| Java 2 | 堆 | 时间 O(klog n + nlog n)，空间 O(n) |
| Python 2 · C++ 2 | 数学, 排序 | 时间 O(nlogn)，空间 O(1) |
| C++ 3 | 频数表 | 时间 O(n + k)，空间 O(n) |

### 贪心 + 优先队列（小根堆）

每次把某个元素加一，做 $k$ 次后乘积最大。 $n,k ≤ 10^5$，不能搜索加在哪些位置。对乘积而言，把增量给当前最小的数收益最大：在正数上， $\frac{x+1}{x}$ 随 $x$ 递减。 用小根堆维护数组，每次取出堆顶加一后放回，重复 $k$ 次，最后把堆中所有数乘起来取模。 $0$ 会被优先加一，从而避免整段乘积为 $0$。

```python
class Solution:
    def maximumProduct(self, nums: list[int], k: int) -> int:
        heapify(nums)
        for _ in range(k):
            heapreplace(nums, nums[0] + 1)
        mod = 10**9 + 7
        return reduce(lambda x, y: x * y % mod, nums)
```

### 堆

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 数学, 排序

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

### 频数表

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT2233MaximumProductAfterKIncrements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maximumProduct`。每种语言的编号与上表一致。

`python3 run.py --id 2233 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [209 长度最小的子数组](<../../03_滑动窗口/01_变长窗口/LT_0209_滑动窗口_长度最小的子数组.md>) | 题面列出的相似题。对照「长度最小的子数组」的前缀和 + 二分查找，观察输入条件与返回值的变化。 |
| [945 使数组唯一的最小增量](<../../15_贪心/01_局部选择与证明/LT_0945_贪心_使数组唯一的最小增量.md>) | 题面列出的相似题。对照「使数组唯一的最小增量」的排序 + 贪心，观察输入条件与返回值的变化。 |
| [1827 最少操作使数组递增](<../../15_贪心/01_局部选择与证明/LT_1827_贪心_最少操作使数组递增.md>) | 题面列出的相似题。对照「最少操作使数组递增」的一次遍历，观察输入条件与返回值的变化。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/maximum-product-after-k-increments/) · [美国站](https://leetcode.com/problems/maximum-product-after-k-increments/) · [中文官方正文](https://leetcode.cn/problems/maximum-product-after-k-increments/solutions/k-ci-zeng-jia-hou-de-zui-da-cheng-ji-by-0jnmm/)

官方正文列出 方法一：最小堆（优先队列）、方法二：数学、遍历数组，优化模拟更新的过程。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2233.Maximum%20Product%20After%20K%20Increments/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2233.%20Maximum%20Product%20After%20K%20Increments) · [C++2 / C++3 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-after-k-increments.cpp)

公司样本命中 Google、Meta。F 频率 2.74，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。
