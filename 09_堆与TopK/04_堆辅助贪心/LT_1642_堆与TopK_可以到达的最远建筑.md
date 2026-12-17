# LT_1642_堆与TopK_可以到达的最远建筑

[Java（3 解）](<java/LT1642FurthestBuildingYouCanReach.java>) · [Python（3 解）](<python/lt1642_furthest_building_you_can_reach.py>) · [C++（3 解）](<cpp/LT1642FurthestBuildingYouCanReach.cpp>)

全局 **#0387 / 2000** · **46.53 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 1642 · 美国站 1642 · Furthest Building You Can Reach · 贪心、数组、堆（优先队列）

[中国站](https://leetcode.cn/problems/furthest-building-you-can-reach/) · [美国站](https://leetcode.com/problems/furthest-building-you-can-reach/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 heights ，表示建筑物的高度。另有一些砖块 bricks 和梯子 ladders 。

你从建筑物 0 开始旅程，不断向后面的建筑物移动，期间可能会用到砖块或梯子。

当从建筑物 i 移动到建筑物 i+1 （下标 从 0 开始 ）时：

如果当前建筑物的高度 大于或等于 下一建筑物的高度，则不需要梯子或砖块
如果当前建筑的高度 小于 下一个建筑的高度，您可以使用 一架梯子 或 (h[i+1] - h[i]) 个砖块

如果以最佳方式使用给定的梯子和砖块，返回你可以到达的最远建筑物的下标（下标 从 0 开始 ）。

1 <= heights.length <= 10^(5)
1 <= heights[i] <= 10^(6)
0 <= bricks <= 10^(9)
0 <= ladders <= heights.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `heights = [4,2,7,6,9,14,12], bricks = 5, ladders = 1` | `4` |
| 2 | `heights = [4,12,2,7,3,18,20,3,19], bricks = 10, ladders = 2` | `7` |

用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。

## 03 · 先想一个直接做法

只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 小规模时可以枚举决策顺序，把最优结果留作对照。

## 04 · 找到瓶颈

$n$ 与资源均可达较大规模，需要在线决定。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（小根堆）</summary>

只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 $n$ 与资源均可达较大规模，需要在线决定。
用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。
若全程砖都够，则到达最后一栋。

梯子最好用在高度差较大的地方，因此我们可以将所有的高度差存入优先队列中，每次取出最小的高度差，如果梯子不够用，则用砖块填补，如果砖块不够用，则返回当前位置。

**对照 Java 的关键语句**

1. 只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 n 与资源均可达较大规模，需要在线决定。 用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。 若全程砖都够，则到达最后一栋。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `heights = [4,2,7,6,9,14,12], bricks = 5, ladders = 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `b = heights[i + 1]` | `heights[1]=2, i=0` | `b=2` |
| `b = heights[i + 1]` | `heights[2]=7, i=1` | `b=7` |
| `heappush(h, d)` | `h=[], d=5` | `h=[5]` |
| 判断 `d > 0` | `d=3, heights=[4,2,7,6,9,14,12], bricks=5` | `True` |
| 判断 `len(h) > ladders` | `h=[3,5], ladders=1, heights=[4,2,7,6,9,14,12]` | `True` |
| `bricks -= heappop(h)` | `bricks=5, h=[3,5]` | `bricks=2` |
| 判断 `bricks < 0` | `bricks=-3, heights=[4,2,7,6,9,14,12], ladders=1` | `True` |
| 返回 `i` | `heights=[4,2,7,6,9,14,12], bricks=-3, ladders=1` | `4` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

梯子留给最大的高度差，用堆重新分配。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（小根堆）**。

只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 n 与资源均可达较大规模，需要在线决定。 用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。 若全程砖都够，则到达最后一栋。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 q 放入下一个候选，考虑 d
2. q、ladders 何时满足数量限制或触发边界处理？
3. 从 q 获取候选，判断是否同时移除
4. 用 n 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        int n = heights.length;
        for (int i = 0; i < n - 1; ++i) {
            int a = heights[i], b = heights[i + 1];
            int d = b - a;
            if (d > 0) {
                /* TODO 1 · 向 q 放入下一个候选，考虑 d */;
                if (/* TODO 2 · q、ladders 何时满足数量限制或触发边界处理？ */) {
                    bricks -= /* TODO 3 · 从 q 获取候选，判断是否同时移除 */;
                    if (bricks < 0) {
                        return i;
                    }
                }
            }
        }
        return /* TODO 4 · 用 n 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（小根堆）</summary>

```java
class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        int n = heights.length;
        for (int i = 0; i < n - 1; ++i) {
            int a = heights[i], b = heights[i + 1];
            int d = b - a;
            if (d > 0) {
                q.offer(d);
                if (q.size() > ladders) {
                    bricks -= q.poll();
                    if (bricks < 0) {
                        return i;
                    }
                }
            }
        }
        return n - 1;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1642FurthestBuildingYouCanReach`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `furthestBuilding`。各语言的实现编号见第 11 节。

`python3 run.py --id 1642 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 1642 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 梯子留给最大的高度差，用堆重新分配。

**改错一处会怎样？** 在 Python 解法 1 中，把 `len(h) > ladders` 改为 `len(h) >= ladders`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `[[4,2,7,6,9,14,12],5,1]`，修改后得到 `3`，参考结果为 `4`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 heights 的长度。 |
| Java 2 · Python 2 · C++ 2 | 二分查找 On Buildings | 时间: O(n log ^ 2 n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 二分查找 On Buildings (优化) | 时间: O(n log n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（小根堆）** 与 **二分查找 On Buildings**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def furthestBuilding(self, heights: list[int], bricks: int, ladders: int) -> int:
        h = []
        for i, a in enumerate(heights[:-1]):
            b = heights[i + 1]
            d = b - a
            if d > 0:
                heappush(h, d)
                if len(h) > ladders:
                    # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    bricks -= heappop(h)
                    if bricks < 0:
                        return i
        return len(heights) - 1
```

</details>

<details>
<summary>二分查找 On Buildings</summary>

Instead of checking each building sequentially, we can use binary search to find the furthest reachable building. The key insight is that reachability is monotonic: if we can reach building `i`, we can also reach all buildings before it. This lets us binary search on the answer.

</details>

<details>
<summary>二分查找 On Buildings (优化)</summary>

We can optimize the previous approach by pre-sorting all height differences once instead of sorting repeatedly for each binary search check. By storing differences with their indices and sorting them in descending order, we can efficiently determine for any target building which jumps to cover with ladders (the largest ones) and which to cover with bricks.

</details>

## 13 · 面试追问

**把条件换成「502 IPO」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

按资本解锁项目，再贪心选最大利润

</details>

## 14 · 英文回答

> I’ll walk through one step of `furthestBuilding` using the Python version. With `d=3, heights=[4,2,7,6,9,14,12], bricks=5`, the condition `d > 0` evaluates to `True`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |
| [767 重构字符串](<LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [630 课程表 III](<LT_0630_堆与TopK_课程表_III.md>) | 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数 |
| [1353 最多可以参加的会议数目](<../02_多路归并与调度/LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/furthest-building-you-can-reach/) · [美国站](https://leetcode.com/problems/furthest-building-you-can-reach/) · [官方正文未核实](https://leetcode.com/problems/furthest-building-you-can-reach/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 18.08，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
