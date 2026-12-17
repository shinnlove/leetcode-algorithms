# LT_1353_堆与TopK_最多可以参加的会议数目

[Java（3 解）](<java/LT1353MaximumNumberOfEventsThatCanBeAttended.java>) · [Python（2 解）](<python/lt1353_maximum_number_of_events_that_can_be_attended.py>) · [C++（2 解）](<cpp/LT1353MaximumNumberOfEventsThatCanBeAttended.cpp>)

全局 **#0360 / 2000** · **47.84 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 1353 · 美国站 1353 · Maximum Number of Events That Can Be Attended · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/) · [美国站](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个数组 events ，其中 events[i] = [startDay i , endDay i ] ，表示会议 i 开始于 startDay i ，结束于 endDay i 。

你可以在满足 startDay i <= d <= endDay i 中的任意一天 d 参加会议 i 。在任意一天 d 中只能参加一场会议。

请你返回你可以参加的 最大 会议数目。

1 <= events.length <= 10^(5)
events[i].length == 2
1 <= startDay i <= endDay i <= 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `events = [[1,2],[2,3],[3,4]]` | `3` |
| 2 | `events = [[1,2],[2,3],[3,4],[1,2]]` | `4` |

先试算 `maxEvents` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

每天只能参加一场，区间 $[s,e]$ 内任选一天。$n$ 与天数均可达 $10^5$，按结束时间排序再暴力占天会偏慢。

## 04 · 找到瓶颈

按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表 + 贪心 + 优先队列</summary>

每天只能参加一场，区间 $[s,e]$ 内任选一天。 $n$ 与天数均可达 $10^5$，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。

我们用一个哈希表 $g$ 记录每个会议的开始和结束时间。键为会议的开始时间，值为一个列表，包含所有在该开始时间开始的会议的结束时间。用两个变量 $l$ 和 $r$ 分别记录会议的最小开始时间和最大结束时间。

对于从小到大每个在 $l$ 到 $r$ 的时间点 $s$，我们需要做以下操作：

1. 从优先队列中移除所有结束时间小于当前时间 $s$ 的会议。
2. 将所有开始时间等于当前时间 $s$ 的会议的结束时间加入优先队列中。
3. 如果优先队列不为空，则取出结束时间最小的会议，累加答案数，并从优先队列中移除该会议。

这样，我们可以确保在每个时间点 $s$，我们都能参加结束时间最早的会议，从而最大化参加的会议数。

**对照 Java 的关键语句**

1. 每天只能参加一场，区间 [s,e] 内任选一天。 n 与天数均可达 10^5，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。
2. 只有第一次遇到键 s 才创建并写入 g，后续操作都复用同一份值。
3. r 是滚动维护的历史最大值。新候选 e 不能改进时保留原值。
4. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [3] → [4]。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `events = [[1,2],[2,3],[3,4]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `g[s].append(e)` | `e=2, g={}, s=1` | `g[1]=[2]` |
| `l = min(l, s)` | `l=inf, s=1` | `l=1` |
| `g[s].append(e)` | `e=3, g={1:[2]}, s=2` | `g[2]=[3]` |
| `r = max(r, e)` | `r=3, e=4` | `r=4` |
| `heappush(pq, e)` | `pq=[], e=2` | `pq=[2]` |
| `ans += 1` | `ans=0` | `ans=1` |
| `ans += 1` | `ans=2` | `ans=3` |
| 返回 `ans` | `events=[[1,2],[2,3],[3,4]], ans=3` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

按天选最早结束的可参加会议。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表 + 贪心 + 优先队列**。

每天只能参加一场，区间 [s,e] 内任选一天。 n 与天数均可达 10^5，按结束时间排序再暴力占天会偏慢。按天扫描：把当日开始的会议结束时间放入小根堆，弹出已过期的，再取出最早结束的一场参加。这样每天都留给剩余期限最短的会议。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 从 l、s 构造候选并选取所需极值
2. 从 r、e 构造候选并选取所需极值
3. pq、s 满足什么条件时还有元素可处理？
4. 向 pq 放入下一个候选，考虑 e

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int maxEvents(int[][] events) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        int l = Integer.MAX_VALUE, r = 0;
        for (int[] event : events) {
            int s = event[0], e = event[1];
            g.computeIfAbsent(s, k -> new ArrayList<>()).add(e);
            l = /* TODO 1 · 从 l、s 构造候选并选取所需极值 */;
            r = /* TODO 2 · 从 r、e 构造候选并选取所需极值 */;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int ans = 0;
        for (int s = l; s <= r; s++) {
            while (/* TODO 3 · pq、s 满足什么条件时还有元素可处理？ */) {
                pq.poll();
            }
            for (int e : g.getOrDefault(s, Arrays.asList())) {
                /* TODO 4 · 向 pq 放入下一个候选，考虑 e */;
            }
            if (!pq.isEmpty()) {
                /* TODO 5 · 从 pq 移除本轮不再需要的元素 */;
                ans++;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表 + 贪心 + 优先队列</summary>

```java
class Solution {
    public int maxEvents(int[][] events) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        int l = Integer.MAX_VALUE, r = 0;
        for (int[] event : events) {
            int s = event[0], e = event[1];
            g.computeIfAbsent(s, k -> new ArrayList<>()).add(e);
            l = Math.min(l, s);
            r = Math.max(r, e);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int ans = 0;
        for (int s = l; s <= r; s++) {
            while (!pq.isEmpty() && pq.peek() < s) {
                pq.poll();
            }
            for (int e : g.getOrDefault(s, Arrays.asList())) {
                pq.offer(e);
            }
            if (!pq.isEmpty()) {
                pq.poll();
                ans++;
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1353MaximumNumberOfEventsThatCanBeAttended`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `maxEvents`。各语言的实现编号见第 11 节。

`python3 run.py --id 1353 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1353 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 按天选最早结束的可参加会议。

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(l, r + 1)` 改为 `range(l, r)`，range 的停止位置不包含在内，这样会改变遍历边界。本地样例 2 的参数为 `[[[1,2],[2,3],[3,4],[1,2]]]`，修改后得到 `3`，参考结果为 `4`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 贪心 + 优先队列 | 时间复杂度 O(M log n)，空间复杂度 O(n)。其中 M 和 n 分别为会议的最大结束时间和会议的数量。 |
| Java 2 · Python 2 · C++ 2 | 堆、排序 | 时间 O(nlog n)，空间 O(n) |
| Java 3 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **哈希表 + 贪心 + 优先队列** 与 **堆、排序**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 + 贪心 + 优先队列 · 补充实现</summary>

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

</details>

<details>
<summary>堆、排序</summary>

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

<details>
<summary>排序</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

## 13 · 面试追问

**把条件换成「2402 会议室 III」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

空闲会议室堆与忙碌结束时间堆协作

</details>

## 14 · 英文回答

> I’ll walk through one step of `maxEvents` using the Python version. With `events=[[1,2],[2,3],[3,4]], ans=3`, the expression `ans` returns `3`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2402 会议室 III](<LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [502 IPO](<../04_堆辅助贪心/LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [1834 单线程 CPU](<LT_1834_堆与TopK_单线程_CPU.md>) | 按到达时间排序，再按耗时和编号选任务 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [1642 可以到达的最远建筑](<../04_堆辅助贪心/LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/) · [美国站](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/) · [中文官方正文](https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended/solutions/zui-duo-ke-yi-can-jia-de-hui-yi-shu-mu-by-leetcode/)

官方正文列出 方法一：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1353.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1353.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1353_maximum_number_of_events_that_can_be_attended/Solution.java)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 19.39，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
