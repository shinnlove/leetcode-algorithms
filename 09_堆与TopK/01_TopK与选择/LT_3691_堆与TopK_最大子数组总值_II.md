# LT_3691_堆与TopK_最大子数组总值_II

[Java（1 解）](<LT3691MaximumTotalSubarrayValueIi.java>) · [Python（3 解）](<lt3691_maximum_total_subarray_value_ii.py>) · [C++（3 解）](<LT3691MaximumTotalSubarrayValueIi.cpp>)

全局 **#1745 / 2000** · **20.55 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 3691 · 美国站 3691 · Maximum Total Subarray Value II · 贪心、线段树、数组、堆（优先队列）

## 题意与边界

给你一个长度为 n 的整数数组 nums 和一个整数 k 。 

 你必须从 nums 中选择 恰好 k 个 不同 的 子数组 nums[l..r] 。子数组可以重叠，但同一个子数组（相同的 l 和 r ） 不能 被选择超过一次。 

 子数组 nums[l..r] 的 值 定义为： max(nums[l..r]) - min(nums[l..r]) 。 

 总值 是所有被选子数组的 值 之和。 

 返回你能实现的 最大 可能总值。 
 子数组 是数组中连续的 非空 元素序列。

1 <= n == nums.length <= 5 * 10^(4) 
 0 <= nums[i] <= 10^(9) 
 1 <= k <= min(10^(5), n * (n + 1) / 2)

输入 `[[1,3,2],2]` → `4`

输入 `[[4,2,5,1],3]` → `12`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | ST 表 + 优先队列 | 时间复杂度 O(n log n + k log n)，空间复杂度 O(n log n)。其中 n 是数组 nums 的长度。 |
| Python 2 · C++ 2 | 堆, 排序, 双指针 | 时间 O((n + k) * logn)，空间 O(n + k) |
| Python 3 | 堆, 线段树 | 时间 O((n + k) * logn)，空间 O(n) |
| C++ 3 | 堆, rmq, sparse table | 时间 O((n + k) * logn)，空间 O(nlogn) |

### ST 表 + 优先队列

与 I 不同，这里选出的 $k$ 个子数组必须互不相同，不能反复取同一段。固定左端 $l$ 后，值随右端增大而单调不减。 于是有 $n$ 条单调序列，要求它们之中前 $k$ 大之和。每条序列的最大项是 $[l,n-1]$，放入最大堆；弹出后若还能缩短右端，则把次大项入堆。 任意区间最值用 ST 表 $O(1)$ 查询。一共弹出 $k$ 次，每次 $O(log n)$。

```python
class SparseTableRMQV1:
    def __init__(self, data: list[int]):
        self.n = len(data)
        self.max_log = self.n.bit_length() + 1
        self.f_max = [[0] * self.max_log for _ in range(self.n)]
        self.f_min = [[0] * self.max_log for _ in range(self.n)]

        self.lg = [0] * (self.n + 1)
        for i in range(2, self.n + 1):
            self.lg[i] = self.lg[i >> 1] + 1

        for i in range(self.n):
            self.f_max[i][0] = data[i]
            self.f_min[i][0] = data[i]

        for j in range(1, self.max_log):
            for i in range(self.n - (1 << j) + 1):
                self.f_max[i][j] = max(
                    self.f_max[i][j - 1], self.f_max[i + (1 << (j - 1))][j - 1]
                )
                self.f_min[i][j] = min(
                    self.f_min[i][j - 1], self.f_min[i + (1 << (j - 1))][j - 1]
                )

    def query_max(self, l: int, r: int) -> int:
        k = self.lg[r - l + 1]
        return max(self.f_max[l][k], self.f_max[r - (1 << k) + 1][k])

    def query_min(self, l: int, r: int) -> int:
        k = self.lg[r - l + 1]
        return min(self.f_min[l][k], self.f_min[r - (1 << k) + 1][k])


class Solution:
    def maxTotalValue(self, nums: list[int], k: int) -> int:
        n = len(nums)
        st = SparseTableRMQV1(nums)
        pq = []
        for l in range(n):
            val = st.query_max(l, n - 1) - st.query_min(l, n - 1)
            heappush(pq, (-val, l, n - 1))

        ans = 0
        for _ in range(k):
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            val, l, r = heappop(pq)
            ans += -val
            if r > l:
                val = st.query_max(l, r - 1) - st.query_min(l, r - 1)
                heappush(pq, (-val, l, r - 1))
        return ans
```

### 堆, 排序, 双指针

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

### 堆, 线段树

代码使用反转顺序、线段树。与首解相比，省去二维状态表。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。

### 堆, rmq, sparse table

与首解相比，省去递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

## 三语源码与本地验证

Java 类 `LT3691MaximumTotalSubarrayValueIi`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maxTotalValue`。每种语言的编号与上表一致。

`python3 run.py --id 3691 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的ST 表 + 优先队列各自维护什么状态。 |
| [871 最低加油次数](<LT_0871_堆与TopK_最低加油次数.md>) | 同一专题。比较「最低加油次数」的贪心 + 优先队列（大根堆）与本题的ST 表 + 优先队列各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的ST 表 + 优先队列各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的ST 表 + 优先队列各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的ST 表 + 优先队列各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/maximum-total-subarray-value-ii/) · [美国站](https://leetcode.com/problems/maximum-total-subarray-value-ii/) · [中文官方正文](https://leetcode.cn/problems/maximum-total-subarray-value-ii/solutions/zui-da-zi-shu-zu-zong-zhi-ii-by-leetcode-3gi0/)

官方正文列出 方法一：ST 表 + 最大堆、方法二：线段树 + 最大堆。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3691.Maximum%20Total%20Subarray%20Value%20II/README.md) · [C++2 / C++3 / Python2 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-subarray-value-ii.cpp)

公司样本命中 Google、Amazon。F 频率 2.95，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。
