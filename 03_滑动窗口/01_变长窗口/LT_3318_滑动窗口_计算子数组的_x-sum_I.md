# LT_3318_滑动窗口_计算子数组的_x-sum_I

[Java（2 解）](<LT3318FindXSumOfAllKLongSubarraysI.java>) · [Python（1 解）](<lt3318_find_x_sum_of_all_k_long_subarrays_i.py>) · [C++（3 解）](<LT3318FindXSumOfAllKLongSubarraysI.cpp>)

全局 **#0815 / 2000** · **33.50 分** · 简单 · 03_滑动窗口 / 01_变长窗口

中国站 3318 · 美国站 3318 · Find X-Sum of All K-Long Subarrays I · 数组、哈希表、滑动窗口、堆（优先队列）

## 题意与边界

给你一个由 n 个整数组成的数组 nums ，以及两个整数 k 和 x 。 

 数组的 x-sum 计算按照以下步骤进行： 

 
 统计数组中所有元素的出现次数。 
 仅保留出现频率最高的前 x 种元素。如果两种元素的出现次数相同，则数值 较大 的元素被认为出现次数更多。 
 计算结果数组的和。 
 

 注意 ，如果数组中的不同元素少于 x 个，则其 x-sum 是数组的元素总和。 

 返回一个长度为 n - k + 1 的整数数组 answer ，其中 answer[i] 是 子数组 nums[i..i + k - 1] 的 x-sum 。 

 子数组 是数组内的一个连续 非空 的元素序列。

1 <= n == nums.length <= 50 
 1 <= nums[i] <= 50 
 1 <= x <= k <= nums.length

输入 `[[1,1,2,2,3,4,2,3],6,2]` → `[6,10,12]`

输入 `[[3,8,7,8,7,5],2,2]` → `[11,15,15,15,12]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 有序集合 | 时间复杂度 O(n log k)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 | 优先队列、哈希表、队列 | 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| C++ 2 | 哈希计数、有序集合 | 时间 O(nlog n)，空间 O(n) |
| C++ 3 | 频数表, 有序集合, 双指针, 滑动窗口 | 时间 O(nlogn)，空间 O(n) |

### 哈希表 + 有序集合

$n ≤ 50$，每个窗口重算频率再取前 $x$ 也可；为与更大规模的 II 共用结构，这里用有序集合维护「当前 top-$x$」与其余元素。
窗口滑动时，频率变化会使同一数值在两个集合之间移动。先按旧频率删除、更新计数、再按新频率插入，才能保持集合有序。
变量 $s$ 同步 top-$x$ 的加权和，避免每次从集合重算。当 $|l| \ne x$ 时从另一侧补进或弹出，即可得到该窗口的 $x$-sum。

我们用一个哈希表 $cnt$ 统计窗口中每个元素的出现次数，用一个有序集合 $l$ 存储窗口中出现次数最多的 $x$ 个元素，用另一个有序集合 $r$ 存储剩余的元素。

我们维护一个变量 $s$ 表示 $l$ 中元素的和。初始时，我们将前 $k$ 个元素加入到窗口中，并且更新有序集合 $l$ 和 $r$，并且计算 $s$ 的值。如果 $l$ 的大小小于 $x$，并且 $r$ 不为空，我们就循环将 $r$ 中的最大元素移动到 $l$ 中，直到 $l$ 的大小等于 $x$，过程中更新 $s$ 的值。如果 $l$ 的大小大于 $x$，我们就循环将 $l$ 中的最小元素移动到 $r$ 中，直到 $l$ 的大小等于 $x$，过程中更新 $s$ 的值。此时，我们就可以计算出当前窗口的 $x-sum$，添加到答案数组中。

```python
class Solution:
    def findXSum(self, nums: list[int], k: int, x: int) -> list[int]:
        def add(v: int):
            if cnt[v] == 0:
                return
            p = (cnt[v], v)
            if l and p > l[0]:
                nonlocal s
                s += p[0] * p[1]
                l.add(p)
            else:
                r.add(p)

        def remove(v: int):
            if cnt[v] == 0:
                return
            p = (cnt[v], v)
            if p in l:
                nonlocal s
                s -= p[0] * p[1]
                l.remove(p)
            else:
                r.remove(p)

        l = SortedList()
        r = SortedList()
        cnt = Counter()
        s = 0
        n = len(nums)
        ans = [0] * (n - k + 1)
        for i, v in enumerate(nums):
            remove(v)
            cnt[v] += 1
            add(v)
            j = i - k + 1
            if j < 0:
                continue
            while r and len(l) < x:
                p = r.pop()
                l.add(p)
                s += p[0] * p[1]
            while len(l) > x:
                p = l.pop(0)
                s -= p[0] * p[1]
                r.add(p)
            ans[j] = s

            remove(nums[j])
            cnt[nums[j]] -= 1
            add(nums[j])
        return ans
```

### 优先队列、哈希表、队列

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 哈希计数、有序集合

代码使用有序索引。与首解相比，省去哈希集合。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

### 频数表, 有序集合, 双指针, 滑动窗口

与首解相比，省去哈希集合。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 手写时容易漏掉

- 哈希表 + 有序集合：n \le 50，每个窗口重算频率再取前 x 也可；为与更大规模的 II 共用结构，这里用有序集合维护「当前 top-x」与其余元素。   窗口滑动时，频率变化会使同一数值在两个集合之间移动。先按旧频率删除、更新计数、再按新频率插入，才能保持集合有序。

## 三语源码与本地验证

Java 类 `LT3318FindXSumOfAllKLongSubarraysI`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `findXSum`。每种语言的编号与上表一致。

`python3 run.py --id 3318 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [239 滑动窗口最大值](<LT_0239_滑动窗口_滑动窗口最大值.md>) | 窗口向右移动时删除过期下标，队尾淘汰不可能再成为最大值的元素 |
| [347 前 K 个高频元素](<../../09_堆与TopK/01_TopK与选择/LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |
| [480 滑动窗口中位数](<LT_0480_滑动窗口_滑动窗口中位数.md>) | 双优先队列（大小根堆） + 延迟删除：滑动窗口中位数。每次排序窗口是 O(nk \log k)。堆可以维护中位数，但堆不能任意删除离开窗口的元素。   对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小 |
| [295 数据流的中位数](<../../09_堆与TopK/03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [3 无重复字符的最长子串](<LT_0003_滑动窗口_无重复字符的最长子串.md>) | 同属「滑动窗口_变长窗口比较」，对照题的主解为记录字符上次位置并跳转左边界。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-x-sum-of-all-k-long-subarrays-i/) · [美国站](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/) · [中文官方正文](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/editorial/)

官方正文列出 Approach: Hash Table + Sorting。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3318.Find%20X-Sum%20of%20All%20K-Long%20Subarrays%20I/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3318_find_x_sum_of_all_k_long_subarrays_i/Solution.java) · [C++2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3318.%20Find%20X-Sum%20of%20All%20K-Long%20Subarrays%20I) · [C++3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-x-sum-of-all-k-long-subarrays-i.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 9.60，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 5.0。
