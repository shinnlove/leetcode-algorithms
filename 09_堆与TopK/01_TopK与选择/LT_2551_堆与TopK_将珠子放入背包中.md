# LT_2551_堆与TopK_将珠子放入背包中

[Java（3 解）](<java/LT2551PutMarblesInBags.java>) · [Python（3 解）](<python/lt2551_put_marbles_in_bags.py>) · [C++（3 解）](<cpp/LT2551PutMarblesInBags.cpp>)

全局 **#0611 / 2000** · **37.92 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 2551 · 美国站 2551 · Put Marbles in Bags · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/put-marbles-in-bags/) · [美国站](https://leetcode.com/problems/put-marbles-in-bags/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

你有 k 个背包。给你一个下标从 0 开始的整数数组 weights ，其中 weights[i] 是第 i 个珠子的重量。同时给你整数 k 。

请你按照如下规则将所有的珠子放进 k 个背包。

没有背包是空的。
如果第 i 个珠子和第 j 个珠子在同一个背包里，那么下标在 i 到 j 之间的所有珠子都必须在这同一个背包中。
如果一个背包有下标从 i 到 j 的所有珠子，那么这个背包的价格是 weights[i] + weights[j] 。

一个珠子分配方案的 分数 是所有 k 个背包的价格之和。

请你返回所有分配方案中， 最大分数 与 最小分数 的 差值 为多少。

1 <= k <= weights.length <= 10^(5)
1 <= weights[i] <= 10^(9)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `weights = [1,3,5,1], k = 2` | `4` |
| 2 | `weights = [1,3], k = 2` | `0` |

首尾两颗始终计入，中间每切一刀在相邻对 $w_i+w_{i+1}$ 上加一次。

## 03 · 先想一个直接做法

把大理石按顺序分成 $k$ 段，一段代价是两端重量之和，求最大总分与最小总分之差。

## 04 · 找到瓶颈

把所有相邻和排序，最大的 $k-1$ 个之和减去最小的 $k-1$ 个之和即为两端固定贡献抵消后的差值。

## 05 · 推导算法

<details>
<summary>查看推导 · 问题转化 + 排序</summary>

把大理石按顺序分成 $k$ 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 $w_i+w_{i+1}$ 上加一次。
因此切点互不影响。把所有相邻和排序，最大的 $k-1$ 个之和减去最小的 $k-1$ 个之和即为两端固定贡献抵消后的差值。

我们可以将问题转化为：将数组 `weights` 分成 $k$ 个连续的子数组，也就是说，我们要找到 $k-1$ 个分割点，每个分割点的价格是分割点左右两个元素的和，求最大的 $k-1$ 个分割点的价格之和与最小的 $k-1$ 个分割点的价格之和的差值，即为答案。

因此，我们可以处理数组 `weights`，将其转化为一个长度为 $n-1$ 的数组 `arr`，其中 `arr[i] = weights[i] + weights[i+1]`，然后对数组 `arr` 进行排序，最后求出最大的 $k-1$ 个分割点的价格之和与最小的 $k-1$ 个分割点的价格之和的差值即可。

**对照 Java 的关键语句**

1. 把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。 因此切点互不影响。把所有相邻和排序，最大的 k-1 个之和减去最小的 k-1 个之和即为两端固定贡献抵消后的差值。
2. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
3. 本轮对 ans 的贡献是 arr[n - 2 - i]。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `weights = [1,3,5,1], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 逐项计算 `a + b` | `a=1, b=3` | `4` |
| `arr = sorted((a + b for a, b in pairwise(weights)))` | `weights=[1,3,5,1]` | `arr=[4,6,8]` |
| 计算 `len(arr)` | `arr=[4,6,8], weights=[1,3,5,1], k=2` | `3` |
| 计算 `len(arr) - k` | `arr=[4,6,8], k=2, weights=[1,3,5,1]` | `1` |
| 计算 `len(arr) - k + 1` | `arr=[4,6,8], k=2, weights=[1,3,5,1]` | `2` |
| 计算 `sum(arr[len(arr) - k + 1:])` | `arr=[4,6,8], k=2, weights=[1,3,5,1]` | `8` |
| 计算 `k - 1` | `k=2, weights=[1,3,5,1]` | `1` |
| 返回 `sum(arr[len(arr) - k + 1:]) - sum(arr[:k - 1])` | `weights=[1,3,5,1], k=2, arr=[4,6,8]` | `4` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **问题转化 + 排序**。

把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。 因此切点互不影响。把所有相邻和排序，最大的 k-1 个之和减去最小的 k-1 个之和即为两端固定贡献抵消后的差值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 weights、i 选取正确的下标并计算本轮的值
2. 将 arr 排成后续扫描需要的顺序
3. 用 arr、i 计算这一轮的贡献

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        int[] arr = new int[n - 1];
        for (int i = 0; i < n - 1; ++i) {
            arr[i] = /* TODO 1 · 用 weights、i 选取正确的下标并计算本轮的值 */;
        }

        /* TODO 2 · 将 arr 排成后续扫描需要的顺序 */;
        long ans = 0;
        for (int i = 0; i < k - 1; ++i) {
            ans -= /* TODO 3 · 用 arr、i 计算这一轮的贡献 */;
            ans += arr[n - 2 - i];
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 问题转化 + 排序</summary>

```java
class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        int[] arr = new int[n - 1];
        for (int i = 0; i < n - 1; ++i) {
            arr[i] = weights[i] + weights[i + 1];
        }

        Arrays.sort(arr);
        long ans = 0;
        for (int i = 0; i < k - 1; ++i) {
            ans -= arr[i];
            ans += arr[n - 2 - i];
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2551PutMarblesInBags`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `putMarbles`。各语言的实现编号见第 11 节。

`python3 run.py --id 2551 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2551 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

**改错一处会怎样？** 在 Python 解法 1 中，把 `len(arr) - k + 1` 改为 `len(arr) - k`，下标偏移了一位。本地样例 1 的参数为 `[[1,3,5,1],2]`，修改后得到 `10`，参考结果为 `4`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 问题转化 + 排序 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 weights 的长度。 |
| Java 2 · Python 2 · C++ 2 | 动态规划 (自顶向下) | 时间: O(n * k) 空间: O(n * k) |
| Java 3 · Python 3 · C++ 3 | 堆 | 时间: O(n log k) 空间: O(k) |

## 12 · 解法与取舍

先对照 **问题转化 + 排序** 与 **动态规划 (自顶向下)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>问题转化 + 排序 · 补充实现</summary>

```python
class Solution:
    def putMarbles(self, weights: list[int], k: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr = sorted(a + b for a, b in pairwise(weights))
        return sum(arr[len(arr) - k + 1 :]) - sum(arr[: k - 1])
```

</details>

<details>
<summary>动态规划 (自顶向下)</summary>

We need to partition marbles into k bags and find the difference between maximum and minimum possible scores. Each bag's cost is the sum of its first and last marble weights. Using memoization, we can explore all possible partition points. At each position, we decide whether to make a cut (starting a new bag) or continue the current bag, tracking both max and min scores simultaneously.

</details>

<details>
<summary>堆</summary>

Instead of sorting all adjacent pair sums, we can use two heaps to efficiently track just the k-1 largest and k-1 smallest values. A min-heap keeps the k-1 largest sums (evicting smaller ones), while a max-heap keeps the k-1 smallest sums (evicting larger ones). This is more efficient when k is small relative to n.

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `putMarbles` using the Python version. With `weights=[1,3,5,1], k=2, arr=[4,6,8]`, the expression `sum(arr[len(arr) - k + 1:]) - sum(arr[:k - 1])` returns `4`.

> I choose a sort key that puts related elements together. I check the tie rule and whether the original positions matter.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2462 雇佣 K 位工人的总代价](<../02_多路归并与调度/LT_2462_堆与TopK_雇佣_K_位工人的总代价.md>) | 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充 |
| [2163 删除元素后和的最小差值](<../04_堆辅助贪心/LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 优先队列（大小根堆）+ 前后缀和 + 枚举分割点：删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行 |
| [1167 连接木棍的最低费用](<../04_堆辅助贪心/LT_1167_堆与TopK_连接木棍的最低费用.md>) | 贪心 + 优先队列（小根堆）：合并两根木棍的费用等于长度之和，且新棍会再次参与合并，较长的棍被反复计入。每次选当前最短的两根合并，可使大长度少出现在后续和中。小根堆维护当前长度，弹出两根、压入其和，直到剩一根，累加每次合并费用 |
| [3362 零数组变换 III](<../04_堆辅助贪心/LT_3362_堆与TopK_零数组变换_III.md>) | 贪心 + 差分数组 + 优先队列：与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 i 需要至少 nums[i] 次覆盖，否则无解。   按左端排序后扫描 i：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 i 的最晚结束区间 |
| [857 雇佣 K 名工人的最低成本](<../04_堆辅助贪心/LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 贪心 + 优先队列（大根堆）：工资须按同一比率发放且每人不少于期望，选 k 人使总工资最小。比率由团中 wage/quality 的最大值决定。 n\le 10^4，枚举子集不可行。   按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 k |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/put-marbles-in-bags/) · [美国站](https://leetcode.com/problems/put-marbles-in-bags/) · [中文官方正文](https://leetcode.com/problems/put-marbles-in-bags/editorial/)

官方正文列出 Approach: Sorting。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 14.47，B 覆盖 12.45，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

</details>
