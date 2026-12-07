# LT_0502_堆与TopK_IPO

[Java（2 解）](<LT0502IPO.java>) · [Python（2 解）](<lt0502_ipo.py>) · [C++（2 解）](<LT0502IPO.cpp>)

全局 **#0257 / 2000** · **53.72 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 502 · 美国站 502 · IPO · 贪心、数组、排序、堆（优先队列）

## 题意与边界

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

输入 `[2,0,[1,2,3],[0,1,1]]` → `4`

输入 `[3,0,[1,2,3],[0,1,2]]` → `6`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（双堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为项目数。 |
| Java 2 · Python 2 · C++ 2 | 排序 + Max-堆 | 时间: O(n log n) 空间: O(n) |

### 贪心 + 优先队列（双堆）

每次在资本允许的项目中选利润最大者，共做 $k$ 次。若每次扫描全部项目， $O(kn)$ 在 $n,k ≤ 10^5$ 下偏慢。
资本门槛只升不降，因此可先按启动资本建小根堆；当前资本够格的项目再进入按利润排序的大根堆。每次从大根堆取出最大利润并更新资本。两个堆保证「刚解锁」与「最优可选」都是堆顶操作，总复杂度受排序与堆操作支配。

将每个项目放入优先队列 $q_1$ 中，按照启动资本从小到大排序。如果堆顶元素启动资本不超过当前已有的资金，则循环弹出，放入另一个优先队列 $q_2$ 中，按照纯利润从大到小排序。取出当前利润最大的项目，将其纯利润加入到当前资金中，重复上述操作 $k$ 次。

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

### 排序 + Max-堆

Instead of using a min-heap for capital, we can simply sort the projects by their capital requirements upfront. A pointer then tracks which projects have become affordable. As capital grows, we advance this pointer and push newly affordable project profits into a max-heap. This avoids repeated heap operations on the capital side and is often faster in practice due to better cache performance from the sorted array traversal.

## 手写时容易漏掉

- 按资本解锁项目，再贪心选最大利润。

## 三语源码与本地验证

Java 类 `LT0502IPO`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `findMaximizedCapital`。每种语言的编号与上表一致。

`python3 run.py --id 502 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1353 最多可以参加的会议数目](<../02_多路归并与调度/LT_1353_堆与TopK_最多可以参加的会议数目.md>) | 按天选最早结束的可参加会议 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [767 重构字符串](<LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [2402 会议室 III](<../02_多路归并与调度/LT_2402_堆与TopK_会议室_III.md>) | 空闲会议室堆与忙碌结束时间堆协作 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/ipo/) · [美国站](https://leetcode.com/problems/ipo/) · [中文官方正文](https://leetcode.cn/problems/ipo/solutions/ipo-by-leetcode-solution-89zm/)

官方正文列出 方法一：利用堆的贪心算法。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0502.IPO/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ipo.md)

公司样本命中 Google、Amazon、Meta。F 频率 15.82，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 2.0。
