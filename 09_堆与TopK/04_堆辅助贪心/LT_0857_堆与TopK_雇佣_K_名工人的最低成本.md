# LT_0857_堆与TopK_雇佣_K_名工人的最低成本

[Java（3 解）](<java/LT0857MinimumCostToHireKWorkers.java>) · [Python（1 解）](<python/lt0857_minimum_cost_to_hire_k_workers.py>) · [C++（1 解）](<cpp/LT0857MinimumCostToHireKWorkers.cpp>)

全局 **#0882 / 2000** · **32.22 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 857 · 美国站 857 · Minimum Cost to Hire K Workers · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/) · [美国站](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

有 n 名工人。 给定两个数组 quality 和 wage ，其中， quality[i] 表示第 i 名工人的工作质量，其最低期望工资为 wage[i] 。

现在我们想雇佣 k 名工人组成一个 工资组 。 在雇佣 一组 k 名工人时，我们必须按照下述规则向他们支付工资：

对工资组中的每名工人，应当按其工作质量与同组其他工人的工作质量的比例来支付工资。
工资组中的每名工人至少应当得到他们的最低期望工资。

给定整数 k ，返回 组成满足上述条件的付费群体所需的最小金额 。与实际答案误差相差在 10^(-5) 以内的答案将被接受。

n == quality.length == wage.length
1 <= k <= n <= 10^(4)
1 <= quality[i], wage[i] <= 10^(4)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `quality = [10,20,5], wage = [70,50,30], k = 2` | `105.0` |
| 2 | `quality = [3,1,10,10,1], wage = [4,8,2,2,7], k = 3` | `30.66667` |

按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 $k$。

## 03 · 先想一个直接做法

工资须按同一比率发放且每人不少于期望，选 $k$ 人使总工资最小。

## 04 · 找到瓶颈

比率由团中 $wage/quality$ 的最大值决定。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（大根堆）</summary>

工资须按同一比率发放且每人不少于期望，选 $k$ 人使总工资最小。比率由团中 $wage/quality$ 的最大值决定。 $n≤ 10^4$，枚举子集不可行。
按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 $k$。每次恰好 $k$ 人时用「当前比率 $×$ 质量之和」更新答案。

我们假设选取了某一个工资组，总工作质量为 $tot$，总支付金额为 `c`。每个工人的工作质量为 $q_i$，工资为 $w_i$。那么，对于此工资组的每个工人，均满足 $c× \frac{q_i}{tot} ≥ w_i$。即 $c≥ tot× \frac{w_i}{q_i}$。

在总工作质量 $tot$ 固定的情况下，支付的金额取决于权重 $\frac{w_i}{q_i}$ 的最大值。

我们可以从小到大枚举权重 $\frac{w_i}{q_i}$ 作为工资组的最大值，此时工资组其他人员只需要在权重小于等于这个值的集合中，选取工作质量最小的 $k-1$ 名工人来组成工资组即可。因此，可以用优先队列（最大堆）维护工作质量最小的 $k-1$ 名工人。

相似题目：

- 1383. 最大的团队表现值

**对照 Java 的关键语句**

1. 本轮对 tot 的贡献是 e.getValue()。手推时保留累加前后的两个值，检查是否多算了一次。
2. ans 是滚动维护的历史最小值。新候选 tot * e.getKey() 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `quality = [10,20,5], wage = [70,50,30], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `t = sorted(zip(quality, wage), key=lambda x: x[1] / x[0])` | `quality=[10,20,5], wage=[70,50,30]` | `t=[(20,50),(5,30),(10,70)]` |
| `tot += q` | `tot=0, q=20` | `tot=20` |
| 判断 `len(h) == k` | `h=[-20,-5], k=2, quality=[10,20,5]` | `True` |
| `ans = min(ans, w / q * tot)` | `ans=inf, w=30, q=5` | `ans=150.0` |
| `tot += heappop(h)` | `tot=25, h=[-20,-5]` | `tot=5` |
| `heappush(h, -q)` | `h=[-5], q=10` | `h=[-10,-5]` |
| `ans = min(ans, w / q * tot)` | `ans=150.0, w=70, q=10` | `ans=105.0` |
| 返回 `ans` | `quality=[10,20,5], wage=[70,50,30], k=2` | `105.0` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

同组工人每单位质量的工资必须相同。把各自最低工资除以质量后，哪个比值限制整组的报价？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（大根堆）**。

本轮对 tot 的贡献是 e.getValue()。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 为 t 选择排序键和方向，考虑相等情况
2. 用 e 计算这一轮的贡献
3. 向 pq 放入下一个候选，考虑 e
4. pq、k 何时满足数量限制或触发边界处理？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Pair<Double, Integer>[] t = new Pair[n];
        for (int i = 0; i < n; ++i) {
            t[i] = new Pair<>((double) wage[i] / quality[i], quality[i]);
        }

        /* TODO 1 · 为 t 选择排序键和方向，考虑相等情况 */;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        double ans = 1e18;
        int tot = 0;
        for (Pair<Double,Integer> e : t) {
            tot += /* TODO 2 · 用 e 计算这一轮的贡献 */;
            /* TODO 3 · 向 pq 放入下一个候选，考虑 e */;
            if (/* TODO 4 · pq、k 何时满足数量限制或触发边界处理？ */) {
                ans = /* TODO 5 · 从 ans、tot、e 构造候选并选取所需极值 */;

                tot -= /* TODO 6 · 从 pq 获取候选，判断是否同时移除 */;
            }
        }
        return ans;
    }
}

class Pair<K,V> {
    private final K key; private final V value;
    public Pair(K key,V value) { this.key=key;this.value=value; }
    public K getKey() { return key; }
    public V getValue() { return value; }
    public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
    public int hashCode() { return Objects.hash(key,value); }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（大根堆）</summary>

```java
class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Pair<Double, Integer>[] t = new Pair[n];
        for (int i = 0; i < n; ++i) {
            t[i] = new Pair<>((double) wage[i] / quality[i], quality[i]);
        }

        Arrays.sort(t, (a, b) -> Double.compare(a.getKey(), b.getKey()));
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        double ans = 1e18;
        int tot = 0;
        for (Pair<Double,Integer> e : t) {
            tot += e.getValue();
            pq.offer(e.getValue());
            if (pq.size() == k) {
                ans = Math.min(ans, tot * e.getKey());

                tot -= pq.poll();
            }
        }
        return ans;
    }
}

class Pair<K,V> {
    private final K key; private final V value;
    public Pair(K key,V value) { this.key=key;this.value=value; }
    public K getKey() { return key; }
    public V getValue() { return value; }
    public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
    public int hashCode() { return Objects.hash(key,value); }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0857MinimumCostToHireKWorkers`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `mincostToHireWorkers`。各语言的实现编号见第 11 节。

`python3 run.py --id 857 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 857 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

**改错一处会怎样？** 在 Python 解法 1 中，把 `min(ans, w / q * tot)` 改为 `max(ans, w / q * tot)`，这里需要保留较小的候选值。本地样例 1 的参数为 `[[10,20,5],[70,50,30],2]`，修改后得到 `inf`，参考结果为 `105.0`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是工人数。 |
| Java 2 | 贪心 + Max-堆 | 时间: O(n * (log n + log k)) 空间: O(n) |
| Java 3 | 堆、排序 | 时间 O(sort) + nlog k)，空间 O(n) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（大根堆）** 与 **贪心 + Max-堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（大根堆） · 补充实现</summary>

```python
class Solution:
    def mincostToHireWorkers(
        self, quality: list[int], wage: list[int], k: int
    ) -> float:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        t = sorted(zip(quality, wage), key=lambda x: x[1] / x[0])
        ans, tot = inf, 0
        h = []
        for q, w in t:
            tot += q
            heappush(h, -q)
            if len(h) == k:
                ans = min(ans, w / q * tot)
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                tot += heappop(h)
        return ans
```

</details>

<details>
<summary>贪心 + Max-堆</summary>

Every worker has a minimum wage expectation. If we pay workers proportionally to their quality, the worker with the highest wage-to-quality ratio sets the "rate" for the group. Total cost equals `rate * total_quality`. To minimize cost with a fixed rate, we want workers with the smallest quality values. We sort workers by their rate, then use a max-heap to maintain the k workers with lowest quality seen so far.

</details>

<details>
<summary>堆、排序</summary>

代码使用双端队列。与首解相比，省去递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**把条件换成「2542 最大子序列的分数」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

固定当前最小第二分量，再维护第一分量的最大 K 个和

</details>

## 14 · 英文回答

> I’ll walk through one step of `mincostToHireWorkers` using the Python version. With `h=[-20,-5], k=2, quality=[10,20,5]`, the condition `len(h) == k` evaluates to `True`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |
| [630 课程表 III](<LT_0630_堆与TopK_课程表_III.md>) | 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数 |
| [1167 连接木棍的最低费用](<LT_1167_堆与TopK_连接木棍的最低费用.md>) | 贪心 + 优先队列（小根堆）：合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [2462 雇佣 K 位工人的总代价](<../02_多路归并与调度/LT_2462_堆与TopK_雇佣_K_位工人的总代价.md>) | 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/) · [美国站](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/) · [中文官方正文](https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/solutions/gu-yong-k-ming-gong-ren-de-zui-di-cheng-rsz3t/)

官方正文列出 方法一：贪心 + 优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md) · [Java2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-hire-k-workers.md) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/857.%20Minimum%20Cost%20to%20Hire%20K%20Workers)

公司样本命中 Google、Amazon。F 频率 11.62，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 2.0。

</details>
