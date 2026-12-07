# LT_1383_堆与TopK_最大的团队表现值

[Java（2 解）](<LT1383MaximumPerformanceOfATeam.java>) · [Python（2 解）](<lt1383_maximum_performance_of_a_team.py>) · [C++（2 解）](<LT1383MaximumPerformanceOfATeam.cpp>)

全局 **#1113 / 2000** · **28.18 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 1383 · 美国站 1383 · Maximum Performance of a Team · 贪心、数组、排序、堆（优先队列）

## 题意与边界

给定两个整数 n 和 k ，以及两个长度为 n 的整数数组 speed 和 efficiency 。现有 n 名工程师，编号从 1 到 n 。其中 speed[i] 和 efficiency[i] 分别代表第 i 位工程师的速度和效率。 

 从这 n 名工程师中最多选择 k 名不同的工程师，使其组成的团队具有最大的团队表现值。 

 团队表现值 的定义为：一个团队中「所有工程师速度的和」乘以他们「效率值中的最小值」。 

 请你返回该团队的​​​​​​最大团队表现值，由于答案可能很大，请你返回结果对 10^9 + 7 取余后的结果。

1 <= k <= n <= 10^5 
 speed.length == n 
 efficiency.length == n 
 1 <= speed[i] <= 10^5 
 1 <= efficiency[i] <= 10^8

输入 `[6,[2,10,3,1,5,8],[5,4,3,9,7,2],2]` → `60`

输入 `[6,[2,10,3,1,5,8],[5,4,3,9,7,2],3]` → `68`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(n log n)。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 (递归) | 时间: O(2 ^ n) 空间: O(n) for recursion stack. |

### 贪心 + 优先队列（小根堆）

至多 $k$ 人，表现值为速度和乘以效率最小值。 $n ≤ 10^5$，枚举子集不可行。按效率从高到低加入：当前效率即团队效率下界，只需在已加入的人中保留速度最大的至多 $k$ 个。小根堆在人数达到 $k$ 时弹出最慢者，同时维护速度和，用和乘当前效率更新答案。

```python
class Solution:
    def maxPerformance(
        self, n: int, speed: list[int], efficiency: list[int], k: int
    ) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        t = sorted(zip(speed, efficiency), key=lambda x: -x[1])
        ans = tot = 0
        mod = 10**9 + 7
        h = []
        for s, e in t:
            tot += s
            ans = max(ans, tot * e)
            heappush(h, s)
            if len(h) == k:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                tot -= heappop(h)
        return ans % mod
```

### 枚举所有候选 (递归)

The simplest approach is to try all possible subsets of engineers with size at most `k`. For each subset, we compute the sum of speeds and multiply by the minimum efficiency in that subset. We track the maximum performance across all valid subsets.

This works because performance is defined as (sum of speeds) \* (minimum efficiency), so we need to consider every combination to find the optimal team.

## 三语源码与本地验证

Java 类 `LT1383MaximumPerformanceOfATeam`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maxPerformance`。每种语言的编号与上表一致。

`python3 run.py --id 1383 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2106 摘水果](<../../03_滑动窗口/01_变长窗口/LT_2106_滑动窗口_摘水果.md>) | 题面列出的相似题。对照「摘水果」的双指针，观察输入条件与返回值的变化。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/maximum-performance-of-a-team/) · [美国站](https://leetcode.com/problems/maximum-performance-of-a-team/) · [中文官方正文](https://leetcode.cn/problems/maximum-performance-of-a-team/solutions/zui-da-de-tuan-dui-biao-xian-zhi-by-leetcode-solut/)

官方正文列出 方法一：堆。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1383.Maximum%20Performance%20of%20a%20Team/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-performance-of-a-team.md)

公司样本命中 Google、Amazon、TikTok。F 频率 8.03，B 覆盖 9.15，C 官方清单 0，T 迁移 9，E 学习成本 2。
