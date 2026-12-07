# LT_0630_堆与TopK_课程表_III

[Java（1 解）](<LT0630CourseScheduleIII.java>) · [Python（1 解）](<lt0630_course_schedule_iii.py>) · [C++（1 解）](<LT0630CourseScheduleIII.cpp>)

全局 **#0979 / 2000** · **30.57 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 630 · 美国站 630 · Course Schedule III · 贪心、数组、排序、堆（优先队列）

## 题意与边界

这里有 n 门不同的在线课程，按从 1 到 n 编号。给你一个数组 courses ，其中 courses[i] = [duration i , lastDay i ] 表示第 i 门课将会 持续 上 duration i 天课，并且必须在不晚于 lastDay i 的时候完成。 

 你的学期从第 1 天开始。且不能同时修读两门及两门以上的课程。 

 返回你最多可以修读的课程数目。

1 <= courses.length <= 10^(4) 
 1 <= duration i , lastDay i <= 10^(4)

输入 `[[[100,200],[200,1300],[1000,1250],[2000,3200]]]` → `3`

输入 `[[[1,2]]]` → `1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是课程数目。 |

### 贪心 + 优先队列（大根堆）

每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 $n≤ 10^4$ 时不可行。
按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。

我们可以按照课程的结束时间进行升序排序，每次选择结束时间最早的课程进行上课。

如果已选择的课程的总时间 $s$ 超过了当前课程的结束时间 $last$，那么我们就将此前选择的课程中耗时最长的课程去掉，直到能够满足当前课程的结束时间为止。这里我们使用一个优先队列（大根堆） $pq$ 来维护当前已经选择的课程的耗时，每次我们都从优先队列中取出耗时最长的课程进行去除。

最后，优先队列中的元素个数即为我们能够选择的课程数目。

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

## 手写时容易漏掉

- 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT0630CourseScheduleIII`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `scheduleCourse`。每种语言的编号与上表一致。

`python3 run.py --id 630 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2050 并行课程 III](<../../07_图与网格搜索/02_拓扑排序/LT_2050_图与网格搜索_并行课程_III.md>) | 拓扑排序 + 动态规划：课程带先修关系与学时，完成时间为最长依赖链上的学时和。 n \le 5 \times 10^4，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时 |
| [210 课程表 II](<../../07_图与网格搜索/02_拓扑排序/LT_0210_图与网格搜索_课程表_II.md>) | 在无环判断基础上输出一种拓扑序 |
| [207 课程表](<../../07_图与网格搜索/02_拓扑排序/LT_0207_图与网格搜索_课程表.md>) | 有向环判断与无向二分图冲突不同，不能互换模板 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [857 雇佣 K 名工人的最低成本](<LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/course-schedule-iii/) · [美国站](https://leetcode.com/problems/course-schedule-iii/) · [中文官方正文](https://leetcode.cn/problems/course-schedule-iii/solutions/ke-cheng-biao-iii-by-leetcode-solution-yoyz/)

官方正文列出 方法一：优先队列 + 贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0630.Course%20Schedule%20III/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 9.67，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。
