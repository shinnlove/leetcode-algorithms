# LT_0871_堆与TopK_最低加油次数

[Java（3 解）](<java/LT0871MinimumNumberOfRefuelingStops.java>) · [Python（2 解）](<python/lt0871_minimum_number_of_refueling_stops.py>) · [C++（2 解）](<cpp/LT0871MinimumNumberOfRefuelingStops.cpp>)

全局 **#1094 / 2000** · **28.49 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 871 · 美国站 871 · Minimum Number of Refueling Stops · 贪心、数组、动态规划、堆（优先队列）

[中国站](https://leetcode.cn/problems/minimum-number-of-refueling-stops/) · [美国站](https://leetcode.com/problems/minimum-number-of-refueling-stops/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

汽车从起点出发驶向目的地，该目的地位于出发位置东面 target 英里处。

沿途有加油站，用数组 stations 表示。其中 stations[i] = [position i , fuel i ] 表示第 i 个加油站位于出发位置东面 position i 英里处，并且有 fuel i 升汽油。

假设汽车油箱的容量是无限的，其中最初有 startFuel 升燃料。它每行驶 1 英里就会用掉 1 升汽油。当汽车到达加油站时，它可能停下来加油，将所有汽油从加油站转移到汽车中。

为了到达目的地，汽车所必要的最低加油次数是多少？如果无法到达目的地，则返回 -1 。

注意：如果汽车到达加油站时剩余燃料为 0 ，它仍然可以在那里加油。如果汽车到达目的地时剩余燃料为 0 ，仍然认为它已经到达目的地。

1 <= target, startFuel <= 10^(9)
0 <= stations.length <= 500
1 <= position i < position i+1 < target
1 <= fuel i < 10^(9)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `target = 1, startFuel = 1, stations = []` | `0` |
| 2 | `target = 100, startFuel = 1, stations = [[10,100]]` | `-1` |

关键是：走到下一站时若油不够，应补加「已经路过且油量最大」的站。

## 03 · 先想一个直接做法

在加油站选择加油使到达终点的次数最少。 小规模时可以枚举决策顺序，把最优结果留作对照。

## 04 · 找到瓶颈

$target$ 很大而站数 $≤ 500$，枚举加油子集可行但偏慢。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（大根堆）</summary>

在加油站选择加油使到达终点的次数最少。 $target$ 很大而站数 $≤ 500$，枚举加油子集可行但偏慢。关键是：走到下一站时若油不够，应补加「已经路过且油量最大」的站。 按位置扫描，把经过的油量放入大根堆；油箱为负就从堆中取出最大油量。堆空仍为负则不可达。终点当作最后一个站。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `target = 1, startFuel = 1, stations = []`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pq = []` | — | `pq=[]` |
| `ans = pre = 0` | — | `ans=0, pre=0` |
| `stations.append([target, 0])` | `target=1, stations=[]` | `stations=[[1,0]]` |
| 取一项 | `stations=[[1,0]], target=1, startFuel=1` | `pos=1, fuel=0` |
| `dist = pos - pre` | `pos=1, pre=0` | `dist=1` |
| `startFuel -= dist` | `startFuel=1, dist=1` | `startFuel=0` |
| 判断 `startFuel < 0` | `startFuel=0, target=1, stations=[[1,0]]` | `False` |
| `heappush(pq, -fuel)` | `pq=[], fuel=0` | `pq=[0]` |
| `pre = pos` | `pos=1` | `pre=1` |
| 返回 `ans` | `target=1, startFuel=0, stations=[[1,0]]` | `0` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

按位置扫描，把经过的油量放入大根堆；油箱为负就从堆中取出最大油量。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（大根堆）**。

终点当作最后一个站。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. startFuel、pq 满足什么条件时还有元素可处理？
2. 从 pq 获取候选，判断是否同时移除
3. startFuel 满足什么条件可立即得出结果？
4. 向 pq 放入下一个候选，考虑 stations、i

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        int n = stations.length;
        int ans = 0, pre = 0;
        for (int i = 0; i <= n; ++i) {
            int pos = i < n ? stations[i][0] : target;
            int dist = pos - pre;
            startFuel -= dist;
            while (/* TODO 1 · startFuel、pq 满足什么条件时还有元素可处理？ */) {
                startFuel += /* TODO 2 · 从 pq 获取候选，判断是否同时移除 */;
                ++ans;
            }
            if (/* TODO 3 · startFuel 满足什么条件可立即得出结果？ */) {
                return -1;
            }
            if (i < n) {
                /* TODO 4 · 向 pq 放入下一个候选，考虑 stations、i */;
                pre = /* TODO 5 · 用 stations、i 选取正确的下标并计算本轮的值 */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（大根堆）</summary>

```java
class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        int n = stations.length;
        int ans = 0, pre = 0;
        for (int i = 0; i <= n; ++i) {
            int pos = i < n ? stations[i][0] : target;
            int dist = pos - pre;
            startFuel -= dist;
            while (startFuel < 0 && !pq.isEmpty()) {
                startFuel += pq.poll();
                ++ans;
            }
            if (startFuel < 0) {
                return -1;
            }
            if (i < n) {
                pq.offer(stations[i][1]);
                pre = stations[i][0];
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0871MinimumNumberOfRefuelingStops`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minRefuelStops`。各语言的实现编号见第 11 节。

`python3 run.py --id 871 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 871 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `dist = pos - pre` 改为 `dist = pos + pre`，计算时用反了加减号。本地样例 3 的参数为 `[100,10,[[10,60],[20,30],[30,30],[60,40]]]`，修改后得到 `-1`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示加油站的数量。 |
| Java 2 · Python 2 · C++ 2 | 堆 | 时间 O(nlog n)，空间 O(n) |
| Java 3 | 动态规划 | 时间 O(n^2)，空间 O(n) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（大根堆）** 与 **堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（大根堆） · 补充实现</summary>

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

</details>

<details>
<summary>堆</summary>

完整实现位于本题的 Python 文件。返回处 `return -1` 给出了这一版最终取值的位置。

</details>

<details>
<summary>动态规划</summary>

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minRefuelStops` using the Python version. With `startFuel=0, target=1, stations=[[1,0]]`, the condition `startFuel < 0` evaluates to `False`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [2233 K 次增加后的最大乘积](<LT_2233_堆与TopK_K_次增加后的最大乘积.md>) | 同一专题。比较「K 次增加后的最大乘积」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/minimum-number-of-refueling-stops/) · [美国站](https://leetcode.com/problems/minimum-number-of-refueling-stops/) · [中文官方正文](https://leetcode.cn/problems/minimum-number-of-refueling-stops/solutions/zui-di-jia-you-ci-shu-by-leetcode-soluti-nmga/)

官方正文列出 方法一：动态规划、方法二：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0871.Minimum%20Number%20of%20Refueling%20Stops/README.md) · [C++2 / Java2 / Java3 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/871.%20Minimum%20Number%20of%20Refueling%20Stops)

公司样本命中 Google、Amazon。F 频率 10.89，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>
