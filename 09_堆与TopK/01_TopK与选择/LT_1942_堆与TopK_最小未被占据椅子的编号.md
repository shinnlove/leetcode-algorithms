# LT_1942_堆与TopK_最小未被占据椅子的编号

[Java（1 解）](<java/LT1942TheNumberOfTheSmallestUnoccupiedChair.java>) · [Python（2 解）](<python/lt1942_the_number_of_the_smallest_unoccupied_chair.py>) · [C++（2 解）](<cpp/LT1942TheNumberOfTheSmallestUnoccupiedChair.cpp>)

全局 **#1717 / 2000** · **20.65 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 1942 · 美国站 1942 · The Number of the Smallest Unoccupied Chair · 数组、哈希表、堆（优先队列）

[中国站](https://leetcode.cn/problems/the-number-of-the-smallest-unoccupied-chair/) · [美国站](https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

有 n 个朋友在举办一个派对，这些朋友从 0 到 n - 1 编号。派对里有 无数 张椅子，编号为 0 到 infinity 。当一个朋友到达派对时，他会占据 编号最小 且未被占据的椅子。

比方说，当一个朋友到达时，如果椅子 0 ， 1 和 5 被占据了，那么他会占据 2 号椅子。

当一个朋友离开派对时，他的椅子会立刻变成未占据状态。如果同一时刻有另一个朋友到达，可以立即占据这张椅子。

给你一个下标从 0 开始的二维整数数组 times ，其中 times[i] = [arrival i , leaving i ] 表示第 i 个朋友到达和离开的时刻，同时给你一个整数 targetFriend 。所有到达时间 互不相同 。

请你返回编号为 targetFriend 的朋友占据的 椅子编号 。

n == times.length
2 <= n <= 10^(4)
times[i].length == 2
1 <= arrival i < leaving i <= 10^(5)
0 <= targetFriend <= n - 1
每个 arrival i 时刻 互不相同 。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `times = [[1,4],[2,3],[4,6]], targetFriend = 1` | `1` |
| 2 | `times = [[3,10],[1,5],[2,6]], targetFriend = 0` | `2` |

先试算 `smallestChair` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

按到达顺序分配当前最小空椅，离开后椅子归还。若每次扫描全部椅子， $nlog n$ 之外还要线性找空位，常数偏大。

## 04 · 找到瓶颈

空闲椅号与「离开时间、椅号」分别用小根堆维护。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

按到达顺序分配当前最小空椅，离开后椅子归还。若每次扫描全部椅子， $nlog n$ 之外还要线性找空位，常数偏大。 空闲椅号与「离开时间、椅号」分别用小根堆维护。处理到达时先弹出所有已离开者归还椅号，再取堆顶空椅。 目标朋友取到椅号即可停止。排序加堆操作为 $O(n log n)$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `times = [[1,4],[2,3],[4,6]], targetFriend = 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `times[i].append(i)` | `i=0, times[0]=[1,4]` | `times[0]=[1,4,0]` |
| `times[i].append(i)` | `i=1, times[1]=[2,3]` | `times[1]=[2,3,1]` |
| `times.sort()` | `times=[[1,4,0],[2,3,1],[4,6,2]]` | `times=[[1,4,0],[2,3,1],[4,6,2]]` |
| `idle = list(range(n))` | `n=3` | `idle=[0,1,2]` |
| `heapify(idle)` | `idle=[0,1,2]` | `idle=[0,1,2]` |
| `heappush(busy, (leaving, j))` | `busy=[], leaving=4, j=0` | `busy=[(4,0)]` |
| 判断 `i == targetFriend` | `i=1, targetFriend=1` | `True` |
| 返回 `j` | `times=[[1,4,0],[2,3,1],[4,6,2]], targetFriend=1` | `1` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

处理到达时先弹出所有已离开者归还椅号，再取堆顶空椅。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

目标朋友取到椅号即可停止。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 times、i 选取正确的下标并计算本轮的值
2. 为 times 选择排序键和方向，考虑相等情况
3. busy、arrival 满足什么条件时还有元素可处理？
4. 向 idle 放入下一个候选，考虑 busy

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;
        PriorityQueue<Integer> idle = new PriorityQueue<>();
        PriorityQueue<int[]> busy = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < n; ++i) {
            times[i] = /* TODO 1 · 用 times、i 选取正确的下标并计算本轮的值 */;
            idle.offer(i);
        }

        /* TODO 2 · 为 times 选择排序键和方向，考虑相等情况 */;
        for (var e : times) {
            int arrival = e[0], leaving = e[1], i = e[2];
            while (/* TODO 3 · busy、arrival 满足什么条件时还有元素可处理？ */) {
                /* TODO 4 · 向 idle 放入下一个候选，考虑 busy */;
            }
            int j = idle.poll();
            if (/* TODO 5 · i、targetFriend 满足什么条件可立即得出结果？ */) {
                return j;
            }
            busy.offer(new int[] {leaving, j});
        }
        return -1;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;
        PriorityQueue<Integer> idle = new PriorityQueue<>();
        PriorityQueue<int[]> busy = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < n; ++i) {
            times[i] = new int[] {times[i][0], times[i][1], i};
            idle.offer(i);
        }

        Arrays.sort(times, Comparator.comparingInt(a -> a[0]));
        for (var e : times) {
            int arrival = e[0], leaving = e[1], i = e[2];
            while (!busy.isEmpty() && busy.peek()[0] <= arrival) {
                idle.offer(busy.poll()[1]);
            }
            int j = idle.poll();
            if (i == targetFriend) {
                return j;
            }
            busy.offer(new int[] {leaving, j});
        }
        return -1;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1942TheNumberOfTheSmallestUnoccupiedChair`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `smallestChair`。各语言的实现编号见第 11 节。

`python3 run.py --id 1942 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1942 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `i == targetFriend`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　同分时若字典序较小者优先，paris 和 shanghai 争最后一席，应先淘汰 shanghai。主次比较条件都要考虑。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为朋友的个数。 |
| Python 2 · C++ 2 | 堆、排序 | 时间 O(nlogn)，空间 O(n) |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **堆、排序**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def smallestChair(self, times: list[list[int]], targetFriend: int) -> int:
        n = len(times)
        for i in range(n):
            times[i].append(i)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        times.sort()
        idle = list(range(n))
        heapify(idle)
        busy = []
        for arrival, leaving, i in times:
            while busy and busy[0][0] <= arrival:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappush(idle, heappop(busy)[1])
            j = heappop(idle)
            if i == targetFriend:
                return j
            heappush(busy, (leaving, j))
```

</details>

<details>
<summary>堆、排序</summary>

代码使用散列表。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `smallestChair` using the Python version. With `i=1, targetFriend=1`, the condition `i == targetFriend` evaluates to `True`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的优先队列（小根堆）各自维护什么状态。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [2099 找到和最大的长度为 K 的子序列](<LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 同一专题。比较「找到和最大的长度为 K 的子序列」的排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的优先队列（小根堆）各自维护什么状态。 |
| [3092 最高频率的 ID](<LT_3092_堆与TopK_最高频率的_ID.md>) | 同一专题。比较「最高频率的 ID」的哈希表 + 优先队列（大根堆）与本题的优先队列（小根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/the-number-of-the-smallest-unoccupied-chair/) · [美国站](https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/) · [中文官方正文](https://leetcode.cn/problems/the-number-of-the-smallest-unoccupied-chair/solutions/zui-xiao-wei-bei-zhan-ju-yi-zi-de-bian-h-kz2d/)

官方正文列出 方法一：最小堆 + 哈希表、将到达与离开操作按照时间升序排序以方便模拟、双指针模拟。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1942.The%20Number%20of%20the%20Smallest%20Unoccupied%20Chair/README.md) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-number-of-the-smallest-unoccupied-chair.cpp)

公司样本命中 Amazon。F 频率 4.35，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>
