# LT_1882_堆与TopK_使用服务器处理任务

[Java（3 解）](<java/LT1882ProcessTasksUsingServers.java>) · [Python（3 解）](<python/lt1882_process_tasks_using_servers.py>) · [C++（3 解）](<cpp/LT1882ProcessTasksUsingServers.cpp>)

全局 **#1656 / 2000** · **21.20 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 1882 · 美国站 1882 · Process Tasks Using Servers · 数组、堆（优先队列）

[中国站](https://leetcode.cn/problems/process-tasks-using-servers/) · [美国站](https://leetcode.com/problems/process-tasks-using-servers/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你两个 下标从 0 开始 的整数数组 servers 和 tasks ，长度分别为 n  和 m  。 servers[i] 是第 i^()  台服务器的 权重 ，而 tasks[j] 是处理第 j^() 项任务 所需要的时间 （单位：秒）。

你正在运行一个仿真系统，在处理完所有任务后，该系统将会关闭。每台服务器只能同时处理一项任务。第 0 项任务在第 0 秒可以开始处理，相应地，第 j 项任务在第 j 秒可以开始处理。处理第 j 项任务时，你需要为它分配一台 权重最小 的空闲服务器。如果存在多台相同权重的空闲服务器，请选择 下标最小 的服务器。如果一台空闲服务器在第 t 秒分配到第 j 项任务，那么在 t + tasks[j] 时它将恢复空闲状态。

如果没有空闲服务器，则必须等待，直到出现一台空闲服务器，并 尽可能早 地处理剩余任务。 如果有多项任务等待分配，则按照 下标递增 的顺序完成分配。

如果同一时刻存在多台空闲服务器，可以同时将多项任务分别分配给它们。

构建长度为 m 的答案数组 ans ，其中 ans[j] 是第 j 项任务分配的服务器的下标。

返回答案数组 ans  。

servers.length == n
tasks.length == m
1 <= n, m <= 2 * 10^(5)
1 <= servers[i], tasks[j] <= 2 * 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `servers = [3,3,2], tasks = [1,2,3,2,1,2]` | `[2,2,0,2,1,2]` |
| 2 | `servers = [5,1,4,3,2], tasks = [2,1,2,4,5,2,1]` | `[1,4,1,4,1,3,2]` |

空闲堆存 $(\text{权重},\text{下标})$，忙碌堆存 $(\text{空闲时刻},\text{权重},\text{下标})$。

## 03 · 先想一个直接做法

任务按时间 $0,1,2,\ldots$ 到达，空闲时选权重最小、下标最小的服务器；若都忙则等最早空闲者。

## 04 · 找到瓶颈

每次线性找服务器为 $O(n)$，任务数达 $10^5$ 不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

任务按时间 $0,1,2,\ldots$ 到达，空闲时选权重最小、下标最小的服务器；若都忙则等最早空闲者。每次线性找服务器为 $O(n)$，任务数达 $10^5$ 不可行。 空闲堆存 $(\text{权重},\text{下标})$，忙碌堆存 $(\text{空闲时刻},\text{权重},\text{下标})$。到第 $j$ 个任务时先把已完成的搬回空闲堆；若仍无空闲，则从忙碌堆取出最早结束者并接上该任务。同一台服务器被连续占用时，空闲时刻是任务时长之和，最大约为 $4× 10^{10}$，因此该字段用 $64$ 位整数。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `servers = [3,3,2], tasks = [1,2,3,2,1,2]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `idle = [(x, i) for i, x in enumerate(servers)]` | `servers=[3,3,2]` | `idle=[(3,0),(3,1),(2,2)]` |
| `heapify(idle)` | `idle=[(3,0),(3,1),(2,2)]` | `idle=[(2,2),(3,1),(3,0)]` |
| `ans.append(i)` | `i=2, ans=[]` | `ans=[2]` |
| `heappush(busy, (j + t, s, i))` | `busy=[(3,2,2)], j=2, t=3` | `busy=[(3,2,2),(5,3,0)]` |
| `ans.append(i)` | `i=2, ans=[2,2,0]` | `ans=[2,2,0,2]` |
| `heappush(idle, (s, i))` | `idle=[], s=2, i=2` | `idle=[(2,2)]` |
| `ans.append(i)` | `i=2, ans=[2,2,0,2,1]` | `ans=[2,2,0,2,1,2]` |
| 返回 `ans` | `servers=[3,3,2], tasks=[1,2,3,2,1,2]` | `[2,2,0,2,1,2]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

到第 $j$ 个任务时先把已完成的搬回空闲堆；若仍无空闲，则从忙碌堆取出最早结束者并接上该任务。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

同一台服务器被连续占用时，空闲时刻是任务时长之和，最大约为 $4× 10^{10}$，因此该字段用 $64$ 位整数。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. a、b 满足什么条件可立即得出结果？
2. 用 a、b 计算本题要求的返回值
3. 向 idle 放入下一个候选，考虑 servers、i
4. busy、j 满足什么条件时还有元素可处理？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        PriorityQueue<int[]> idle = new PriorityQueue<>((a, b) -> {
            if (/* TODO 1 · a、b 满足什么条件可立即得出结果？ */) {
                return a[0] - b[0];
            }
            return /* TODO 2 · 用 a、b 计算本题要求的返回值 */;
        });
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Long.compare(a[0], b[0]);
            }
            if (a[1] != b[1]) {
                return Long.compare(a[1], b[1]);
            }
            return Long.compare(a[2], b[2]);
        });
        for (int i = 0; i < n; i++) {
            /* TODO 3 · 向 idle 放入下一个候选，考虑 servers、i */;
        }
        int m = tasks.length;
        int[] ans = new int[m];
        for (int j = 0; j < m; ++j) {
            int t = tasks[j];
            while (/* TODO 4 · busy、j 满足什么条件时还有元素可处理？ */) {
                long[] p = busy.poll();
                /* TODO 5 · 向 idle 放入下一个候选，考虑 p */;
            }
            if (!idle.isEmpty()) {
                int i = /* TODO 6 · 从 idle 获取候选，判断是否同时移除 */;
                ans[j] = i;
                /* TODO 7 · 向 busy 放入下一个候选，考虑 j、t、servers */;
            } else {
                long[] p = busy.poll();
                int i = (int) p[2];
                ans[j] = i;
                /* TODO 8 · 向 busy 放入下一个候选，考虑 p、t、i */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        PriorityQueue<int[]> idle = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }
            return a[1] - b[1];
        });
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Long.compare(a[0], b[0]);
            }
            if (a[1] != b[1]) {
                return Long.compare(a[1], b[1]);
            }
            return Long.compare(a[2], b[2]);
        });
        for (int i = 0; i < n; i++) {
            idle.offer(new int[] {servers[i], i});
        }
        int m = tasks.length;
        int[] ans = new int[m];
        for (int j = 0; j < m; ++j) {
            int t = tasks[j];
            while (!busy.isEmpty() && busy.peek()[0] <= j) {
                long[] p = busy.poll();
                idle.offer(new int[] {(int) p[1], (int) p[2]});
            }
            if (!idle.isEmpty()) {
                int i = idle.poll()[1];
                ans[j] = i;
                busy.offer(new long[] {(long) j + t, servers[i], i});
            } else {
                long[] p = busy.poll();
                int i = (int) p[2];
                ans[j] = i;
                busy.offer(new long[] {p[0] + t, p[1], i});
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1882ProcessTasksUsingServers`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `assignTasks`。各语言的实现编号见第 11 节。

`python3 run.py --id 1882 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1882 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `j + t` 改为 `j - t`，计算时用反了加减号。本地样例 1 的参数为 `[[3,3,2],[1,2,3,2,1,2]]`，修改后得到 `[2,2,2,2,2,2]`，参考结果为 `[2,2,0,2,1,2]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O((n + m) log n)。其中 n 为服务器的数量， m 为任务的数量。空间复杂度 O(n)。其中 n 和 m 分别为服务器和任务的数量。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 (模拟) | 时间: O(m * n) 空间: |
| Java 3 | 堆 | 时间 O((n + m)log n)，空间 O(n + m) |
| Python 3 | 堆 | 时间复杂度：O(n + mlog n) 或 O((n+m)log n)，其中 n 是 servers 的长度，m 是 tasks 的长度。虽然写了个二重循环，但每个任务至多入堆出堆一次，所以二重循环的循环次数为 O(m)。由于有 n 台服务器，所以堆的大小至多为 n，所以每次入堆出堆的时间复杂度为 O(log n)。初始化 idle 需要 O(n) 或 O(nlog n) 的时间，取决于是否使用了 O(n) 堆化的算法。 空间复杂度：O(n)。 |
| C++ 3 | 堆 | 时间 O(n + mlogn)，空间 O(n) |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **枚举所有候选 (模拟)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def assignTasks(self, servers: list[int], tasks: list[int]) -> list[int]:
        idle = [(x, i) for i, x in enumerate(servers)]
        heapify(idle)
        busy = []
        ans = []
        for j, t in enumerate(tasks):
            while busy and busy[0][0] <= j:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                _, s, i = heappop(busy)
                heappush(idle, (s, i))
            if idle:
                s, i = heappop(idle)
                heappush(busy, (j + t, s, i))
            else:
                w, s, i = heappop(busy)
                heappush(busy, (w + t, s, i))
            ans.append(i)
        return ans
```

</details>

<details>
<summary>枚举所有候选 (模拟)</summary>

We simulate the process step by step. For each task, we advance `time` to when the task becomes available, mark all servers that have finished as available, then pick the best available server (lowest weight, then lowest index). If no server is free, we wait until the earliest one finishes. This direct simulation is easy to understand but slow due to repeated linear scans.

</details>

<details>
<summary>堆</summary>

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>堆</summary>

本题需要维护两类数据：

1. 空闲服务器。我们需要快速找到所有空闲服务器中权重最小的那台，如果有多台权重相同的服务器，取其中下标最小的服务器。这可以用一个最小堆 $idle$ 维护，堆中保存 pair $(服务器权重,服务器下标)$。
2. 繁忙服务器。设当前时刻为 $now$，我们需要快速找到所有完成任务的时刻 $≤ now$ 的繁忙服务器，把这些服务器移至 $idle$。这可以用一个最小堆 $busy$ 维护，堆中保存 pair $(服务器完成任务的时刻,服务器下标)$。

一开始 $now=0$。我们依次处理每个任务，处理 $tasks[i]$ 的流程如下：

1. 更新当前时刻为 $max(now, i)$。
2. 释放 $busy$ 中的完成任务的时刻 $≤ now$ 的所有服务器，移至 $idle$。
3. 如果 $idle$ 仍然为空，那么把当前时刻跳至 $busy$ 的堆顶时刻，重复第二步。这可以保证我们有空闲服务器。
4. 弹出 $idle$ 的堆顶服务器，处理 $tasks[i]$。该任务的完成时刻为 $now + tasks[i]$，把 $(now + tasks[i], i)$ 加到 $busy$ 中。

</details>

<details>
<summary>堆</summary>

完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「2050 并行课程 III」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「并行课程 III」的拓扑排序 + 动态规划，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `assignTasks` using the Python version. With `servers=[3,3,2], tasks=[1,2,3,2,1,2]`, the expression `ans` returns `[2,2,0,2,1,2]`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2050 并行课程 III](<../../07_图与网格搜索/02_拓扑排序/LT_2050_图与网格搜索_并行课程_III.md>) | 题面列出的相似题。对照「并行课程 III」的拓扑排序 + 动态规划，观察输入条件与返回值的变化。 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的优先队列（小根堆）各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的优先队列（小根堆）各自维护什么状态。 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 同一专题。比较「最接近原点的 K 个点」的自定义排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的优先队列（小根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/process-tasks-using-servers/) · [美国站](https://leetcode.com/problems/process-tasks-using-servers/) · [中文官方正文](https://leetcode.cn/problems/process-tasks-using-servers/solutions/process-tasks-using-servers-by-leetcode-rot1m/)

官方正文列出 方法一：优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1882.%20Process%20Tasks%20Using%20Servers) · [Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/243/c/1882.md) · [C++3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/process-tasks-using-servers.cpp)

公司样本命中 Google、Amazon。F 频率 4.60，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
