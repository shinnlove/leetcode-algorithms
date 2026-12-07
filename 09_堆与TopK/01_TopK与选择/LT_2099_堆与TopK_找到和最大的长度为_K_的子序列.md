# LT_2099_堆与TopK_找到和最大的长度为_K_的子序列

[Java（2 解）](<LT2099FindSubsequenceOfLengthKWithTheLargestSum.java>) · [Python（2 解）](<lt2099_find_subsequence_of_length_k_with_the_largest_sum.py>) · [C++（2 解）](<LT2099FindSubsequenceOfLengthKWithTheLargestSum.cpp>)

全局 **#0717 / 2000** · **35.38 分** · 简单 · 09_堆与TopK / 01_TopK与选择

中国站 2099 · 美国站 2099 · Find Subsequence of Length K With the Largest Sum · 数组、哈希表、排序、堆（优先队列）

## 题意与边界

给你一个整数数组 nums 和一个整数 k 。你需要找到 nums 中长度为 k 的 子序列 ，且这个子序列的 和最大 。 

 请你返回 任意 一个长度为 k 的整数子序列。 

 子序列 定义为从一个数组里删除一些元素后，不改变剩下元素的顺序得到的数组。

1 <= nums.length <= 1000 
 -10^(5) <= nums[i] <= 10^(5) 
 1 <= k <= nums.length

输入 `[[2,1,3,3],2]` → `[3,3]`

输入 `[[-1,-2,3,4],3]` → `[-1,3,4]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 | 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组的长度。 |
| Java 2 | 优先队列、哈希集合、队列 | n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。 |
| Python 2 · C++ 2 | 快速选择 solution | 时间 O(n)，空间 O(n) |

### 排序

要和最大且保持相对顺序。等价于选出值最大的 $k$ 个下标，再按原下标排序。 $n ≤ 1000$，对下标按值排序即可。
取排序后的最后 $k$ 个下标，再按位置升序读出元素。

我们先创建一个索引数组 $idx$，数组中的每个元素是数组 $nums$ 的下标。然后我们根据数组 $nums$ 的值对索引数组 $idx$ 进行排序，排序的规则是 $nums[i] < nums[j]$，其中 $i$ 和 $j$ 是索引数组 $idx$ 中的两个下标。

排序完成后，我们取索引数组 $idx$ 的最后 $k$ 个元素，这 $k$ 个元素对应的就是数组 $nums$ 中最大的 $k$ 个元素。然后我们对这 $k$ 个下标进行排序，得到的就是最大的 $k$ 个元素在数组 $nums$ 中的顺序。

```python
class Solution:
    def maxSubsequence(self, nums: list[int], k: int) -> list[int]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        idx = sorted(range(len(nums)), key=lambda i: nums[i])[-k:]
        return [nums[i] for i in sorted(idx)]
```

### 优先队列、哈希集合、队列

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 快速选择 solution

完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。

## 手写时容易漏掉

- 排序：要和最大且保持相对顺序。等价于选出值最大的 k 个下标，再按原下标排序。 n \le 1000，对下标按值排序即可。   取排序后的最后 k 个下标，再按位置升序读出元素。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT2099FindSubsequenceOfLengthKWithTheLargestSum`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maxSubsequence`。每种语言的编号与上表一致。

`python3 run.py --id 2099 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [2163 删除元素后和的最小差值](<../04_堆辅助贪心/LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 优先队列（大小根堆）+ 前后缀和 + 枚举分割点：删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-subsequence-of-length-k-with-the-largest-sum/) · [美国站](https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/) · [中文官方正文](https://leetcode.cn/problems/find-subsequence-of-length-k-with-the-largest-sum/solutions/zhao-dao-he-zui-da-de-chang-du-wei-k-de-01ike/)

官方正文列出 方法一：排序、按照数值降序排序、取前 k 个并按照下标升序排序。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2099.Find%20Subsequence%20of%20Length%20K%20With%20the%20Largest%20Sum/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2099_find_subsequence_of_length_k_with_the_largest_sum/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-subsequence-of-length-k-with-the-largest-sum.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 11.48，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 5.0。
