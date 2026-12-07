# LT_3362_堆与TopK_零数组变换_III

[Java（2 解）](<LT3362ZeroArrayTransformationIII.java>) · [Python（2 解）](<lt3362_zero_array_transformation_iii.py>) · [C++（2 解）](<LT3362ZeroArrayTransformationIII.cpp>)

全局 **#0822 / 2000** · **33.42 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 3362 · 美国站 3362 · Zero Array Transformation III · 贪心、数组、双指针、前缀和、排序、堆（优先队列）

## 题意与边界

给你一个长度为 n 的整数数组 nums 和一个二维数组 queries ，其中 queries[i] = [l i , r i ] 。 

 每一个 queries[i] 表示对于 nums 的以下操作： 

 
 将 nums 中下标在范围 [l i , r i ] 之间的每一个元素 最多 减少 1 。 
 坐标范围内每一个元素减少的值相互 独立 。 
 

 零数组 指的是一个数组里所有元素都等于 0 。 

 请你返回 最多 可以从 queries 中删除多少个元素，使得 queries 中剩下的元素仍然能将 nums 变为一个 零数组 。如果无法将 nums 变为一个 零数组 ，返回 -1 。

1 <= nums.length <= 10^(5) 
 0 <= nums[i] <= 10^(5) 
 1 <= queries.length <= 10^(5) 
 queries[i].length == 2 
 0 <= l i <= r i < nums.length

输入 `[[2,0,2],[[0,2],[0,2],[1,1]]]` → `1`

输入 `[[1,1,1,1],[[1,3],[0,2],[1,3],[1,2]]]` → `2`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 差分数组 + 优先队列 | 时间复杂度 O(n + m log m)，空间复杂度 O(n + m)。其中 n 是数组的长度，而 m 是查询的个数。 |
| Java 2 · Python 2 · C++ 2 | BFS、排序、有序集合 | 时间 O(n + qlog q)，空间 O(q) |

### 贪心 + 差分数组 + 优先队列

与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 $i$ 需要至少 $nums[i]$ 次覆盖，否则无解。
按左端排序后扫描 $i$：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 $i$ 的最晚结束区间。
最晚结束的区间对后续更有用，因此贪心保留它们到不得不取之时。差分数组在 $r+1$ 处回退覆盖。堆中剩余即为未使用的询问数。

我们希望尽可能多地「移除」区间查询，但又要保证对每个位置 $i$ 来说，被选中、覆盖到它的查询次数 $s(i)$ 至少达到原数组值 $nums[i]$，这样才能把该位置的值“减”到 0 或以下。如果对于某个位置 $i$ 无法满足 $s(i)≥nums[i]$，就说明再多选任何查询都不可能让该位置归零，返回 $-1$。

为了做到这一点，我们按查询区间的左端点从小到大遍历，并维护：

1. 差分数组 `d`：用于记录当前已应用的查询在何处分界——当我们在区间 $[l,r]$ 上“应用”一次查询时，立刻在差分数组位置 `d[l] += 1`，并在 `d[r+1] -= 1`，这样在遍历到下标 $i$ 时累加前缀和就能知道有多少次查询覆盖了 $i$。
2. 最大堆 `pq`：存放当前「候选」区间查询的右端点（取负数以便 Python 最小堆模拟最大堆）。

```python
class Solution:
    def maxRemoval(self, nums: list[int], queries: list[list[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        queries.sort()
        pq = []
        d = [0] * (len(nums) + 1)
        s = j = 0
        for i, x in enumerate(nums):
            s += d[i]
            while j < len(queries) and queries[j][0] <= i:
                heappush(pq, -queries[j][1])
                j += 1
            while s < x and pq and -pq[0] >= i:
                s += 1
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                d[-heappop(pq) + 1] -= 1
            if s < x:
                return -1
        return len(pq)
```

### BFS、排序、有序集合

用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

## 手写时容易漏掉

- 贪心 + 差分数组 + 优先队列：与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 i 需要至少 nums[i] 次覆盖，否则无解。   按左端排序后扫描 i：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 i 的最晚结束区间。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT3362ZeroArrayTransformationIII`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `maxRemoval`。每种语言的编号与上表一致。

`python3 run.py --id 3362 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1109 航班预订统计](<../../13_前后缀与差分/04_差分与事件累加/LT_1109_前后缀与差分_航班预订统计.md>) | 差分数组：每次预订给闭区间 [first,last] 加上同一增量。若对区间内每个航班逐格修改，总时间与区间长度之和成正比，最坏达 O(nm)。   差分数组在左端点 +seats、在 last+1 处 -seats，把一次区间更新降为两次单点操作； |
| [1674 使数组互补的最少操作次数](<../../13_前后缀与差分/04_差分与事件累加/LT_1674_前后缀与差分_使数组互补的最少操作次数.md>) | 差分数组：要把每对 nums[i]+nums[n-1-i] 都变成同一个和 s，每次把一个数改到 [1,limit]。 n 与 limit 都可达 10^5，不能对每个 s 再扫一遍数对 |
| [2163 删除元素后和的最小差值](<LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 优先队列（大小根堆）+ 前后缀和 + 枚举分割点：删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行 |
| [2551 将珠子放入背包中](<../01_TopK与选择/LT_2551_堆与TopK_将珠子放入背包中.md>) | 问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响 |
| [2462 雇佣 K 位工人的总代价](<../02_多路归并与调度/LT_2462_堆与TopK_雇佣_K_位工人的总代价.md>) | 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/zero-array-transformation-iii/) · [美国站](https://leetcode.com/problems/zero-array-transformation-iii/) · [中文官方正文](https://leetcode.cn/problems/zero-array-transformation-iii/solutions/ling-shu-zu-bian-huan-iii-by-leetcode-so-ptvl/)

官方正文列出 方法一：贪心 + 优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3362.Zero%20Array%20Transformation%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3362.%20Zero%20Array%20Transformation%20III)

公司样本命中 Google、Amazon、Meta。F 频率 10.52，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。
