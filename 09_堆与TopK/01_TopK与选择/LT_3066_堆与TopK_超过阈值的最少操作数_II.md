# LT_3066_堆与TopK_超过阈值的最少操作数_II

[Java（2 解）](<LT3066MinimumOperationsToExceedThresholdValueIi.java>) · [Python（1 解）](<lt3066_minimum_operations_to_exceed_threshold_value_ii.py>) · [C++（1 解）](<LT3066MinimumOperationsToExceedThresholdValueIi.cpp>)

全局 **#1253 / 2000** · **25.54 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3066 · 美国站 3066 · Minimum Operations to Exceed Threshold Value II · 数组、模拟、堆（优先队列）

## 题意与边界

给你一个下标从 0 开始的整数数组 nums 和一个整数 k 。 

 你可以对 nums 执行一些操作，在一次操作中，你可以： 

 
 选择 nums 中 最小 的两个整数 x 和 y 。 
 将 x 和 y 从 nums 中删除。 
 将 min(x, y) * 2 + max(x, y) 添加到数组中的任意位置。 
 

 注意， 只有当 nums 至少 包含两个元素时，你才可以执行以上操作。 

 你需要使数组中的所有元素都 大于或等于 k ，请你返回需要的 最少 操作次数。

2 <= nums.length <= 2 * 10^(5) 
 1 <= nums[i] <= 10^(9) 
 1 <= k <= 10^(9) 
 输入保证答案一定存在，也就是说，在进行某些次数的操作后，数组中所有元素都大于等于 k 。

输入 `[[2,11,10,1,3],10]` → `2`

输入 `[[1,1,2,4,9],20]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。 |
| Java 2 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 优先队列（小根堆）

每次取最小的两个数 $x ≤ y$，放入 $2x+y$，直到最小值 $≥ k$。 $n ≤ 2 × 10^5$，不能每次线性找最小。 操作总是消耗当前最小的两个，用小根堆即可按定义模拟。 堆化后循环弹出两个、压入 $2x+y$，直到堆顶达到 $k$。

```python
class Solution:
    def minOperations(self, nums: list[int], k: int) -> int:
        heapify(nums)
        ans = 0
        while len(nums) > 1 and nums[0] < k:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            x, y = heappop(nums), heappop(nums)
            heappush(nums, x * 2 + y)
            ans += 1
        return ans
```

### 排序

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

## 三语源码与本地验证

Java 类 `LT3066MinimumOperationsToExceedThresholdValueIi`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minOperations`。每种语言的编号与上表一致。

`python3 run.py --id 3066 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的优先队列（小根堆）各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的优先队列（小根堆）各自维护什么状态。 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 同一专题。比较「最接近原点的 K 个点」的自定义排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的优先队列（小根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/) · [美国站](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/) · [中文官方正文](https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/solutions/chao-guo-yu-zhi-de-zui-shao-cao-zuo-shu-y7tgx/)

官方正文列出 方法一： 模拟。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3066.Minimum%20Operations%20to%20Exceed%20Threshold%20Value%20II/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3066_minimum_operations_to_exceed_threshold_value_ii/Solution.java)

公司样本命中 Google、Amazon、Meta。F 频率 5.64，B 覆盖 9.90，C 官方清单 0，T 迁移 6，E 学习成本 4。
