# LT_2558_堆与TopK_从数量最多的堆取走礼物

[Java（3 解）](<java/LT2558TakeGiftsFromTheRichestPile.java>) · [Python（2 解）](<python/lt2558_take_gifts_from_the_richest_pile.py>) · [C++（3 解）](<cpp/LT2558TakeGiftsFromTheRichestPile.cpp>)

全局 **#1012 / 2000** · **30.05 分** · 简单 · 09_堆与TopK / 05_优先队列模拟

中国站 2558 · 美国站 2558 · Take Gifts From the Richest Pile · 数组、模拟、堆（优先队列）

[中国站](https://leetcode.cn/problems/take-gifts-from-the-richest-pile/) · [美国站](https://leetcode.com/problems/take-gifts-from-the-richest-pile/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 gifts ，表示各堆礼物的数量。每一秒，你需要执行以下操作：

选择礼物数量最多的那一堆。
如果不止一堆都符合礼物数量最多，从中选择任一堆即可。
将堆中的礼物数量减少到堆中原来礼物数量的平方根，向下取整。

返回在 k 秒后剩下的礼物数量 。

1 <= gifts.length <= 10^(3)
1 <= gifts[i] <= 10^(9)
1 <= k <= 10^(3)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `gifts = [25,64,9,4,100], k = 4` | `29` |
| 2 | `gifts = [1,1,1,1], k = 4` | `4` |

大根堆弹出堆顶、压回其平方根（向下取整），重复 $k$ 次后再求和。

## 03 · 先想一个直接做法

每次把当前最多的一堆礼物改成 $⌊\sqrt{\,·\,}⌋$，共 $k$ 次，求剩余总和。

## 04 · 找到瓶颈

每次扫描找最大堆， $k,n≤ 10^3$ 尚可，但堆能直接给出当前最大。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（大根堆）</summary>

每次把当前最多的一堆礼物改成 $⌊\sqrt{\,·\,}⌋$，共 $k$ 次，求剩余总和。每次扫描找最大堆， $k,n≤ 10^3$ 尚可，但堆能直接给出当前最大。
大根堆弹出堆顶、压回其平方根（向下取整），重复 $k$ 次后再求和。Python 用相反数模拟。

我们将数组 $gifts$ 转存到大根堆中，然后循环 $k$ 次，每次取出堆顶元素，将堆顶元素开根号的结果再放入堆中。

最后累加堆中所有元素之和作为答案。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 pq 的变化（节选）  [25] → [64,25] → [64,25,9] → [64,25,9,4]。
2. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `gifts = [25,64,9,4,100], k = 4`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `h = [-v for v in gifts]` | `gifts=[25,64,9,4,100]` | `h=[-25,-64,-9,-4,-100]` |
| `heapify(h)` | `h=[-25,-64,-9,-4,-100]` | `h=[-100,-64,-9,-4,-25]` |
| `heapreplace(h, -int(sqrt(-h[0])))` | `h=[-100,-64,-9,-4,-25], h[0]=-100` | `h=[-64,-25,-9,-4,-10]` |
| `heapreplace(h, -int(sqrt(-h[0])))` | `h=[-64,-25,-9,-4,-10], h[0]=-64` | `h=[-25,-10,-9,-4,-8]` |
| `heapreplace(h, -int(sqrt(-h[0])))` | `h=[-25,-10,-9,-4,-8], h[0]=-25` | `h=[-10,-8,-9,-4,-5]` |
| `heapreplace(h, -int(sqrt(-h[0])))` | `h=[-10,-8,-9,-4,-5], h[0]=-10` | `h=[-9,-8,-3,-4,-5]` |
| 返回 `-sum(h)` | `gifts=[25,64,9,4,100], k=4, h=[-9,-8,-3,-4,-5]` | `29` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

从最大的一堆取完礼物后，它还一定最大吗？下一轮怎样让剩余数量重新参加比较？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（大根堆）**。

样例 1 中，观察本行执行后 pq 的变化（节选）  [25] → [64,25] → [64,25,9] → [64,25,9,4]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 pq 放入下一个候选，考虑 v
2. k 满足什么边界关系才继续循环？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int v : gifts) {
            /* TODO 1 · 向 pq 放入下一个候选，考虑 v */;
        }
        while (/* TODO 2 · k 满足什么边界关系才继续循环？ */) {
            pq.offer((int) Math.sqrt(pq.poll()));
        }
        long ans = 0;
        for (int v : pq) {
            ans += v;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（大根堆）</summary>

```java
class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int v : gifts) {
            pq.offer(v);
        }
        while (k-- > 0) {
            pq.offer((int) Math.sqrt(pq.poll()));
        }
        long ans = 0;
        for (int v : pq) {
            ans += v;
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2558TakeGiftsFromTheRichestPile`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.simulation`。题目入口 `pickGifts`。各语言的实现编号见第 11 节。

`python3 run.py --id 2558 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2558 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 优先队列（大根堆）：每次把当前最多的一堆礼物改成 \lfloor\sqrt{\,\cdot\,}\rfloor，共 k 次，求剩余总和。每次扫描找最大堆， k,n\le 10^3 尚可，但堆能直接给出当前最大。   大根堆弹出堆顶、压回其平方根（向下取整），重复 k 次后再求和。

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(k)` 改为 `range(k - 1)`，循环非空时就会少处理最后一项。本地样例 1 的参数为 `[[25,64,9,4,100],4]`，修改后得到 `36`，参考结果为 `29`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大根堆） | 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 gifts 的长度。 |
| Java 2 · Python 2 · C++ 2 | 模拟 | 时间: O(n * k) 空间: O(1) extra space. |
| Java 3 | 堆 | 时间复杂度：O(n + klog n)，其中 n 为 gifts 的长度。堆化需要 O(n) 的时间（证明见下）。每次修改堆顶，需要 O(log n) 的时间。计算平方根有专门的 CPU 指令，可以视为 O(1) 时间。所以总的时间复杂度为 O(n + klog n)。 空间复杂度：O(1)。 从 Java 代码的实现上看，堆化（heapify）的时间复杂度「似乎」是 O(nlog n) 的，果真如此吗？注意堆中大部分节点都集中在下层，`sink` 中的循环没几次就结束了。假设堆是一棵满二叉树，那么倒数第二层有 ⌈\dfrac{n}{4}⌉ 个节点，这些节点在 `sink` 中至多循环一次。倒数第三层有 ⌈\dfrac{n}{8}⌉ 个节点，这些节点在 `sink` 中至多循环两次。依此类推，总的循环次数至多为 所以堆化的时间复杂度为 O(n)。 |
| C++ 3 | Max-堆 | 时间: 空间: O(n) |

## 12 · 解法与取舍

先对照 **优先队列（大根堆）** 与 **模拟**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（大根堆） · 补充实现</summary>

```python
class Solution:
    def pickGifts(self, gifts: list[int], k: int) -> int:
        h = [-v for v in gifts]
        heapify(h)
        for _ in range(k):
            heapreplace(h, -int(sqrt(-h[0])))
        return -sum(h)
```

</details>

<details>
<summary>模拟</summary>

The most straightforward approach simulates the process exactly as described. Each second, we find the pile with the most gifts, take gifts from it, and leave behind the floor of its square root. After `k` seconds, we sum up all remaining gifts. Finding the maximum each time requires scanning all piles.

</details>

<details>
<summary>堆</summary>

维护一些数的最大值，可以最大堆模拟。

循环 $k$ 次。每次循环，弹出堆顶 $top$，然后把 $≤ft⌊\sqrt{top}\right⌋$ 入堆。

循环结束后，堆中所有元素之和就是答案。

1. 如果堆顶等于 $1$，说明堆中所有元素都为 $1$。由于 $\sqrt{1} = 1$，后续操作无法修改任何元素，可以直接退出循环。
2. 原地堆化（heapify）可以做到 $O(1)$ 的空间复杂度。部分语言用的标准库自带的堆化函数。关于堆化是如何实现的，可以看下面的 Java 代码。

</details>

<details>
<summary>Max-堆</summary>

Finding the maximum element repeatedly is expensive with a linear scan. A max-heap keeps the largest element at the top, allowing O(log `n`) extraction and insertion. Each second, we pop the maximum, compute its square root, and push the result back. This is much faster when `k` is large relative to `n`.

</details>

## 13 · 面试追问

**把条件换成「1405 最长快乐字符串」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接

</details>

## 14 · 英文回答

> I’ll walk through one step of `pickGifts` using the Python version. With `gifts=[25,64,9,4,100], k=4, h=[-9,-8,-3,-4,-5]`, the expression `-sum(h)` returns `29`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |
| [2593 标记所有元素后数组的分数](<LT_2593_堆与TopK_标记所有元素后数组的分数.md>) | 优先队列（小根堆）：反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。   小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [632 最小区间](<../02_多路归并与调度/LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [1424 对角线遍历 II](<../02_多路归并与调度/LT_1424_堆与TopK_对角线遍历_II.md>) | 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/take-gifts-from-the-richest-pile/) · [美国站](https://leetcode.com/problems/take-gifts-from-the-richest-pile/) · [中文官方正文](https://leetcode.cn/problems/take-gifts-from-the-richest-pile/solutions/cong-shu-liang-zui-duo-de-dui-qu-zou-li-kt246/)

官方正文列出 方法一：最大堆。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md) · [C++2 / C++3 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md) · [Java3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/331/a/2558.md)

公司样本命中 Google、Amazon、Meta。F 频率 6.15，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 5.0。

</details>
