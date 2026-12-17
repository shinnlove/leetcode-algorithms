# LT_1962_堆与TopK_移除石子使总数最小

[Java（2 解）](<java/LT1962RemoveStonesToMinimizeTheTotal.java>) · [Python（1 解）](<python/lt1962_remove_stones_to_minimize_the_total.py>) · [C++（2 解）](<cpp/LT1962RemoveStonesToMinimizeTheTotal.cpp>)

全局 **#1563 / 2000** · **21.81 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 1962 · 美国站 1962 · Remove Stones to Minimize the Total · 贪心、数组、堆（优先队列）

[中国站](https://leetcode.cn/problems/remove-stones-to-minimize-the-total/) · [美国站](https://leetcode.com/problems/remove-stones-to-minimize-the-total/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 piles ，数组 下标从 0 开始 ，其中 piles[i] 表示第 i 堆石子中的石子数量。另给你一个整数 k ，请你执行下述操作 恰好 k 次：

选出任一石子堆 piles[i] ，并从中 移除 floor(piles[i] / 2) 颗石子。

注意： 你可以对 同一堆 石子多次执行此操作。

返回执行 k 次操作后，剩下石子的 最小 总数。

floor(x) 为 小于 或 等于 x 的 最大 整数。（即，对 x 向下取整）。

1 <= piles.length <= 10^(5)
1 <= piles[i] <= 10^(4)
1 <= k <= 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `piles = [5,4,9], k = 2` | `12` |
| 2 | `piles = [4,3,6,7], k = 3` | `12` |

堆内存堆石数的相反数，每次把堆顶替换为减半后的值。

## 03 · 先想一个直接做法

每次把某一堆减半向下取整，要让剩余总和最小，应总是操作当前最大堆。

## 04 · 找到瓶颈

$k$ 次选择用大根堆维护。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（大根堆）</summary>

每次把某一堆减半向下取整，要让剩余总和最小，应总是操作当前最大堆。 $k$ 次选择用大根堆维护。 堆内存堆石数的相反数，每次把堆顶替换为减半后的值。 $k$ 次后求和取负。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 pq 的变化（节选）  [5] → [5,4] → [9,4,5]。
2. 本轮对 ans 的贡献是 pq.poll()。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `piles = [5,4,9], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pq = [-x for x in piles]` | `piles=[5,4,9]` | `pq=[-5,-4,-9]` |
| `heapify(pq)` | `pq=[-5,-4,-9]` | `pq=[-9,-4,-5]` |
| `heapreplace(pq, pq[0] // 2)` | `pq=[-9,-4,-5], pq[0]=-9` | `pq=[-5,-4,-5]` |
| `heapreplace(pq, pq[0] // 2)` | `pq=[-5,-4,-5], pq[0]=-5` | `pq=[-5,-4,-3]` |
| 返回 `-sum(pq)` | `piles=[5,4,9], k=2, pq=[-5,-4,-3]` | `12` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

比较从 9 颗和 4 颗的两堆里各取走一半，哪一堆能让总数降得更多？操作后谁是最大堆？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（大根堆）**。

样例 1 中，观察本行执行后 pq 的变化（节选）  [5] → [5,4] → [9,4,5]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 pq 放入下一个候选，考虑 x
2. k 满足什么边界关系才继续循环？
3. 从 pq 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int x : piles) {
            /* TODO 1 · 向 pq 放入下一个候选，考虑 x */;
        }
        while (/* TODO 2 · k 满足什么边界关系才继续循环？ */) {
            int x = pq.poll();
            pq.offer(x - x / 2);
        }
        int ans = 0;
        while (!pq.isEmpty()) {
            ans += /* TODO 3 · 从 pq 获取候选，判断是否同时移除 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（大根堆）</summary>

```java
class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int x : piles) {
            pq.offer(x);
        }
        while (k-- > 0) {
            int x = pq.poll();
            pq.offer(x - x / 2);
        }
        int ans = 0;
        while (!pq.isEmpty()) {
            ans += pq.poll();
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1962RemoveStonesToMinimizeTheTotal`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minStoneSum`。各语言的实现编号见第 11 节。

`python3 run.py --id 1962 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1962 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(k)` 改为 `range(k - 1)`，循环非空时就会少处理最后一项。本地样例 1 的参数为 `[[5,4,9],2]`，修改后得到 `14`，参考结果为 `12`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（大根堆） | 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 piles 的长度。 |
| Java 2 | 堆 | 时间 O(klog n)，空间 O(n) |
| C++ 2 | 堆 | 时间 O(n + klogn)，空间 O(1) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（大根堆）** 与 **堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（大根堆） · 补充实现</summary>

```python
class Solution:
    def minStoneSum(self, piles: list[int], k: int) -> int:
        pq = [-x for x in piles]
        heapify(pq)
        for _ in range(k):
            heapreplace(pq, pq[0] // 2)
        return -sum(pq)
```

</details>

<details>
<summary>堆</summary>

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>堆</summary>

完整实现位于本题的 C++ 文件。返回处 `return accumulate(cbegin(piles), cend(piles), 0)` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「2558 从数量最多的堆取走礼物」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「从数量最多的堆取走礼物」的优先队列（大根堆），观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minStoneSum` using the Python version. With `piles=[5,4,9], k=2, pq=[-5,-4,-3]`, the expression `-sum(pq)` returns `12`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2558 从数量最多的堆取走礼物](<../05_优先队列模拟/LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 题面列出的相似题。对照「从数量最多的堆取走礼物」的优先队列（大根堆），观察输入条件与返回值的变化。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [871 最低加油次数](<LT_0871_堆与TopK_最低加油次数.md>) | 同一专题。比较「最低加油次数」的贪心 + 优先队列（大根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的贪心 + 优先队列（大根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/remove-stones-to-minimize-the-total/) · [美国站](https://leetcode.com/problems/remove-stones-to-minimize-the-total/) · [中文官方正文](https://leetcode.cn/problems/remove-stones-to-minimize-the-total/solutions/yi-chu-shi-zi-shi-zong-shu-zui-xiao-by-l-9lsg/)

官方正文列出 方法一：贪心 + 优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1962.%20Remove%20Stones%20to%20Minimize%20the%20Total) · [C++2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/remove-stones-to-minimize-the-total.cpp)

公司样本命中 Google、Amazon。F 频率 2.21，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>
