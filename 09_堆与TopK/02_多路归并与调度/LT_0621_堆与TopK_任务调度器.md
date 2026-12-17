# LT_0621_堆与TopK_任务调度器

[Java（3 解）](<java/LT0621TaskScheduler.java>) · [Python（3 解）](<python/lt0621_task_scheduler.py>) · [C++（3 解）](<cpp/LT0621TaskScheduler.cpp>)

全局 **#0216 / 2000** · **57.00 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 621 · 美国站 621 · Task Scheduler · 贪心、数组、哈希表、计数、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/task-scheduler/) · [美国站](https://leetcode.com/problems/task-scheduler/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个用字符数组 tasks 表示的 CPU 需要执行的任务列表，用字母 A 到 Z 表示，以及一个冷却时间 n 。每个周期或时间间隔允许完成一项任务。任务可以按任何顺序完成，但有一个限制：两个 相同种类 的任务之间必须有长度为 n 的冷却时间。

返回完成所有任务所需要的 最短时间间隔 。

1 <= tasks.length <= 10^(4)
tasks[i] 是大写英文字母
0 <= n <= 100

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `tasks = ["A","A","A","B","B","B"], n = 2` | `8` |
| 2 | `tasks = ["A","C","A","B","D","B"], n = 1` | `6` |

A、B 各执行 3 次，冷却期为 2。一种安排为 A、B、空闲、A、B、空闲、A、B，最少需要 8 个时隙。

## 03 · 先想一个直接做法

尝试每个时刻能运行的任务，记录每类任务最近执行的时间。若没有可运行任务就插入空闲，比较所有调度的长度。

## 04 · 找到瓶颈

枚举任务顺序会反复尝试大量等价排列。只求最短时长时，最高次数和达到该次数的任务种类就能给出冷却限制。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 构造</summary>

相同任务之间至少间隔 $n$，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。
次数最多的任务决定「框架」： $(x-1)$ 个完整间隔加上最后一批 $s$ 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 $max(m, (x-1)(n+1)+s)$。

不妨设 $m$ 是任务的个数，统计每种任务出现的次数，记录在数组 `cnt` 中。

假设出现次数最多的任务为 `A`，出现次数为 $x$，则至少需要 $(x-1)×(n+1) + 1$ 个时间单位才能安排完所有任务。如果出现次数最多的任务有 $s$ 个，则需要再加上出现次数最多的任务的个数。

答案是 $max ((x-1) ×(n+1)+s, m)$。

**对照 Java 的关键语句**

1. 相同任务之间至少间隔 n，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。 次数最多的任务决定「框架」： (x-1) 个完整间隔加上最后一批 s 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 \max(m, (x-1)(n+1)+s)。
2. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `tasks = ["A","A","A","B","B","B"], n = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `cnt = Counter(tasks)` | `tasks=["A","A","A","B","B","B"]` | `cnt={"A":3,"B":3}` |
| `x = max(cnt.values())` | `cnt={"A":3,"B":3}` | `x=3` |
| `s = sum((v == x for v in cnt.values()))` | `x=3, cnt={"A":3,"B":3}` | `s=2` |
| 返回 `max(len(tasks), (x - 1) * (n + 1) + s)` | `tasks=["A","A","A","B","B","B"], n=2, x=3` | `8` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

设最高频次为 x、并列最高的种类为 s。前 x−1 轮至少各占 n+1 个时隙，最后还需容纳 s 个并列最高频任务。总时长也不可能短于实际任务数。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 构造**。

相同任务之间至少间隔 n，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。 次数最多的任务决定「框架」： (x-1) 个完整间隔加上最后一批 s 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 \max(m, (x-1)(n+1)+s)。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 从 x、cnt、c 构造候选并选取所需极值
2. v、x 满足什么条件才执行下面的操作？
3. 从 tasks、x、n、s 构造候选并选取所需极值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] cnt = new int[26];
        int x = 0;
        for (char c : tasks) {
            c -= 'A';
            ++cnt[c];
            x = /* TODO 1 · 从 x、cnt、c 构造候选并选取所需极值 */;
        }
        int s = 0;
        for (int v : cnt) {
            if (/* TODO 2 · v、x 满足什么条件才执行下面的操作？ */) {
                ++s;
            }
        }
        return /* TODO 3 · 从 tasks、x、n、s 构造候选并选取所需极值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 构造</summary>

```java
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] cnt = new int[26];
        int x = 0;
        for (char c : tasks) {
            c -= 'A';
            ++cnt[c];
            x = Math.max(x, cnt[c]);
        }
        int s = 0;
        for (int v : cnt) {
            if (v == x) {
                ++s;
            }
        }
        return Math.max(tasks.length, (x - 1) * (n + 1) + s);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0621TaskScheduler`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `leastInterval`。各语言的实现编号见第 11 节。

`python3 run.py --id 621 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 621 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 相同任务有冷却，区分数学计数与实际时间线。

**改错一处会怎样？** 在 Python 解法 1 中，把 `max(len(tasks), (x - 1) * (n + 1) + s)` 改为 `min(len(tasks), (x - 1) * (n + 1) + s)`，这里需要保留较大的候选值。本地样例 1 的参数为 `[["A","A","A","B","B","B"],2]`，修改后得到 `6`，参考结果为 `8`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 构造 | 时间复杂度 O(m+／\Sigma／)。其中 ／\Sigma／ 是任务的种类数。 |
| Java 2 · Python 2 · C++ 2 | Max-堆 | 时间: O(m) 空间: O(1) since we have at most 26 different characters. |
| Java 3 · Python 3 · C++ 3 | 贪心 | 时间: O(m) 空间: O(1) since we have at most 26 different characters. |

## 12 · 解法与取舍

先对照 **贪心 + 构造** 与 **Max-堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 构造 · 补充实现</summary>

```python
class Solution:
    def leastInterval(self, tasks: list[str], n: int) -> int:
        cnt = Counter(tasks)
        x = max(cnt.values())
        s = sum(v == x for v in cnt.values())
        return max(len(tasks), (x - 1) * (n + 1) + s)
```

</details>

<details>
<summary>Max-堆</summary>

We always want to run the task that still has the most remaining occurrences, because those are the hardest to fit into the schedule (they need more slots with cooldown gaps).

So we:

- Keep a max-heap of tasks by their remaining count (most frequent on top).
- At each time unit, we take the most frequent available task and run it.
- After running a task, it goes into a cooldown queue with the time when it will be available again (current time + `n`).
- When a task’s cooldown finishes, we push it back into the heap so it can be scheduled again.
- If the heap is empty but s…

</details>

<details>
<summary>贪心</summary>

Instead of simulating the whole schedule, we can think in terms of slots:

- Let `maxf` be the maximum frequency of any task (e.g., if `A` appears 5 times, `B` 3 times, then `maxf = 5`).
- Imagine placing all copies of the most frequent task in a row:

 `A _ _ A _ _ A _ _ A _ _ A`

- There are `maxf - 1` gaps between these most frequent tasks.
- Each gap must be at least size `n` to satisfy the cooldown.
- So initial idle slots needed = `(maxf - 1) * n`.

Now, we try to fill these idle slots using other tasks:

</details>

## 13 · 面试追问

**为什么还要和任务总数取最大值？**

<details>
<summary>展开参考思路</summary>

其他任务可能填满冷却间隔后仍有剩余。比如 A、B、C 都执行两次，冷却期为 1，公式得到 5，但实际有 6 次执行，按 ABCABC 排列恰好需要 6 格。

</details>

## 14 · 英文回答

> I count the maximum frequency and how many task types share it. The cooldown bound comes from the gaps between repetitions and the final group of tied tasks. I take the larger of this bound and the total task count.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1834 单线程 CPU](<LT_1834_堆与TopK_单线程_CPU.md>) | 按到达时间排序，再按耗时和编号选任务 |
| [2402 会议室 III](<LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [373 查找和最小的 K 对数字](<LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [1353 最多可以参加的会议数目](<LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/task-scheduler/) · [美国站](https://leetcode.com/problems/task-scheduler/) · [中文官方正文](https://leetcode.cn/problems/task-scheduler/solutions/ren-wu-diao-du-qi-by-leetcode-solution-ur9w/)

官方正文列出 方法一：模拟、方法二：构造。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 28.55，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
