# LT_0347_堆与TopK_前_K_个高频元素

[Java（3 解）](<LT0347TopKFrequentElements.java>) · [Python（3 解）](<lt0347_top_k_frequent_elements.py>) · [C++（3 解）](<LT0347TopKFrequentElements.cpp>)

全局 **#0015 / 2000** · **86.50 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 347 · 美国站 347 · Top K Frequent Elements · 数组、哈希表、分治、桶排序、计数、快速选择、排序、堆（优先队列）

## 题意与边界

给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。

1 <= nums.length <= 10^(5) 
 -10^(4) <= nums[i] <= 10^(4) 
 k 的取值范围是 [1, 数组中不相同的元素的个数] 
 题目数据保证答案唯一，换句话说，数组中前 k 个高频元素的集合是唯一的

输入 `[[1,1,1,2,2,3],2]` → `[1,2]`

输入 `[[1],1]` → `[1]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 优先队列（小根堆） | 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 是数组的长度。 |
| Java 2 · Python 2 · C++ 2 | 按出现次数分桶 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 按频次全量排序 | 时间: O(n log n) 空间: O(n) |

### 哈希表 + 优先队列（小根堆）

前 $k$ 个高频元素。全排序为 $O(n log n)$。只需前 $k$，用频次堆或选择即可。 先计数，再取频次最高的 $k$ 个。Python 中 `Counter.most_common(k)` 即小根堆/堆选择，时间 $O(n log k)$。

```python
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        cnt = Counter(nums)
        return [x for x, _ in cnt.most_common(k)]
```

### 按出现次数分桶

Each number in the array appears a certain number of times, and the maximum possible frequency is the length of the array.
We can use this idea by creating a list where the index represents a frequency, and at each index we store all numbers that appear exactly that many times.

For example:

- All numbers that appear `1` time go into group `freq[1]`.
- All numbers that appear `2` times go into group `freq[2]`.
- And so on.

### 按频次全量排序

To find the `k` most frequent elements, we first need to know how often each number appears.
Once we count the frequencies, we can sort the unique numbers based on how many times they occur.
After sorting, the numbers with the highest frequencies will naturally appear at the end of the list.
By taking the last `k` entries, we get the `k` most frequent elements.

This approach is easy to reason about:
count the frequencies → sort by frequency → take the top `k`.

## 手写时容易漏掉

- 频率排序的 TopK。

## 三语源码与本地验证

Java 类 `LT0347TopKFrequentElements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `topKFrequent`。每种语言的编号与上表一致。

`python3 run.py --id 347 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [229 多数元素 II](<../../01_数组与哈希/01_查找与计数/LT_0229_数组与哈希_多数元素_II.md>) | 阈值改为三分之一，只需两个候选且必须验票 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 输出对象改为完整频率排序字符串 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [3318 计算子数组的 x-sum I](<../../03_滑动窗口/01_变长窗口/LT_3318_滑动窗口_计算子数组的_x-sum_I.md>) | 哈希表 + 有序集合：n \le 50，每个窗口重算频率再取前 x 也可；为与更大规模的 II 共用结构，这里用有序集合维护「当前 top-x」与其余元素。   窗口滑动时，频率变化会使同一数值在两个集合之间移动。先按旧频率删除、更新计数、再按新频率插入，才能保持集合有序 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/top-k-frequent-elements/) · [美国站](https://leetcode.com/problems/top-k-frequent-elements/) · [中文官方正文](https://leetcode.cn/problems/top-k-frequent-elements/solutions/qian-k-ge-gao-pin-yuan-su-by-leetcode-solution/)

官方正文列出 方法一：堆、方法二：基于快速排序。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、ByteDance、Huawei。F 频率 38.50，B 覆盖 15.00，C 官方清单 14.0，T 迁移 15.0，E 学习成本 4.0。
