# LT_0502_堆与TopK_IPO

[Java（2 解）](<java/LT0502IPO.java>) · [Python（2 解）](<python/lt0502_ipo.py>) · [C++（2 解）](<cpp/LT0502IPO.cpp>)

全局 **#0257 / 2000** · **53.72 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 502 · 美国站 502 · IPO · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/ipo/) · [美国站](https://leetcode.com/problems/ipo/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

假设 力扣（LeetCode）即将开始 IPO 。为了以更高的价格将股票卖给风险投资公司，力扣 希望在 IPO 之前开展一些项目以增加其资本。 由于资源有限，它只能在 IPO 之前完成最多 k 个不同的项目。帮助 力扣 设计完成最多 k 个不同项目后得到最大总资本的方式。

给你 n 个项目。对于每个项目 i ，它都有一个纯利润 profits[i] ，和启动该项目需要的最小资本 capital[i] 。

最初，你的资本为 w 。当你完成一个项目时，你将获得纯利润，且利润将被添加到你的总资本中。

总而言之，从给定项目中选择 最多 k 个不同项目的列表，以 最大化最终资本 ，并输出最终可获得的最多资本。

答案保证在 32 位有符号整数范围内。

1 <= k <= 10^(5)
0 <= w <= 10^(9)
n == profits.length
n == capital.length
1 <= n <= 10^(5)
0 <= profits[i] <= 10^(4)
0 <= capital[i] <= 10^(9)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]` | `4` |
| 2 | `k = 3, w = 0, profits = [1,2,3], capital = [0,1,2]` | `6` |

初始资金为 0，只能先完成门槛为 0、利润为 1 的项目。此时另外两个项目都能做，最后一次机会选择利润 3，最终资金为 4。

## 03 · 先想一个直接做法

每轮遍历所有尚未完成的项目，找出当前资金能启动且利润最高的一个，直到做满 k 个或无项目可做。

## 04 · 找到瓶颈

每轮重扫会多次检查同一批门槛。资金不会下降，可以按门槛从低到高把项目一次性转入可选集合，再从其中取出最高利润。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（双堆）</summary>

每次在资本允许的项目中选利润最大者，共做 $k$ 次。若每次扫描全部项目， $O(kn)$ 在 $n,k ≤ 10^5$ 下偏慢。
资本门槛只升不降，因此可先按启动资本建小根堆；当前资本够格的项目再进入按利润排序的大根堆。每次从大根堆取出最大利润并更新资本。两个堆保证「刚解锁」与「最优可选」都是堆顶操作，总复杂度受排序与堆操作支配。

将每个项目放入优先队列 $q_1$ 中，按照启动资本从小到大排序。如果堆顶元素启动资本不超过当前已有的资金，则循环弹出，放入另一个优先队列 $q_2$ 中，按照纯利润从大到小排序。取出当前利润最大的项目，将其纯利润加入到当前资金中，重复上述操作 $k$ 次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `h1 = [(c, p) for c, p in zip(capital, profits)]` | `capital=[0,1,1], profits=[1,2,3]` | `h1=[(0,1),(1,2),(1,3)]` |
| `heapify(h1)` | `h1=[(0,1),(1,2),(1,3)]` | `h1=[(0,1),(1,2),(1,3)]` |
| `heappush(h2, -heappop(h1)[1])` | `h2=[], h1=[(0,1),(1,2),(1,3)]` | `h2=[-1]` |
| `w -= heappop(h2)` | `w=0, h2=[-1]` | `w=1` |
| `k -= 1` | `k=2` | `k=1` |
| `heappush(h2, -heappop(h1)[1])` | `h2=[-2], h1=[(1,3)]` | `h2=[-3,-2]` |
| `w -= heappop(h2)` | `w=1, h2=[-3,-2]` | `w=4` |
| 返回 `w` | `k=0, w=4, profits=[1,2,3]` | `4` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

启动资金只用来判断能不能做，完成项目后直接把净利润加到现有资金上。小顶堆回答谁刚刚满足门槛，大顶堆回答已满足门槛的项目里谁最赚钱。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（双堆）**。

两个堆保证「刚解锁」与「最优可选」都是堆顶操作，总复杂度受排序与堆操作支配。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 q1 放入下一个候选，考虑 capital、i、profits
2. q1、w 满足什么条件时还有元素可处理？
3. 从 q2 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = capital.length;
        PriorityQueue<int[]> q1 = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < n; ++i) {
            /* TODO 1 · 向 q1 放入下一个候选，考虑 capital、i、profits */;
        }
        PriorityQueue<Integer> q2 = new PriorityQueue<>((a, b) -> b - a);
        while (k-- > 0) {
            while (/* TODO 2 · q1、w 满足什么条件时还有元素可处理？ */) {
                q2.offer(q1.poll()[1]);
            }
            if (q2.isEmpty()) {
                break;
            }

            w += /* TODO 3 · 从 q2 获取候选，判断是否同时移除 */;
        }
        return w;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（双堆）</summary>

```java
class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = capital.length;
        PriorityQueue<int[]> q1 = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < n; ++i) {
            q1.offer(new int[] {capital[i], profits[i]});
        }
        PriorityQueue<Integer> q2 = new PriorityQueue<>((a, b) -> b - a);
        while (k-- > 0) {
            while (!q1.isEmpty() && q1.peek()[0] <= w) {
                q2.offer(q1.poll()[1]);
            }
            if (q2.isEmpty()) {
                break;
            }

            w += q2.poll();
        }
        return w;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0502IPO`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `findMaximizedCapital`。各语言的实现编号见第 11 节。

`python3 run.py --id 502 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 502 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 按资本解锁项目，再贪心选最大利润。

启动资金只用来判断能不能做，完成项目后直接把净利润加到现有资金上。小顶堆回答谁刚刚满足门槛，大顶堆回答已满足门槛的项目里谁最赚钱。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（双堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为项目数。 |
| Java 2 · Python 2 · C++ 2 | 排序 + Max-堆 | 时间: O(n log n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（双堆）** 与 **排序 + Max-堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（双堆） · 补充实现</summary>

```python
class Solution:
    def findMaximizedCapital(
        self, k: int, w: int, profits: list[int], capital: list[int]
    ) -> int:
        h1 = [(c, p) for c, p in zip(capital, profits)]
        heapify(h1)
        h2 = []
        while k:
            while h1 and h1[0][0] <= w:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappush(h2, -heappop(h1)[1])
            if not h2:
                break
            w -= heappop(h2)
            k -= 1
        return w
```

</details>

<details>
<summary>排序 + Max-堆</summary>

Instead of using a min-heap for capital, we can simply sort the projects by their capital requirements upfront. A pointer then tracks which projects have become affordable. As capital grows, we advance this pointer and push newly affordable project profits into a max-heap. This avoids repeated heap operations on the capital side and is often faster in practice due to better cache performance from the sorted array traversal.

</details>

## 13 · 面试追问

**可选利润堆为空时，为什么可以直接结束？**

<details>
<summary>展开参考思路</summary>

尚未转入的项目都要求更高的启动资金。没有可执行的项目，资金就不会继续增加，下一轮也无法解锁新项目。

</details>

## 14 · 英文回答

> I use a min-heap for capital requirements and a max-heap for affordable profits. Choosing the largest available profit gives me at least as much capital for the next round as any other feasible choice.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1353 最多可以参加的会议数目](<../02_多路归并与调度/LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [767 重构字符串](<LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [2402 会议室 III](<../02_多路归并与调度/LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/ipo/) · [美国站](https://leetcode.com/problems/ipo/) · [中文官方正文](https://leetcode.cn/problems/ipo/solutions/ipo-by-leetcode-solution-89zm/)

官方正文列出 方法一：利用堆的贪心算法。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0502.IPO/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ipo.md)

公司样本命中 Google、Amazon、Meta。F 频率 15.82，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 2.0。

</details>
