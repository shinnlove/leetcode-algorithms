# LT_2402_堆与TopK_会议室_III

[Java（3 解）](<java/LT2402MeetingRoomsIII.java>) · [Python（2 解）](<python/lt2402_meeting_rooms_iii.py>) · [C++（2 解）](<cpp/LT2402MeetingRoomsIII.cpp>)

全局 **#0336 / 2000** · **49.01 分** · 困难 · 09_堆与TopK / 02_多路归并与调度

中国站 2402 · 美国站 2402 · Meeting Rooms III · 数组、哈希表、排序、模拟、堆（优先队列）

[中国站](https://leetcode.cn/problems/meeting-rooms-iii/) · [美国站](https://leetcode.com/problems/meeting-rooms-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数 n ，共有编号从 0 到 n - 1 的 n 个会议室。

给你一个二维整数数组 meetings ，其中 meetings[i] = [start i , end i ] 表示一场会议将会在 半闭 时间区间 [start i , end i ) 举办。所有 start i 的值 互不相同 。

会议将会按以下方式分配给会议室：

每场会议都会在未占用且编号 最小 的会议室举办。
如果没有可用的会议室，会议将会延期，直到存在空闲的会议室。延期会议的持续时间和原会议持续时间 相同 。
当会议室处于未占用状态时，将会优先提供给原 开始 时间更早的会议。

返回举办最多次会议的房间 编号 。如果存在多个房间满足此条件，则返回编号 最小 的房间。

半闭区间 [a, b) 是 a 和 b 之间的区间， 包括 a 但 不包括 b 。

1 <= n <= 100
1 <= meetings.length <= 10^(5)
meetings[i].length == 2
0 <= start i < end i <= 5 * 10^(5)
start i 的所有值 互不相同

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 2, meetings = [[0,10],[1,5],[2,7],[3,4]]` | `0` |
| 2 | `n = 3, meetings = [[1,20],[2,10],[3,5],[4,9],[6,8]]` | `1` |

空闲会议室只需按编号取最小者，占用中的会议室则按结束时间出队。

## 03 · 先想一个直接做法

$n ≤ 100$、 $m ≤ 10^5$，若每次为会议线性扫描全部会议室找最早空闲者，时间为 $O(mn)$，在上限附近偏紧。

## 04 · 找到瓶颈

会议开始时间互不相同，必须按时间顺序分配。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

$n ≤ 100$、 $m ≤ 10^5$，若每次为会议线性扫描全部会议室找最早空闲者，时间为 $O(mn)$，在上限附近偏紧。会议开始时间互不相同，必须按时间顺序分配。
空闲会议室只需按编号取最小者，占用中的会议室则按结束时间出队。用两个堆分别维护这两类：会议按开始时间排序后，先把已结束的房间归还空闲堆；有空闲则取编号最小者，否则取出最早结束的那间并顺延时长。顺延后的结束时刻等于上一场结束时刻加上会议时长，连续占用可以超过 $2^{31}$，因此该时刻用 $64$ 位整数。

我们定义两个优先队列，分别表示空闲会议室、使用中的会议室。其中：空闲会议室 $idle$ 依据下标排序；而使用中的会议室 $busy$ 依据结束时间、下标排序。

先对会议按照开始时间排序，然后遍历会议，对于每个会议：

- 若有使用中的会议室小于当前等于会议的开始时间，将其加入到空闲会议室队列 $idle$ 中；
- 若当前有空闲会议室，那么在空闲队列 $idle$ 中取出权重最小的会议室，将其加入使用中的队列 $busy$ 中；
- 若当前没有空闲会议室，那么在使用队列 $busy$ 中找出最早结束时间且下标最小的会议室，重新加入使用中的队列 $busy$ 中。

相似题目：

- 1882. 使用服务器处理任务

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 idle 的变化（节选）  [0] → [0,1]。
2. cnt 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 2, meetings = [[0,10],[1,5],[2,7],[3,4]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `meetings.sort(key=lambda x: x[0])` | `meetings=[[0,10],[1,5],[2,7],[3,4]]` | `meetings=[[0,10],[1,5],[2,7],[3,4]]` |
| `heapify(idle)` | `idle=[0,1]` | `idle=[0,1]` |
| `cnt = [0] * n` | `n=2` | `cnt=[0,0]` |
| `cnt[i] += 1` | `cnt[0]=0, i=0` | `cnt[0]=1` |
| `heappush(busy, (e, i))` | `busy=[(10,0)], e=5, i=1` | `busy=[(5,1),(10,0)]` |
| `heappush(busy, (time_end + e - s, i))` | `busy=[(10,0)], time_end=5, e=7` | `busy=[(10,0),(10,1)]` |
| `ans = 0` | — | `ans=0` |
| 返回 `ans` | `n=2, meetings=[[0,10],[1,5],[2,7],[3,4]], ans=0` | `0` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

空闲会议室堆与忙碌结束时间堆协作。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

样例 1 中，观察本行执行后 idle 的变化（节选）  [0] → [0,1]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 为 meetings 选择排序键和方向，考虑相等情况
2. busy、s 满足什么条件时还有元素可处理？
3. 从 idle 获取候选，判断是否同时移除
4. 用 x 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int mostBooked(int n, int[][] meetings) {
        /* TODO 1 · 为 meetings 选择排序键和方向，考虑相等情况 */;
        PriorityQueue<long[]> busy = new PriorityQueue<>(
            (a, b) -> a[0] == b[0] ? Long.compare(a[1], b[1]) : Long.compare(a[0], b[0]));
        PriorityQueue<Integer> idle = new PriorityQueue<>();
        for (int i = 0; i < n; ++i) {
            idle.offer(i);
        }
        int[] cnt = new int[n];
        for (int[] v : meetings) {
            int s = v[0], e = v[1];
            while (/* TODO 2 · busy、s 满足什么条件时还有元素可处理？ */) {
                idle.offer((int) busy.poll()[1]);
            }
            int i = 0;
            if (!idle.isEmpty()) {
                i = /* TODO 3 · 从 idle 获取候选，判断是否同时移除 */;
                busy.offer(new long[] {e, i});
            } else {
                long[] x = busy.poll();
                i = /* TODO 4 · 用 x 选取正确的下标并计算本轮的值 */;
                busy.offer(new long[] {x[0] + e - s, i});
            }
            /* TODO 5 · 更新 cnt[i]，判断该处应增加还是减少 */;
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (/* TODO 6 · cnt、ans、i 如何比较？注意等号归哪一侧 */) {
                ans = i;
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
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);
        PriorityQueue<long[]> busy = new PriorityQueue<>(
            (a, b) -> a[0] == b[0] ? Long.compare(a[1], b[1]) : Long.compare(a[0], b[0]));
        PriorityQueue<Integer> idle = new PriorityQueue<>();
        for (int i = 0; i < n; ++i) {
            idle.offer(i);
        }
        int[] cnt = new int[n];
        for (int[] v : meetings) {
            int s = v[0], e = v[1];
            while (!busy.isEmpty() && busy.peek()[0] <= s) {
                idle.offer((int) busy.poll()[1]);
            }
            int i = 0;
            if (!idle.isEmpty()) {
                i = idle.poll();
                busy.offer(new long[] {e, i});
            } else {
                long[] x = busy.poll();
                i = (int) x[1];
                busy.offer(new long[] {x[0] + e - s, i});
            }
            ++cnt[i];
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (cnt[ans] < cnt[i]) {
                ans = i;
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2402MeetingRoomsIII`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `mostBooked`。各语言的实现编号见第 11 节。

`python3 run.py --id 2402 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2402 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 空闲会议室堆与忙碌结束时间堆协作。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

**改错一处会怎样？** 在 Python 解法 1 中，把 `cnt[ans] < cnt[i]` 改为 `cnt[ans] <= cnt[i]`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `[2,[[0,10],[1,5],[2,7],[3,4]]]`，修改后得到 `1`，参考结果为 `0`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(m (log m + log n))，空间复杂度 O(n + m)。其中 n 和 m 分别为会议室数量和会议数量。 |
| Java 2 · Python 2 · C++ 2 | 排序 + 枚举所有候选 | 时间: O(mlog m + n * m) 空间: O(n) |
| Java 3 | 堆、排序 | 时间 O(sort(meetings))，空间 O(n) |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **排序 + 枚举所有候选**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def mostBooked(self, n: int, meetings: list[list[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        meetings.sort(key=lambda x: x[0])
        busy = []
        idle = list(range(n))
        heapify(idle)
        cnt = [0] * n
        for s, e in meetings:
            while busy and busy[0][0] <= s:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappush(idle, heappop(busy)[1])
            i = 0
            if idle:
                i = heappop(idle)
                heappush(busy, (e, i))
            else:
                time_end, i = heappop(busy)
                heappush(busy, (time_end + e - s, i))
            cnt[i] += 1
        ans = 0
        for i in range(n):
            if cnt[ans] < cnt[i]:
                ans = i
        return ans
```

</details>

<details>
<summary>排序 + 枚举所有候选</summary>

Meetings must be processed in order of their start times. For each meeting, we check rooms in order from `0` to `n - 1`. If a room is free by the meeting's start time, we assign the meeting there. Otherwise, we find the room that becomes free earliest and delay the meeting until that room is available. We track how many meetings each room hosts and return the room with the most meetings, breaking ties by smallest room number.

</details>

<details>
<summary>堆、排序</summary>

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**把条件换成「1834 单线程 CPU」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

按到达时间排序，再按耗时和编号选任务

</details>

## 14 · 英文回答

> I’ll walk through one step of `mostBooked` using the Python version. With `n=2, meetings=[[0,10],[1,5],[2,7],[3,4]], ans=0`, the expression `ans` returns `0`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1834 单线程 CPU](<LT_1834_堆与TopK_单线程_CPU.md>) | 按到达时间排序，再按耗时和编号选任务 |
| [1353 最多可以参加的会议数目](<LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |
| [621 任务调度器](<LT_0621_堆与TopK_任务调度器.md>) | 相同任务有冷却，区分数学计数与实际时间线 |
| [502 IPO](<../04_堆辅助贪心/LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [373 查找和最小的 K 对数字](<LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/meeting-rooms-iii/) · [美国站](https://leetcode.com/problems/meeting-rooms-iii/) · [中文官方正文](https://leetcode.cn/problems/meeting-rooms-iii/solutions/hui-yi-shi-iii-by-leetcode-solution-8pao/)

官方正文列出 方法一：优先队列 + 模拟。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2402.Meeting%20Rooms%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/meeting-rooms-iii.md) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2402.%20Meeting%20Rooms%20III)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 22.56，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 2.0。

</details>
