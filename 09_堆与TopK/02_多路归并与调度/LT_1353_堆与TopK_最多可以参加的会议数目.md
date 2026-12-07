# LT_1353_堆与TopK_最多可以参加的会议数目

[Java（3 解）](<LT1353MaximumNumberOfEventsThatCanBeAttended.java>) · [Python（2 解）](<lt1353_maximum_number_of_events_that_can_be_attended.py>) · [C++（2 解）](<LT1353MaximumNumberOfEventsThatCanBeAttended.cpp>)

全局 **#0360 / 2000** · **47.84 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 1353 · 美国站 1353 · Maximum Number of Events That Can Be Attended · 贪心、数组、排序、堆（优先队列）

## 题意与边界

给你一个数组 events ，其中 events[i] = [startDay i , endDay i ] ，表示会议 i 开始于 startDay i ，结束于 endDay i 。 

 你可以在满足 startDay i <= d <= endDay i 中的任意一天 d 参加会议 i 。在任意一天 d 中只能参加一场会议。 

 请你返回你可以参加的 最大 会议数目。

​​​​​​ 

 
 1 <= events.length <= 10^(5) 
 events[i].length == 2 
 1 <= startDay i <= endDay i <= 10^(5)

输入 `[[[1,2],[2,3],[3,4]]]` → `3`

输入 `[[[1,2],[2,3],[3,4],[1,2]]]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 贪心 + 优先队列 | 时间复杂度 O(M log n)，空间复杂度 O(n)。其中 M 和 n 分别为会议的最大结束时间和会议的数量。 |
| Java 2 · Python 2 · C++ 2 | 堆、排序 | 时间 O(nlog n)，空间 O(n) |
| Java 3 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 哈希表 + 贪心 + 优先队列

每天只能参加一场，区间 $[s,e]$ 内任选一天。 $n$ 与天数均可达 $10^5$，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。

我们用一个哈希表 $g$ 记录每个会议的开始和结束时间。键为会议的开始时间，值为一个列表，包含所有在该开始时间开始的会议的结束时间。用两个变量 $l$ 和 $r$ 分别记录会议的最小开始时间和最大结束时间。

对于从小到大每个在 $l$ 到 $r$ 的时间点 $s$，我们需要做以下操作：

1. 从优先队列中移除所有结束时间小于当前时间 $s$ 的会议。
2. 将所有开始时间等于当前时间 $s$ 的会议的结束时间加入优先队列中。
3. 如果优先队列不为空，则取出结束时间最小的会议，累加答案数，并从优先队列中移除该会议。

这样，我们可以确保在每个时间点 $s$，我们都能参加结束时间最早的会议，从而最大化参加的会议数。

```python
class Solution:
    def maxEvents(self, events: list[list[int]]) -> int:
        g = defaultdict(list)
        l, r = inf, 0
        for s, e in events:
            g[s].append(e)
            l = min(l, s)
            r = max(r, e)
        pq = []
        ans = 0
        for s in range(l, r + 1):
            while pq and pq[0] < s:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappop(pq)
            for e in g[s]:
                heappush(pq, e)
            if pq:
                heappop(pq)
                ans += 1
        return ans
```

### 堆、排序

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

### 排序

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

## 手写时容易漏掉

- 按天选最早结束的可参加会议。

## 三语源码与本地验证

Java 类 `LT1353MaximumNumberOfEventsThatCanBeAttended`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `maxEvents`。每种语言的编号与上表一致。

`python3 run.py --id 1353 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2402 会议室 III](<LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [502 IPO](<../04_堆辅助贪心/LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [1834 单线程 CPU](<LT_1834_堆与TopK_单线程_CPU.md>) | 按到达时间排序，再按耗时和编号选任务 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [1642 可以到达的最远建筑](<../04_堆辅助贪心/LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/) · [美国站](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/) · [中文官方正文](https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/solutions/zui-duo-ke-yi-can-jia-de-hui-yi-shu-mu-by-leetcode/)

官方正文列出 方法一：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1353.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1353.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1353_maximum_number_of_events_that_can_be_attended/Solution.java)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 19.39，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
