# LT_0857_堆与TopK_雇佣_K_名工人的最低成本

[Java（3 解）](<LT0857MinimumCostToHireKWorkers.java>) · [Python（1 解）](<lt0857_minimum_cost_to_hire_k_workers.py>) · [C++（1 解）](<LT0857MinimumCostToHireKWorkers.cpp>)

全局 **#0882 / 2000** · **32.22 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 857 · 美国站 857 · Minimum Cost to Hire K Workers · 贪心、数组、排序、堆（优先队列）

## 题意与边界

有 n 名工人。 给定两个数组 quality 和 wage ，其中， quality[i] 表示第 i 名工人的工作质量，其最低期望工资为 wage[i] 。 

 现在我们想雇佣 k 名工人组成一个 工资组 。 在雇佣 一组 k 名工人时，我们必须按照下述规则向他们支付工资： 

 
 对工资组中的每名工人，应当按其工作质量与同组其他工人的工作质量的比例来支付工资。 
 工资组中的每名工人至少应当得到他们的最低期望工资。 
 

 给定整数 k ，返回 组成满足上述条件的付费群体所需的最小金额 。与实际答案误差相差在 10^(-5) 以内的答案将被接受。

n == quality.length == wage.length 
 1 <= k <= n <= 10^(4) 
 1 <= quality[i], wage[i] <= 10^(4)

输入 `[[10,20,5],[70,50,30],2]` → `105.0`

输入 `[[3,1,10,10,1],[4,8,2,2,7],3]` → `30.66667`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是工人数。 |
| Java 2 | 贪心 + Max-堆 | 时间: O(n * (log n + log k)) 空间: O(n) |
| Java 3 | 堆、排序 | 时间 O(sort) + nlog k)，空间 O(n) |

### 贪心 + 优先队列（大根堆）

工资须按同一比率发放且每人不少于期望，选 $k$ 人使总工资最小。比率由团中 $wage/quality$ 的最大值决定。 $n≤ 10^4$，枚举子集不可行。
按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 $k$。每次恰好 $k$ 人时用「当前比率 $×$ 质量之和」更新答案。

我们假设选取了某一个工资组，总工作质量为 $tot$，总支付金额为 `c`。每个工人的工作质量为 $q_i$，工资为 $w_i$。那么，对于此工资组的每个工人，均满足 $c× \frac{q_i}{tot} ≥ w_i$。即 $c≥ tot× \frac{w_i}{q_i}$。

在总工作质量 $tot$ 固定的情况下，支付的金额取决于权重 $\frac{w_i}{q_i}$ 的最大值。

我们可以从小到大枚举权重 $\frac{w_i}{q_i}$ 作为工资组的最大值，此时工资组其他人员只需要在权重小于等于这个值的集合中，选取工作质量最小的 $k-1$ 名工人来组成工资组即可。因此，可以用优先队列（最大堆）维护工作质量最小的 $k-1$ 名工人。

相似题目：

- 1383. 最大的团队表现值

```python
class Solution:
    def mincostToHireWorkers(
        self, quality: list[int], wage: list[int], k: int
    ) -> float:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        t = sorted(zip(quality, wage), key=lambda x: x[1] / x[0])
        ans, tot = inf, 0
        h = []
        for q, w in t:
            tot += q
            heappush(h, -q)
            if len(h) == k:
                ans = min(ans, w / q * tot)
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                tot += heappop(h)
        return ans
```

### 贪心 + Max-堆

Every worker has a minimum wage expectation. If we pay workers proportionally to their quality, the worker with the highest wage-to-quality ratio sets the "rate" for the group. Total cost equals `rate * total_quality`. To minimize cost with a fixed rate, we want workers with the smallest quality values. We sort workers by their rate, then use a max-heap to maintain the k workers with lowest quality seen so far.

### 堆、排序

代码使用双端队列。与首解相比，省去递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

## 手写时容易漏掉

- 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT0857MinimumCostToHireKWorkers`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `mincostToHireWorkers`。每种语言的编号与上表一致。

`python3 run.py --id 857 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |
| [630 课程表 III](<LT_0630_堆与TopK_课程表_III.md>) | 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数 |
| [1167 连接木棍的最低费用](<LT_1167_堆与TopK_连接木棍的最低费用.md>) | 贪心 + 优先队列（小根堆）：合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [2462 雇佣 K 位工人的总代价](<../02_多路归并与调度/LT_2462_堆与TopK_雇佣_K_位工人的总代价.md>) | 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/) · [美国站](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/) · [中文官方正文](https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/solutions/gu-yong-k-ming-gong-ren-de-zui-di-cheng-rsz3t/)

官方正文列出 方法一：贪心 + 优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md) · [Java2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-hire-k-workers.md) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/857.%20Minimum%20Cost%20to%20Hire%20K%20Workers)

公司样本命中 Google、Amazon。F 频率 11.62，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 2.0。
