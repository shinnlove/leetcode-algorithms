# LT_0275_二分查找_H_指数_II

[Java（1 解）](<java/LT0275HIndexIi.java>) · [Python（1 解）](<python/lt0275_h_index_ii.py>) · [C++（1 解）](<cpp/LT0275HIndexIi.cpp>)

全局 **#1453 / 2000** · **22.88 分** · 中等 · 04_二分查找 / 01_有序查找与边界

中国站 275 · 美国站 275 · H-Index II · 数组、二分查找

[中国站](https://leetcode.cn/problems/h-index-ii/) · [美国站](https://leetcode.com/problems/h-index-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 citations ，其中 citations[i] 表示研究者的第 i 篇论文被引用的次数， citations 已经按照 非降序排列 。计算并返回该研究者的 h 指数。

h 指数的定义 ：h 代表“高引用次数”（high citations），给定研究者至少发表了 h 篇论文，且每篇论文至少被引用了 h 次的最大的 h 值。

请你设计并实现对数时间复杂度的算法解决此问题。

n == citations.length
1 <= n <= 10^(5)
0 <= citations[i] <= 1000
citations 按 升序排列

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `citations = [0,1,3,5,6]` | `3` |
| 2 | `citations = [1,2,100]` | `2` |

先试算 `hIndex` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

数组已升序，上一题的排序可以省去。

## 04 · 找到瓶颈

$citations[n-h]≥ h$ 当且仅当 $h$ 可行，对 $h$ 二分即可在对数时间内得到最大 $h$。

## 05 · 推导算法

<details>
<summary>查看推导 · 二分查找</summary>

数组已升序，上一题的排序可以省去。 $citations[n-h]≥ h$ 当且仅当 $h$ 可行，对 $h$ 二分即可在对数时间内得到最大 $h$。

**对照 Java 的关键语句**

1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `citations = [0,1,3,5,6]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `n = len(citations)` | `citations=[0,1,3,5,6]` | `n=5` |
| `left, right = (0, n)` | `n=5` | `left=0, right=5` |
| `mid = left + right + 1 >> 1` | `left=0, right=5` | `mid=3` |
| 判断 `citations[n - mid] >= mid` | `citations[2]=3, n=5, mid=3` | `True` |
| `left = mid` | `mid=3` | `left=3` |
| `mid = left + right + 1 >> 1` | `left=3, right=5` | `mid=4` |
| 判断 `citations[n - mid] >= mid` | `citations[1]=1, n=5, mid=4` | `False` |
| `right = mid - 1` | `mid=4` | `right=3` |
| 返回 `left` | `citations=[0,1,3,5,6], left=3` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

假设想验证 H 指数至少为 4。引用次数已升序排列，只看哪一篇论文就能知道够不够 4 篇？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **二分查找**。

先判断中点能否成为答案，再决定更新边界时是否需要跨过它。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. citations、mid、n 满足什么关系时应保留下面的区间？
2. 依据当前判断更新边界，决定是否保留 mid
3. 用 n、left 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int left = 0, right = n;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (/* TODO 1 · citations、mid、n 满足什么关系时应保留下面的区间？ */) {
                right = mid;
            } else {
                left = /* TODO 2 · 依据当前判断更新边界，决定是否保留 mid */;
            }
        }
        return /* TODO 3 · 用 n、left 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 二分查找</summary>

```java
class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int left = 0, right = n;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (citations[mid] >= n - mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return n - left;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0275HIndexIi`，包名 `com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary`。题目入口 `hIndex`。各语言的实现编号见第 11 节。

`python3 run.py --id 275 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 275 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `citations[mid] >= n - mid`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　在 [2,2,2,5] 中找第一个 2。中点相等只说明找到一个 2，左侧还可能有更早的位置。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 二分查找 | 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>二分查找 · 补充实现</summary>

```python
class Solution:
    def hIndex(self, citations: list[int]) -> int:
        n = len(citations)
        left, right = 0, n
        while left < right:
            mid = (left + right + 1) >> 1
            if citations[n - mid] >= mid:
                left = mid
            else:
                right = mid - 1
        return left
```

</details>

## 13 · 面试追问

**把条件换成「274 H 指数」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「H 指数」的排序，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `hIndex` using the Python version. With `citations[2]=3, n=5, mid=3`, the condition `citations[n - mid] >= mid` evaluates to `True`.

> I decide which side of the midpoint is safe to discard. The remaining range must shrink on every iteration.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [274 H 指数](<../../21_排序与分治/01_排序实现与比较器/LT_0274_排序与分治_H_指数.md>) | 题面列出的相似题。对照「H 指数」的排序，观察输入条件与返回值的变化。 |
| [33 搜索旋转排序数组](<LT_0033_二分查找_搜索旋转排序数组.md>) | 同一专题。比较「搜索旋转排序数组」的二分查找与本题的二分查找各自维护什么状态。 |
| [162 寻找峰值](<LT_0162_二分查找_寻找峰值.md>) | 同一专题。比较「寻找峰值」的二分查找与本题的二分查找各自维护什么状态。 |
| [34 在排序数组中查找元素的第一个和最后一个位置](<LT_0034_二分查找_在排序数组中查找元素的第一个和最后一个位置.md>) | 同一专题。比较「在排序数组中查找元素的第一个和最后一个位置」的两次边界二分与本题的二分查找各自维护什么状态。 |
| [4 寻找两个正序数组的中位数](<LT_0004_二分查找_寻找两个正序数组的中位数.md>) | 同一专题。比较「寻找两个正序数组的中位数」的分治与本题的二分查找各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/h-index-ii/) · [美国站](https://leetcode.com/problems/h-index-ii/) · [中文官方正文](https://leetcode.cn/problems/h-index-ii/solutions/h-zhi-shu-ii-by-leetcode-solution-si7h/)

官方正文列出 方法一：二分查找。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md)

公司样本命中 Google、Meta。F 频率 6.28，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
