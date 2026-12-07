# LT_0871_堆与TopK_最低加油次数

[Java（3 解）](<LT0871MinimumNumberOfRefuelingStops.java>) · [Python（2 解）](<lt0871_minimum_number_of_refueling_stops.py>) · [C++（2 解）](<LT0871MinimumNumberOfRefuelingStops.cpp>)

全局 **#1094 / 2000** · **28.49 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 871 · 美国站 871 · Minimum Number of Refueling Stops · 贪心、数组、动态规划、堆（优先队列）

## 题意与边界

汽车从起点出发驶向目的地，该目的地位于出发位置东面 target 英里处。 

 沿途有加油站，用数组 stations 表示。其中 stations[i] = [position i , fuel i ] 表示第 i 个加油站位于出发位置东面 position i 英里处，并且有 fuel i 升汽油。 

 假设汽车油箱的容量是无限的，其中最初有 startFuel 升燃料。它每行驶 1 英里就会用掉 1 升汽油。当汽车到达加油站时，它可能停下来加油，将所有汽油从加油站转移到汽车中。 

 为了到达目的地，汽车所必要的最低加油次数是多少？如果无法到达目的地，则返回 -1 。 

 注意：如果汽车到达加油站时剩余燃料为 0 ，它仍然可以在那里加油。如果汽车到达目的地时剩余燃料为 0 ，仍然认为它已经到达目的地。

1 <= target, startFuel <= 10^(9) 
 0 <= stations.length <= 500 
 1 <= position i < position i+1 < target 
 1 <= fuel i < 10^(9)

输入 `[1,1,[]]` → `0`

输入 `[100,1,[[10,100]]]` → `-1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示加油站的数量。 |
| Java 2 · Python 2 · C++ 2 | 堆 | 时间 O(nlog n)，空间 O(n) |
| Java 3 | 动态规划 | 时间 O(n^2)，空间 O(n) |

### 贪心 + 优先队列（大根堆）

在加油站选择加油使到达终点的次数最少。 $target$ 很大而站数 $≤ 500$，枚举加油子集可行但偏慢。关键是：走到下一站时若油不够，应补加「已经路过且油量最大」的站。 按位置扫描，把经过的油量放入大根堆；油箱为负就从堆中取出最大油量。堆空仍为负则不可达。终点当作最后一个站。

```python
class Solution:
    def minRefuelStops(
        self, target: int, startFuel: int, stations: list[list[int]]
    ) -> int:
        pq = []
        ans = pre = 0
        stations.append([target, 0])
        for pos, fuel in stations:
            dist = pos - pre
            startFuel -= dist
            while startFuel < 0 and pq:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                startFuel -= heappop(pq)
                ans += 1
            if startFuel < 0:
                return -1
            heappush(pq, -fuel)
            pre = pos
        return ans
```

### 堆

完整实现位于本题的 Python 文件。返回处 `return -1` 给出了这一版最终取值的位置。

### 动态规划

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

## 三语源码与本地验证

Java 类 `LT0871MinimumNumberOfRefuelingStops`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minRefuelStops`。每种语言的编号与上表一致。

`python3 run.py --id 871 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [2233 K 次增加后的最大乘积](<LT_2233_堆与TopK_K_次增加后的最大乘积.md>) | 同一专题。比较「K 次增加后的最大乘积」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-number-of-refueling-stops/) · [美国站](https://leetcode.com/problems/minimum-number-of-refueling-stops/) · [中文官方正文](https://leetcode.cn/problems/minimum-number-of-refueling-stops/solutions/zui-di-jia-you-ci-shu-by-leetcode-soluti-nmga/)

官方正文列出 方法一：动态规划、方法二：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0871.Minimum%20Number%20of%20Refueling%20Stops/README.md) · [C++2 / Java2 / Java3 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops)

公司样本命中 Google、Amazon。F 频率 10.89，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。
