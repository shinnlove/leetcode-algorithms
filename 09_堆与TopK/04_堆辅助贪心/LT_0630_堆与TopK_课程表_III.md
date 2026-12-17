# LT_0630_堆与TopK_课程表_III

[Java（1 解）](<java/LT0630CourseScheduleIII.java>) · [Python（1 解）](<python/lt0630_course_schedule_iii.py>) · [C++（1 解）](<cpp/LT0630CourseScheduleIII.cpp>)

全局 **#0979 / 2000** · **30.57 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 630 · 美国站 630 · Course Schedule III · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/course-schedule-iii/) · [美国站](https://leetcode.com/problems/course-schedule-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

这里有 n 门不同的在线课程，按从 1 到 n 编号。给你一个数组 courses ，其中 courses[i] = [duration i , lastDay i ] 表示第 i 门课将会 持续 上 duration i 天课，并且必须在不晚于 lastDay i 的时候完成。

你的学期从第 1 天开始。且不能同时修读两门及两门以上的课程。

返回你最多可以修读的课程数目。

1 <= courses.length <= 10^(4)
1 <= duration i , lastDay i <= 10^(4)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `courses = [[100,200],[200,1300],[1000,1250],[2000,3200]]` | `3` |
| 2 | `courses = [[1,2]]` | `1` |

按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。

## 03 · 先想一个直接做法

每门课有时长与截止日期，求最多能上几门。 小规模时可以枚举决策顺序，把最优结果留作对照。

## 04 · 找到瓶颈

按组合搜索在课程数 $n≤ 10^4$ 时不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（大根堆）</summary>

每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 $n≤ 10^4$ 时不可行。
按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。

我们可以按照课程的结束时间进行升序排序，每次选择结束时间最早的课程进行上课。

如果已选择的课程的总时间 $s$ 超过了当前课程的结束时间 $last$，那么我们就将此前选择的课程中耗时最长的课程去掉，直到能够满足当前课程的结束时间为止。这里我们使用一个优先队列（大根堆） $pq$ 来维护当前已经选择的课程的耗时，每次我们都从优先队列中取出耗时最长的课程进行去除。

最后，优先队列中的元素个数即为我们能够选择的课程数目。

**对照 Java 的关键语句**

1. 每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。 按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。
2. 样例 1 中，观察本行执行后 duration 的变化（节选）  100 → 1000 → 200 → 2000。
3. 本轮对 s 的贡献是 duration。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `courses = [[100,200],[200,1300],[1000,1250],[2000,3200]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `courses.sort(key=lambda x: x[1])` | `courses=[[100,200],[200,1300],[1000,1250],…]` | `courses=[[100,200],[1000,1250],[200,1300],…]` |
| `heappush(pq, -duration)` | `pq=[], duration=100` | `pq=[-100]` |
| `s += duration` | `s=0, duration=100` | `s=100` |
| `s += duration` | `s=100, duration=1000` | `s=1100` |
| `s += duration` | `s=1100, duration=200` | `s=1300` |
| `heappush(pq, -duration)` | `pq=[-1000,-100,-200], duration=2000` | `pq=[-2000,-1000,-200,-100]` |
| `s += heappop(pq)` | `s=3300, pq=[-2000,-1000,-200,-100]` | `s=1300` |
| 返回 `len(pq)` | `pq=[-1000,-100,-200]` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

按截止时间依次选课，突然发现来不及了。若只能放弃一门已选或刚加入的课，舍弃哪门最能腾出时间？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（大根堆）**。

每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。 按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 为 courses 选择排序键和方向，考虑相等情况
2. 从 pq 获取候选，判断是否同时移除
3. 由 pq 中保留的元素数推导结果

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int scheduleCourse(int[][] courses) {
        /* TODO 1 · 为 courses 选择排序键和方向，考虑相等情况 */;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        int s = 0;
        for (int[] e : courses) {
            int duration = e[0], last = e[1];
            pq.offer(duration);
            s += duration;
            while (s > last) {
                s -= /* TODO 2 · 从 pq 获取候选，判断是否同时移除 */;
            }
        }
        return /* TODO 3 · 由 pq 中保留的元素数推导结果 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（大根堆）</summary>

```java
class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (a, b) -> a[1] - b[1]);
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        int s = 0;
        for (int[] e : courses) {
            int duration = e[0], last = e[1];
            pq.offer(duration);
            s += duration;
            while (s > last) {
                s -= pq.poll();
            }
        }
        return pq.size();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0630CourseScheduleIII`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `scheduleCourse`。各语言的实现编号见第 11 节。

`python3 run.py --id 630 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 630 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是课程数目。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>贪心 + 优先队列（大根堆） · 补充实现</summary>

```python
class Solution:
    def scheduleCourse(self, courses: list[list[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        courses.sort(key=lambda x: x[1])
        pq = []
        s = 0
        for duration, last in courses:
            heappush(pq, -duration)
            s += duration
            while s > last:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                s += heappop(pq)
        return len(pq)
```

</details>

## 13 · 面试追问

**用堆快速找到局部最优，能证明最终全局最优吗？**

<details>
<summary>展开参考思路</summary>

堆只实现取候选的规则。还要说明局部选择可以替代某个最优解的选择，并保持剩余部分可行。

</details>

## 14 · 英文回答

> I’ll walk through one step of `scheduleCourse` using the Python version. With `pq=[-1000,-100,-200]`, the expression `len(pq)` returns `3`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2050 并行课程 III](<../../07_图与网格搜索/02_拓扑排序/LT_2050_图与网格搜索_并行课程_III.md>) | 拓扑排序 + 动态规划：课程带先修关系与学时，完成时间为最长依赖链上的学时和。 n \le 5 \times 10^4，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时 |
| [210 课程表 II](<../../07_图与网格搜索/02_拓扑排序/LT_0210_图与网格搜索_课程表_II.md>) | 在无环判断基础上输出一种拓扑序 |
| [207 课程表](<../../07_图与网格搜索/02_拓扑排序/LT_0207_图与网格搜索_课程表.md>) | 有向环判断与无向二分图冲突不同，不能互换模板 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [857 雇佣 K 名工人的最低成本](<LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/course-schedule-iii/) · [美国站](https://leetcode.com/problems/course-schedule-iii/) · [中文官方正文](https://leetcode.cn/problems/course-schedule-iii/solutions/ke-cheng-biao-iii-by-leetcode-solution-yoyz/)

官方正文列出 方法一：优先队列 + 贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0630.Course%20Schedule%20III/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 9.67，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

</details>
