# LT_2462_堆与TopK_雇佣_K_位工人的总代价

[Java（3 解）](<java/LT2462TotalCostToHireKWorkers.java>) · [Python（2 解）](<python/lt2462_total_cost_to_hire_k_workers.py>) · [C++（2 解）](<cpp/LT2462TotalCostToHireKWorkers.cpp>)

全局 **#1016 / 2000** · **30.00 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 2462 · 美国站 2462 · Total Cost to Hire K Workers · 数组、双指针、模拟、堆（优先队列）

[中国站](https://leetcode.cn/problems/total-cost-to-hire-k-workers/) · [美国站](https://leetcode.com/problems/total-cost-to-hire-k-workers/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个下标从 0 开始的整数数组 costs ，其中 costs[i] 是雇佣第 i 位工人的代价。

同时给你两个整数 k 和 candidates 。我们想根据以下规则恰好雇佣 k 位工人：

总共进行 k 轮雇佣，且每一轮恰好雇佣一位工人。
在每一轮雇佣中，从最前面 candidates 和最后面 candidates 人中选出代价最小的一位工人，如果有多位代价相同且最小的工人，选择下标更小的一位工人。

比方说， costs = [3,2,7,7,1,2] 且 candidates = 2 ，第一轮雇佣中，我们选择第 4 位工人，因为他的代价最小 [ 3,2 ,7,7, 1 ,2 ] 。
第二轮雇佣，我们选择第 1 位工人，因为他们的代价与第 4 位工人一样都是最小代价，而且下标更小， [ 3, 2 ,7, 7,2 ] 。注意每一轮雇佣后，剩余工人的下标可能会发生变化。

如果剩余员工数目不足 candidates 人，那么下一轮雇佣他们中代价最小的一人，如果有多位代价相同且最小的工人，选择下标更小的一位工人。
一位工人只能被选择一次。

返回雇佣恰好 k 位工人的总代价。

1 <= costs.length <= 10^(5 )
1 <= costs[i] <= 10^(5)
1 <= k, candidates <= costs.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4` | `11` |
| 2 | `costs = [1,2,4,1], k = 3, candidates = 3` | `4` |

否则用堆同时放入左右候选（带下标以免跨界）。

## 03 · 先想一个直接做法

每次从两端各 $candidates$ 人中选最便宜者，共 $k$ 次， $n ≤ 10^5$。

## 04 · 找到瓶颈

若两端覆盖整段，直接取全局最小的 $k$ 个。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

每次从两端各 $candidates$ 人中选最便宜者，共 $k$ 次， $n ≤ 10^5$。若两端覆盖整段，直接取全局最小的 $k$ 个。
否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。

我们首先判断 $candidates × 2$ 是否大于等于 $n$，如果是，我们直接返回前 $k$ 个最小的工人的代价之和。

否则，我们使用一个小根堆 $pq$ 来维护前 $candidates$ 个工人和后 $candidates$ 个工人的代价。

我们首先将前 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中，然后将后 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中。用两个指针 $l$ 和 $r$ 分别指向前后待选工人的下标，初始时 $l = candidates$, $r = n - candidates - 1$。

然后我们进行 $k$ 次循环，每次从小根堆 $pq$ 中取出代价最小的工人，将其代价加入答案，如果 $l > r$，说明前后待选工人已经全部被选完，直接跳过。

**对照 Java 的关键语句**

1. 每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。 否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。
2. 直接重排 costs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
3. 本轮对 ans 的贡献是 costs[i]。手推时保留累加前后的两个值，检查是否多算了一次。
4. 本轮对 ans 的贡献是 p[0]。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `candidates * 2 >= n` | `candidates=4, n=9, costs=[17,12,10,2,7,2,11,20,8]` | `False` |
| `heappush(pq, (c, i))` | `pq=[], c=17, i=0` | `pq=[(17,0)]` |
| `heappush(pq, (costs[i], i))` | `pq=[(2,3),(10,2),(12,1),(17,0)], costs[5]=2, i=5` | `pq=[(2,3),(2,5),(12,1),(17,0),(10,2)]` |
| `heapify(pq)` | `pq=[(2,3),(2,5),(11,6),(8,8),(10,2),(12,1),…]` | `pq=[(2,3),(2,5),(11,6),(8,8),(10,2),(12,1),…]` |
| `ans += c` | `ans=0, c=2` | `ans=2` |
| `heappush(pq, (costs[l], l))` | `costs[4]=7, l=4` | `pq=[(2,5),(7,4),(11,6),(8,8),(10,2),(12,1),…]` |
| `ans += c` | `ans=2, c=2` | `ans=4` |
| 返回 `ans` | `costs=[17,12,10,2,7,2,11,20,8], k=3, candidates=4` | `11` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

若本轮选中左侧候选中的一人，下一位补进来的人来自哪边？两边候选范围相遇时会怎样？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。 否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 将 costs 排成后续扫描需要的顺序
2. 用 costs、i 计算这一轮的贡献
3. k 满足什么边界关系才继续循环？
4. 用 p 计算这一轮的贡献

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        int n = costs.length;
        long ans = 0;
        if (candidates * 2 >= n) {
            /* TODO 1 · 将 costs 排成后续扫描需要的顺序 */;
            for (int i = 0; i < k; ++i) {
                ans += /* TODO 2 · 用 costs、i 计算这一轮的贡献 */;
            }
            return ans;
        }
        PriorityQueue<int[]> pq
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        for (int i = 0; i < candidates; ++i) {
            pq.offer(new int[] {costs[i], i});
            pq.offer(new int[] {costs[n - i - 1], n - i - 1});
        }
        int l = candidates, r = n - candidates - 1;
        while (/* TODO 3 · k 满足什么边界关系才继续循环？ */) {
            int[] p = pq.poll();
            ans += /* TODO 4 · 用 p 计算这一轮的贡献 */;
            if (l > r) {
                continue;
            }
            if (/* TODO 5 · p、l 如何比较？注意等号归哪一侧 */) {
                pq.offer(new int[] {costs[l], l++});
            } else {
                /* TODO 6 · 向 pq 放入下一个候选，考虑 costs、r */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        int n = costs.length;
        long ans = 0;
        if (candidates * 2 >= n) {
            Arrays.sort(costs);
            for (int i = 0; i < k; ++i) {
                ans += costs[i];
            }
            return ans;
        }
        PriorityQueue<int[]> pq
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        for (int i = 0; i < candidates; ++i) {
            pq.offer(new int[] {costs[i], i});
            pq.offer(new int[] {costs[n - i - 1], n - i - 1});
        }
        int l = candidates, r = n - candidates - 1;
        while (k-- > 0) {
            int[] p = pq.poll();
            ans += p[0];
            if (l > r) {
                continue;
            }
            if (p[1] < l) {
                pq.offer(new int[] {costs[l], l++});
            } else {
                pq.offer(new int[] {costs[r], r--});
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2462TotalCostToHireKWorkers`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `totalCost`。各语言的实现编号见第 11 节。

`python3 run.py --id 2462 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2462 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

**改错一处会怎样？** 在 Python 解法 1 中，把 `l > r` 改为 `l >= r`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `[[17,12,10,2,7,2,11,20,8],3,4]`，修改后得到 `12`，参考结果为 `11`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 costs 的长度。 |
| Java 2 · Python 2 · C++ 2 | 堆, 双指针 | 时间 O(c + klogc)，空间 O(c)；时间 O(nlog n)，空间 O(n) |
| Java 3 | 优先队列、队列 | 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **堆, 双指针**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def totalCost(self, costs: list[int], k: int, candidates: int) -> int:
        n = len(costs)
        if candidates * 2 >= n:
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            return sum(sorted(costs)[:k])
        pq = []
        for i, c in enumerate(costs[:candidates]):
            heappush(pq, (c, i))
        for i in range(n - candidates, n):
            heappush(pq, (costs[i], i))
        heapify(pq)
        l, r = candidates, n - candidates - 1
        ans = 0
        for _ in range(k):
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            c, i = heappop(pq)
            ans += c
            if l > r:
                continue
            if i < l:
                heappush(pq, (costs[l], l))
                l += 1
            else:
                heappush(pq, (costs[r], r))
                r -= 1
        return ans
```

</details>

<details>
<summary>堆, 双指针</summary>

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。

</details>

<details>
<summary>优先队列、队列</summary>

代码使用显式栈。与首解相比，省去排序。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**把条件换成「253 会议室 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

要同时满足的会议数，用最小堆或事件扫描

</details>

## 14 · 英文回答

> I’ll walk through one step of `totalCost` using the Python version. With `candidates=4, n=9, costs=[17,12,10,2,7,2,11,20,8]`, the condition `candidates * 2 >= n` evaluates to `False`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [253 会议室 II](<../../12_区间与扫描线/02_调度与资源占用/LT_0253_区间与扫描线_会议室_II.md>) | 要同时满足的会议数，用最小堆或事件扫描 |
| [1167 连接木棍的最低费用](<../04_堆辅助贪心/LT_1167_堆与TopK_连接木棍的最低费用.md>) | 贪心 + 优先队列（小根堆）：合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用 |
| [2551 将珠子放入背包中](<../01_TopK与选择/LT_2551_堆与TopK_将珠子放入背包中.md>) | 问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响 |
| [857 雇佣 K 名工人的最低成本](<../04_堆辅助贪心/LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k |
| [2163 删除元素后和的最小差值](<../04_堆辅助贪心/LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 优先队列（大小根堆）+ 前后缀和 + 枚举分割点：删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/total-cost-to-hire-k-workers/) · [美国站](https://leetcode.com/problems/total-cost-to-hire-k-workers/) · [中文官方正文](https://leetcode.cn/problems/total-cost-to-hire-k-workers/solutions/gu-yong-k-wei-gong-ren-de-zong-dai-jie-b-y4ju/)

官方正文列出 方法一：使用小根堆维护可以雇佣的工人。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2462.%20Total%20Cost%20to%20Hire%20K%20Workers) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2462.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-cost-to-hire-k-workers.cpp)

公司样本命中 无记录。F 频率 0.00，B 覆盖 0.00，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>
