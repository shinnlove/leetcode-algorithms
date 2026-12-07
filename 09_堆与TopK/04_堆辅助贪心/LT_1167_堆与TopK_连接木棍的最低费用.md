# LT_1167_堆与TopK_连接木棍的最低费用

[Java（1 解）](<LT1167MinimumCostToConnectSticks.java>) · [Python（1 解）](<lt1167_minimum_cost_to_connect_sticks.py>) · [C++（1 解）](<LT1167MinimumCostToConnectSticks.cpp>)

全局 **#0938 / 2000** · **31.23 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 1167 · 美国站 1167 · Minimum Cost to Connect Sticks · 贪心、数组、堆（优先队列）

## 题意与边界

你有一些长度为正整数的木棍。这些长度以数组<meta charset="UTF-8" /> sticks 的形式给出，<meta charset="UTF-8" /> sticks[i] 是第 i 个木棍的长度。 

 你可以通过支付 x + y 的成本将任意两个长度为 x 和 y 的木棍连接成一个木棍。你必须连接所有的木棍，直到剩下一个木棍。 

 返回以这种方式将所有给定的木棍连接成一个木棍的 最小成本 。

1 <= sticks.length <= 10^(4) 
 1 <= sticks[i] <= 10^(4)

输入 `[[2,4,3]]` → `14`

输入 `[[1,8,3,5]]` → `30`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 sticks 的长度。 |

### 贪心 + 优先队列（小根堆）

合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用。

我们可以使用贪心的思路，每次选择最短的两根棍子进行拼接，这样可以保证拼接的代价最小。

因此，我们可以使用优先队列（小根堆）来维护当前棍子的长度，每次从优先队列中取出两根棍子进行拼接，再将拼接后的棍子放回优先队列中，直到优先队列中只剩下一根棍子为止。

```python
class Solution:
    def connectSticks(self, sticks: list[int]) -> int:
        heapify(sticks)
        ans = 0
        while len(sticks) > 1:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            z = heappop(sticks) + heappop(sticks)
            ans += z
            heappush(sticks, z)
        return ans
```

## 手写时容易漏掉

- 贪心 + 优先队列（小根堆）：合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用。

## 三语源码与本地验证

Java 类 `LT1167MinimumCostToConnectSticks`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `connectSticks`。每种语言的编号与上表一致。

`python3 run.py --id 1167 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1000 合并石头的最低成本](<../../11_动态规划/07_区间与树形DP/LT_1000_动态规划_合并石头的最低成本.md>) | 动态规划（区间 DP）+ 前缀和：枚举所有合并顺序可以给出答案，但 n \le 30 时合法划分的数量随区间长度迅速增长，无法在时限内穷尽。任意一次操作只作用于连续 K 堆，因此真正决定代价的是「某一段最终并成若干堆」这一子问题，而同一区间会被许多顺序重复计算 |
| [857 雇佣 K 名工人的最低成本](<LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k |
| [2462 雇佣 K 位工人的总代价](<../02_多路归并与调度/LT_2462_堆与TopK_雇佣_K_位工人的总代价.md>) | 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充 |
| [630 课程表 III](<LT_0630_堆与TopK_课程表_III.md>) | 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数 |
| [2551 将珠子放入背包中](<../01_TopK与选择/LT_2551_堆与TopK_将珠子放入背包中.md>) | 问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-cost-to-connect-sticks/) · [美国站](https://leetcode.com/problems/minimum-cost-to-connect-sticks/) · [官方正文未核实](https://leetcode.com/problems/minimum-cost-to-connect-sticks/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1167.Minimum%20Cost%20to%20Connect%20Sticks/README.md)

公司样本命中 Google、Amazon。F 频率 8.63，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
