# LT_0621_堆与TopK_任务调度器

[Java（3 解）](<LT0621TaskScheduler.java>) · [Python（3 解）](<lt0621_task_scheduler.py>) · [C++（3 解）](<LT0621TaskScheduler.cpp>)

全局 **#0216 / 2000** · **57.00 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 621 · 美国站 621 · Task Scheduler · 贪心、数组、哈希表、计数、排序、堆（优先队列）

## 题意与边界

给你一个用字符数组 tasks 表示的 CPU 需要执行的任务列表，用字母 A 到 Z 表示，以及一个冷却时间 n 。每个周期或时间间隔允许完成一项任务。任务可以按任何顺序完成，但有一个限制：两个 相同种类 的任务之间必须有长度为 n 的冷却时间。 

 返回完成所有任务所需要的 最短时间间隔 。

1 <= tasks.length <= 10^(4) 
 tasks[i] 是大写英文字母 
 0 <= n <= 100

输入 `[["A","A","A","B","B","B"],2]` → `8`

输入 `[["A","C","A","B","D","B"],1]` → `6`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 构造 | 时间复杂度 O(m+／\Sigma／)。其中 ／\Sigma／ 是任务的种类数。 |
| Java 2 · Python 2 · C++ 2 | Max-堆 | 时间: O(m) 空间: O(1) since we have at most 26 different characters. |
| Java 3 · Python 3 · C++ 3 | 贪心 | 时间: O(m) 空间: O(1) since we have at most 26 different characters. |

### 贪心 + 构造

相同任务之间至少间隔 $n$，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。
次数最多的任务决定「框架」： $(x-1)$ 个完整间隔加上最后一批 $s$ 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 $max(m, (x-1)(n+1)+s)$。

不妨设 $m$ 是任务的个数，统计每种任务出现的次数，记录在数组 `cnt` 中。

假设出现次数最多的任务为 `A`，出现次数为 $x$，则至少需要 $(x-1)×(n+1) + 1$ 个时间单位才能安排完所有任务。如果出现次数最多的任务有 $s$ 个，则需要再加上出现次数最多的任务的个数。

答案是 $max ((x-1) ×(n+1)+s, m)$。

```python
class Solution:
    def leastInterval(self, tasks: list[str], n: int) -> int:
        cnt = Counter(tasks)
        x = max(cnt.values())
        s = sum(v == x for v in cnt.values())
        return max(len(tasks), (x - 1) * (n + 1) + s)
```

### Max-堆

We always want to run the task that still has the most remaining occurrences, because those are the hardest to fit into the schedule (they need more slots with cooldown gaps).

So we:

- Keep a max-heap of tasks by their remaining count (most frequent on top).
- At each time unit, we take the most frequent available task and run it.
- After running a task, it goes into a cooldown queue with the time when it will be available again (current time + `n`).
- When a task’s cooldown finishes, we push it back into the heap so it can be scheduled again.
- If the heap is empty but s…

### 贪心

Instead of simulating the whole schedule, we can think in terms of slots:

- Let `maxf` be the maximum frequency of any task (e.g., if `A` appears 5 times, `B` 3 times, then `maxf = 5`).
- Imagine placing all copies of the most frequent task in a row:

 `A _ _ A _ _ A _ _ A _ _ A`

- There are `maxf - 1` gaps between these most frequent tasks.
- Each gap must be at least size `n` to satisfy the cooldown.
- So initial idle slots needed = `(maxf - 1) * n`.

Now, we try to fill these idle slots using other tasks:

## 手写时容易漏掉

- 相同任务有冷却，区分数学计数与实际时间线。

## 三语源码与本地验证

Java 类 `LT0621TaskScheduler`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `leastInterval`。每种语言的编号与上表一致。

`python3 run.py --id 621 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1834 单线程 CPU](<LT_1834_堆与TopK_单线程_CPU.md>) | 按到达时间排序，再按耗时和编号选任务 |
| [2402 会议室 III](<LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [373 查找和最小的 K 对数字](<LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [1353 最多可以参加的会议数目](<LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/task-scheduler/) · [美国站](https://leetcode.com/problems/task-scheduler/) · [中文官方正文](https://leetcode.cn/problems/task-scheduler/solutions/ren-wu-diao-du-qi-by-leetcode-solution-ur9w/)

官方正文列出 方法一：模拟、方法二：构造。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 28.55，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
