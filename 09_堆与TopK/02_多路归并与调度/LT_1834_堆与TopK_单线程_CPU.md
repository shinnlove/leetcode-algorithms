# LT_1834_堆与TopK_单线程_CPU

[Java（3 解）](<java/LT1834SingleThreadedCpu.java>) · [Python（2 解）](<python/lt1834_single_threaded_cpu.py>) · [C++（2 解）](<cpp/LT1834SingleThreadedCpu.cpp>)

全局 **#0359 / 2000** · **47.88 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 1834 · 美国站 1834 · Single-Threaded CPU · 数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/single-threaded-cpu/) · [美国站](https://leetcode.com/problems/single-threaded-cpu/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个二维数组 tasks ，用于表示 n  项从 0 到 n - 1 编号的任务。其中 tasks[i] = [enqueueTime i , processingTime i ] 意味着第 i^()  项任务将会于 enqueueTime i 时进入任务队列，需要 processingTime i 的时长完成执行。

现有一个单线程 CPU ，同一时间只能执行 最多一项 任务，该 CPU 将会按照下述方式运行：

如果 CPU 空闲，且任务队列中没有需要执行的任务，则 CPU 保持空闲状态。
如果 CPU 空闲，但任务队列中有需要执行的任务，则 CPU 将会选择 执行时间最短 的任务开始执行。如果多个任务具有同样的最短执行时间，则选择下标最小的任务开始执行。
一旦某项任务开始执行，CPU 在 执行完整个任务 前都不会停止。
CPU 可以在完成一项任务后，立即开始执行一项新任务。

返回 CPU 处理任务的顺序。

tasks.length == n
1 <= n <= 10^(5)
1 <= enqueueTime i , processingTime i <= 10^(9)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `tasks = [[1,2],[2,4],[3,2],[4,1]]` | `[0,2,3,1]` |
| 2 | `tasks = [[7,10],[7,12],[7,5],[7,4],[7,2]]` | `[4,3,2,0,1]` |

按入队时间排序，用小根堆存放当前已到达任务的 $(processingTime,index)$。

## 03 · 先想一个直接做法

CPU 空闲时在已到达任务中选处理时间最短、下标最小者，求执行顺序。若每次在全部任务中扫描，单次 $O(n)$，总时间 $O(n^2)$。

## 04 · 找到瓶颈

$n≤ 10^5$，无法通过。

## 05 · 推导算法

<details>
<summary>查看推导 · 排序 + 优先队列（小根堆）</summary>

CPU 空闲时在已到达任务中选处理时间最短、下标最小者，求执行顺序。若每次在全部任务中扫描，单次 $O(n)$，总时间 $O(n^2)$。 $n≤ 10^5$，无法通过。
按入队时间排序，用小根堆存放当前已到达任务的 $(processingTime,index)$。时间跳到下一任务或堆顶任务结束，再把新到达者入堆。堆保证每次取出的即调度规则所选任务。

我们先将任务按照 `enqueueTime` 从小到大排序，接下来用一个优先队列（小根堆）维护当前可执行的任务，队列中的元素为 `(processingTime, index)`，即任务的执行时间和任务的编号。另外用一个变量 $t$ 表示当前时间，初始值为 $0$。

接下来我们模拟任务的执行过程。

如果当前队列为空，说明当前没有可执行的任务，我们将 $t$ 更新为下一个任务的 `enqueueTime` 与当前时间 $t$ 中的较大值。接下来将所有 `enqueueTime` 小于等于 $t$ 的任务加入队列。

然后从队列中取出一个任务，将其编号加入答案数组，然后将 $t$ 更新为当前时间 $t$ 与当前任务的执行时间之和。

循环上述过程，直到队列为空，且所有任务都已经加入过队列。

**对照 Java 的关键语句**

1. t 是滚动维护的历史最大值。新候选 ts[i][0] 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `tasks = [[1,2],[2,4],[3,2],[4,1]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `task.append(i)` | `i=0, task=[1,2]` | `task=[1,2,0]` |
| `tasks.sort()` | `tasks=[[1,2,0],[2,4,1],[3,2,2],[4,1,3]]` | `tasks=[[1,2,0],[2,4,1],[3,2,2],[4,1,3]]` |
| `heappush(q, (tasks[i][1], tasks[i][2]))` | `q=[], tasks[0][1]=2, i=0` | `q=[(2,0)]` |
| `ans.append(j)` | `j=0, ans=[]` | `ans=[0]` |
| `heappush(q, (tasks[i][1], tasks[i][2]))` | `q=[], tasks[1][1]=4, i=1` | `q=[(4,1)]` |
| `t += pt` | `t=3, pt=2` | `t=5` |
| `ans.append(j)` | `j=1, ans=[0,2,3]` | `ans=[0,2,3,1]` |
| 返回 `ans` | `tasks=[[1,2,0],[2,4,1],[3,2,2],[4,1,3]]` | `[0,2,3,1]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

按到达时间排序，再按耗时和编号选任务。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **排序 + 优先队列（小根堆）**。

t 是滚动维护的历史最大值。新候选 ts[i][0] 不能改进时保留原值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 tasks、i 选取正确的下标并计算本轮的值
2. 为 ts 选择排序键和方向，考虑相等情况
3. 从 t、ts、i 构造候选并选取所需极值
4. i、n、ts 满足什么边界关系才继续循环？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] ts = new int[n][3];
        for (int i = 0; i < n; ++i) {
            ts[i] = /* TODO 1 · 用 tasks、i 选取正确的下标并计算本轮的值 */;
        }

        /* TODO 2 · 为 ts 选择排序键和方向，考虑相等情况 */;
        int[] ans = new int[n];
        PriorityQueue<int[]> q
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        int i = 0, t = 0, k = 0;
        while (!q.isEmpty() || i < n) {
            if (q.isEmpty()) {
                t = /* TODO 3 · 从 t、ts、i 构造候选并选取所需极值 */;
            }
            while (/* TODO 4 · i、n、ts 满足什么边界关系才继续循环？ */) {
                q.offer(new int[] {ts[i][1], ts[i][2]});
                ++i;
            }

            int[] p = q.poll();
            ans[k++] = /* TODO 5 · 用 p 选取正确的下标并计算本轮的值 */;
            t += /* TODO 6 · 用 p 计算这一轮的贡献 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 排序 + 优先队列（小根堆）</summary>

```java
class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] ts = new int[n][3];
        for (int i = 0; i < n; ++i) {
            ts[i] = new int[] {tasks[i][0], tasks[i][1], i};
        }

        Arrays.sort(ts, (a, b) -> a[0] - b[0]);
        int[] ans = new int[n];
        PriorityQueue<int[]> q
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        int i = 0, t = 0, k = 0;
        while (!q.isEmpty() || i < n) {
            if (q.isEmpty()) {
                t = Math.max(t, ts[i][0]);
            }
            while (i < n && ts[i][0] <= t) {
                q.offer(new int[] {ts[i][1], ts[i][2]});
                ++i;
            }

            int[] p = q.poll();
            ans[k++] = p[1];
            t += p[0];
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1834SingleThreadedCpu`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `getOrder`。各语言的实现编号见第 11 节。

`python3 run.py --id 1834 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1834 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 按到达时间排序，再按耗时和编号选任务。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 + 优先队列（小根堆） | 时间复杂度 O(n log n)。其中 n 为任务的数量。 |
| Java 2 · Python 2 · C++ 2 | Two Min-Heaps | 时间: O(n log n) 空间: O(n) |
| Java 3 | 堆、排序 | 时间 O(sort)，空间 O(n) |

## 12 · 解法与取舍

先对照 **排序 + 优先队列（小根堆）** 与 **Two Min-Heaps**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>排序 + 优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def getOrder(self, tasks: list[list[int]]) -> list[int]:
        for i, task in enumerate(tasks):
            task.append(i)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        tasks.sort()
        ans = []
        q = []
        n = len(tasks)
        i = t = 0
        while q or i < n:
            if not q:
                t = max(t, tasks[i][0])
            while i < n and tasks[i][0] <= t:
                heappush(q, (tasks[i][1], tasks[i][2]))
                i += 1
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            pt, j = heappop(q)
            ans.append(j)
            t += pt
        return ans
```

</details>

<details>
<summary>Two Min-Heaps</summary>

A single-threaded CPU processes one task at a time. At any moment, we need to know which tasks are available (enqueue time has passed) and pick the one with the shortest processing time. A min-heap efficiently gives us the task with minimum processing time among available tasks. We use two heaps: one for pending tasks (sorted by enqueue time) and one for available tasks (sorted by processing time, then by index).

</details>

<details>
<summary>堆、排序</summary>

代码使用双端队列、显式栈。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**把条件换成「621 任务调度器」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

相同任务有冷却，区分数学计数与实际时间线

</details>

## 14 · 英文回答

> I’ll walk through one step of `getOrder` using the Python version. With `tasks=[[1,2,0],[2,4,1],[3,2,2],[4,1,3]]`, the expression `ans` returns `[0,2,3,1]`.

> I choose a sort key that puts related elements together. I check the tie rule and whether the original positions matter.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [621 任务调度器](<LT_0621_堆与TopK_任务调度器.md>) | 相同任务有冷却，区分数学计数与实际时间线 |
| [2402 会议室 III](<LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [1353 最多可以参加的会议数目](<LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [502 IPO](<../04_堆辅助贪心/LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/single-threaded-cpu/) · [美国站](https://leetcode.com/problems/single-threaded-cpu/) · [中文官方正文](https://leetcode.cn/problems/single-threaded-cpu/solutions/single-threaded-cpu-by-leetcode-solution-suki/)

官方正文列出 方法一：排序 + 优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1834.Single-Threaded%20CPU/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-threaded-cpu.md) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1834.%20Single-Threaded%20CPU)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 19.43，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
