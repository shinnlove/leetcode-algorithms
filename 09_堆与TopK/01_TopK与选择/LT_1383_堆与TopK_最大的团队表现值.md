# LT_1383_堆与TopK_最大的团队表现值

[Java（2 解）](<java/LT1383MaximumPerformanceOfATeam.java>) · [Python（2 解）](<python/lt1383_maximum_performance_of_a_team.py>) · [C++（2 解）](<cpp/LT1383MaximumPerformanceOfATeam.cpp>)

全局 **#1113 / 2000** · **28.18 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 1383 · 美国站 1383 · Maximum Performance of a Team · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/maximum-performance-of-a-team/) · [美国站](https://leetcode.com/problems/maximum-performance-of-a-team/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定两个整数 n 和 k ，以及两个长度为 n 的整数数组 speed 和 efficiency 。现有 n 名工程师，编号从 1 到 n 。其中 speed[i] 和 efficiency[i] 分别代表第 i 位工程师的速度和效率。

从这 n 名工程师中最多选择 k 名不同的工程师，使其组成的团队具有最大的团队表现值。

团队表现值 的定义为：一个团队中「所有工程师速度的和」乘以他们「效率值中的最小值」。

请你返回该团队的最大团队表现值，由于答案可能很大，请你返回结果对 10^9 + 7 取余后的结果。

1 <= k <= n <= 10^5
speed.length == n
efficiency.length == n
1 <= speed[i] <= 10^5
1 <= efficiency[i] <= 10^8

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 2` | `60` |
| 2 | `n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 3` | `68` |

按效率从高到低加入：当前效率即团队效率下界，只需在已加入的人中保留速度最大的至多 $k$ 个。

## 03 · 先想一个直接做法

至多 $k$ 人，表现值为速度和乘以效率最小值。 小规模时可以枚举决策顺序，把最优结果留作对照。

## 04 · 找到瓶颈

$n ≤ 10^5$，枚举子集不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（小根堆）</summary>

至多 $k$ 人，表现值为速度和乘以效率最小值。 $n ≤ 10^5$，枚举子集不可行。按效率从高到低加入：当前效率即团队效率下界，只需在已加入的人中保留速度最大的至多 $k$ 个。小根堆在人数达到 $k$ 时弹出最慢者，同时维护速度和，用和乘当前效率更新答案。

**对照 Java 的关键语句**

1. 本轮对 tot 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。
2. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,5] → [2,5] → [5,10]。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `t = sorted(zip(speed, efficiency), key=lambda x: -x[1])` | `speed=[2,10,3,1,5,8], efficiency=[5,4,3,9,7,2]` | `t=[(1,9),(5,7),(2,5),(10,4),(3,3),(8,2)]` |
| `ans = max(ans, tot * e)` | `ans=0, tot=1, e=9` | `ans=9` |
| `heappush(h, s)` | `h=[], s=1` | `h=[1]` |
| 判断 `len(h) == k` | `h=[1,5], k=2, n=6` | `True` |
| `tot -= heappop(h)` | `tot=6, h=[1,5]` | `tot=5` |
| `ans = max(ans, tot * e)` | `ans=42, tot=15, e=4` | `ans=60` |
| `tot += s` | `tot=10, s=8` | `tot=18` |
| 返回 `ans % mod` | `n=6, speed=[2,10,3,1,5,8], k=2` | `60` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

小根堆在人数达到 $k$ 时弹出最慢者，同时维护速度和，用和乘当前效率更新答案。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（小根堆）**。

本轮对 tot 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 为 t 选择排序键和方向，考虑相等情况
2. 从 ans、tot、e 构造候选并选取所需极值
3. 从 q 获取候选，判断是否同时移除
4. 用 ans 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] t = new int[n][2];
        for (int i = 0; i < n; ++i) {
            t[i] = new int[] {speed[i], efficiency[i]};
        }

        /* TODO 1 · 为 t 选择排序键和方向，考虑相等情况 */;
        PriorityQueue<Integer> q = new PriorityQueue<>();
        long tot = 0;
        long ans = 0;
        for (var x : t) {
            int s = x[0], e = x[1];
            tot += s;
            ans = /* TODO 2 · 从 ans、tot、e 构造候选并选取所需极值 */;
            q.offer(s);
            if (q.size() == k) {
                tot -= /* TODO 3 · 从 q 获取候选，判断是否同时移除 */;
            }
        }
        return /* TODO 4 · 用 ans 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（小根堆）</summary>

```java
class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] t = new int[n][2];
        for (int i = 0; i < n; ++i) {
            t[i] = new int[] {speed[i], efficiency[i]};
        }

        Arrays.sort(t, (a, b) -> b[1] - a[1]);
        PriorityQueue<Integer> q = new PriorityQueue<>();
        long tot = 0;
        long ans = 0;
        for (var x : t) {
            int s = x[0], e = x[1];
            tot += s;
            ans = Math.max(ans, tot * e);
            q.offer(s);
            if (q.size() == k) {
                tot -= q.poll();
            }
        }
        return (int) (ans % MOD);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1383MaximumPerformanceOfATeam`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maxPerformance`。各语言的实现编号见第 11 节。

`python3 run.py --id 1383 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 1383 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `max(ans, tot * e)` 改为 `min(ans, tot * e)`，这里需要保留较大的候选值。本地样例 1 的参数为 `[6,[2,10,3,1,5,8],[5,4,3,9,7,2],2]`，修改后得到 `0`，参考结果为 `60`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(n log n)。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 (递归) | 时间: O(2 ^ n) 空间: O(n) for recursion stack. |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（小根堆）** 与 **枚举所有候选 (递归)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（小根堆） · 补充实现</summary>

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

</details>

<details>
<summary>枚举所有候选 (递归)</summary>

The simplest approach is to try all possible subsets of engineers with size at most `k`. For each subset, we compute the sum of speeds and multiply by the minimum efficiency in that subset. We track the maximum performance across all valid subsets.

This works because performance is defined as (sum of speeds) \* (minimum efficiency), so we need to consider every combination to find the optimal team.

</details>

## 13 · 面试追问

**把条件换成「2106 摘水果」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「摘水果」的双指针，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `maxPerformance` using the Python version. With `h=[1,5], k=2, n=6`, the condition `len(h) == k` evaluates to `True`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2106 摘水果](<../../03_滑动窗口/01_变长窗口/LT_2106_滑动窗口_摘水果.md>) | 题面列出的相似题。对照「摘水果」的双指针，观察输入条件与返回值的变化。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-performance-of-a-team/) · [美国站](https://leetcode.com/problems/maximum-performance-of-a-team/) · [中文官方正文](https://leetcode.cn/problems/maximum-performance-of-a-team/solutions/zui-da-de-tuan-dui-biao-xian-zhi-by-leetcode-solut/)

官方正文列出 方法一：堆。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1383.Maximum%20Performance%20of%20a%20Team/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-performance-of-a-team.md)

公司样本命中 Google、Amazon、TikTok。F 频率 8.03，B 覆盖 9.15，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>
