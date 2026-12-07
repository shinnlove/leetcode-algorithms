# LT_0215_堆与TopK_数组中的第K个最大元素

[Java（3 解）](<LT0215KthLargestElementInAnArray.java>) · [Python（3 解）](<lt0215_kth_largest_element_in_an_array.py>) · [C++（3 解）](<LT0215KthLargestElementInAnArray.cpp>)

全局 **#0006 / 2000** · **89.83 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 215 · 美国站 215 · Kth Largest Element in an Array · 数组、分治、快速选择、排序、堆（优先队列）

## 题意与边界

给定整数数组 nums 和整数 k ，请返回数组中第 k 个最大的元素。 

 请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。 

 你必须设计并实现时间复杂度为 O(n) 的算法解决此问题。

输入 `[[3,2,1,5,6,4],2]` → `5`

输入 `[[3,2,3,1,2,4,5,5,6],4]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 快速选择 | 时间复杂度 O(n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 优先队列（小根堆） | 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。 |
| Java 3 · Python 3 · C++ 3 | 计数排序 | 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 m 为数组 nums 中元素的最大值。 |

### 快速选择

全排序后取第 $k$ 大可行，但多做了对其余位置的排序。快速选择只关心第 $k$ 大所在的那一侧。
每次按基准划分后，仅递归包含目标名次的区间。实现上将第 $k$ 大转为第 $n-k$ 小。

快速选择算法是一种在未排序的数组中查找第 `k` 个最大元素或最小元素的算法。它的基本思想是每次选择一个基准元素，将数组分为两部分，一部分的元素都比基准元素小，另一部分的元素都比基准元素大，然后根据基准元素的位置，决定继续在左边还是右边查找，直到找到第 `k` 个最大元素。

```python
class Solution:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        def quick_sort(l: int, r: int) -> int:
            if l == r:
                return nums[l]
            i, j = l - 1, r + 1
            x = nums[(l + r) >> 1]
            while i < j:
                while 1:
                    i += 1
                    if nums[i] >= x:
                        break
                while 1:
                    j -= 1
                    if nums[j] <= x:
                        break
                if i < j:
                    nums[i], nums[j] = nums[j], nums[i]
            if j < k:
                return quick_sort(j + 1, r)
            return quick_sort(l, j)

        n = len(nums)
        k = n - k
        return quick_sort(0, n - 1)
```

### 优先队列（小根堆）

快速选择平均线性，最坏可达平方。若只需第 $k$ 大，可维护大小为 $k$ 的小根堆。
扫过数组后堆中为最大的 $k$ 个数，堆顶即第 $k$ 大，时间为 $O(n log k)$。

我们可以维护一个大小为 $k$ 的小根堆 $minQ$，然后遍历数组 $nums$，将数组中的元素依次加入到小根堆中，当小根堆的大小超过 $k$ 时，我们将堆顶元素弹出，这样最终小根堆中的 $k$ 个元素就是数组中的 $k$ 个最大元素，堆顶元素就是第 $k$ 个最大元素。

### 计数排序

堆仍有对数因子。值域有界时，先统计每个值的出现次数，再从大到小累加次数，直到凑满 $k$。
时间与数组长度及值域上界成正比，无需比较排序。

我们可以使用计数排序的思想，统计数组 $nums$ 中每个元素出现的次数，记录在哈希表 $cnt$ 中，然后从大到小遍历元素 $i$，每次减去出现的次数 $cnt[i]$，直到 $k$ 小于等于 $0$，此时的元素 $i$ 就是数组中的第 $k$ 个最大元素。

## 手写时容易漏掉

- 值的第 K 大，可小根堆或快速选择。

## 三语源码与本地验证

Java 类 `LT0215KthLargestElementInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `findKthLargest`。每种语言的编号与上表一致。

`python3 run.py --id 215 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 34 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [703 数据流中的第 K 大元素](<LT_0703_堆与TopK_数据流中的第_K_大元素.md>) | 数据流持续到来，固定大小 K 的堆 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 输出对象改为完整频率排序字符串 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/kth-largest-element-in-an-array/) · [美国站](https://leetcode.com/problems/kth-largest-element-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/kth-largest-element-in-an-array/solutions/shu-zu-zhong-de-di-kge-zui-da-yuan-su-by-leetcod-2/)

官方正文列出 方法一：基于快速排序的选择方法、方法二：基于堆排序的选择方法。

[C++1 / C++2 / C++3 / Java1 / Java2 / Java3 / Python1 / Python2 / Python3](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、Alibaba。F 频率 35.83，B 覆盖 15.00，C 官方清单 20.0，T 迁移 15.0，E 学习成本 4.0。
