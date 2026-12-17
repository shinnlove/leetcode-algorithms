# LT_1424_堆与TopK_对角线遍历_II

[Java（3 解）](<java/LT1424DiagonalTraverseII.java>) · [Python（2 解）](<python/lt1424_diagonal_traverse_ii.py>) · [C++（3 解）](<cpp/LT1424DiagonalTraverseII.cpp>)

全局 **#0764 / 2000** · **34.41 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 1424 · 美国站 1424 · Diagonal Traverse II · 数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/diagonal-traverse-ii/) · [美国站](https://leetcode.com/problems/diagonal-traverse-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个列表 nums ，里面每一个元素都是一个整数列表。请你依照下面各图的规则，按顺序返回 nums 中对角线上的整数。

1 <= nums.length <= 10^5
1 <= nums[i].length <= 10^5
1 <= nums[i][j] <= 10^9
nums 中最多有 10^5 个数字。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [[1,2,3],[4,5,6],[7,8,9]]` | `[1,4,2,7,5,3,8,6,9]` |
| 2 | `nums = [[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]` | `[1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]` |

把每个值做成三元组 $(i+j,j,v)$ 排序后取出第三维，即可得到题目要求的顺序。

## 03 · 先想一个直接做法

矩阵行长度不一，总元素达 $10^5$，按对角线模拟指针容易越界。

## 04 · 找到瓶颈

同一对角线上 $i+j$ 相同，对角线按 $i+j$ 递增，同一条内按 $j$ 递增（即从上到下、从右到左的遍历顺序）。

## 05 · 推导算法

<details>
<summary>查看推导 · 排序</summary>

矩阵行长度不一，总元素达 $10^5$，按对角线模拟指针容易越界。同一对角线上 $i+j$ 相同，对角线按 $i+j$ 递增，同一条内按 $j$ 递增（即从上到下、从右到左的遍历顺序）。
把每个值做成三元组 $(i+j,j,v)$ 排序后取出第三维，即可得到题目要求的顺序。

我们观察到：

- 每一条对角线上的 $i + j$ 的值都是相同的；
- 下一条对角线的 $i + j$ 的值比前一条对角线的大；
- 在同一条对角线中的 $i + j$ 是相同的，而 $j$ 值是从小到大递增。

因此，我们将所有数字以 $(i, j, nums[i][j])$ 的形式存进 $arr$，然后按照前两项排序。最后返回 $arr$ 所有元素下标为 $2$ 的值组成的数组即可。

**对照 Java 的关键语句**

1. 矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。 把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [[1,2,3],[4,5,6],[7,8,9]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `arr = []` | — | `arr=[]` |
| 取一项 | `nums=[[1,2,3],[4,5,6],[7,8,9]]` | `i=0, row=[1,2,3]` |
| `arr.append((i + j, j, v))` | `i=0, j=0, v=1` | `arr=[(0,0,1)]` |
| `arr.append((i + j, j, v))` | `i=0, j=2, v=3` | `arr=[(0,0,1),(1,1,2),(2,2,3)]` |
| `arr.append((i + j, j, v))` | `i=1, j=1, v=5` | `arr=[(0,0,1),(1,1,2),(2,2,3),(1,0,4),(2,1,5)]` |
| 取一项 | `row=[7,8,9], nums=[[1,2,3],[4,5,6],[7,8,9]]` | `j=0, v=7` |
| `arr.sort()` | `arr=[(0,0,1),(1,1,2),(2,2,3),(1,0,4),(2,1,5),…]` | `arr=[(0,0,1),(1,0,4),(1,1,2),(2,0,7),(2,1,5),…]` |
| 返回 `[v[2] for v in arr]` | `nums=[[1,2,3],[4,5,6],[7,8,9]], v=9` | `[1,4,2,7,5,3,8,6,9]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

看坐标 (2,0)、(1,1)、(0,2)，它们为什么在同一条对角线上？同组内又按什么顺序读？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **排序**。

矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。 把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 arr 写入本轮所需的元素，考虑 i、j、nums
2. 为 arr 选择排序键和方向，考虑相等情况
3. 用 arr、i 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        List<int[]> arr = new ArrayList<>();
        for (int i = 0; i < nums.size(); ++i) {
            for (int j = 0; j < nums.get(i).size(); ++j) {
                /* TODO 1 · 向 arr 写入本轮所需的元素，考虑 i、j、nums */;
            }
        }

        /* TODO 2 · 为 arr 选择排序键和方向，考虑相等情况 */;
        int[] ans = new int[arr.size()];
        for (int i = 0; i < arr.size(); ++i) {
            ans[i] = /* TODO 3 · 用 arr、i 选取正确的下标并计算本轮的值 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 排序</summary>

```java
class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        List<int[]> arr = new ArrayList<>();
        for (int i = 0; i < nums.size(); ++i) {
            for (int j = 0; j < nums.get(i).size(); ++j) {
                arr.add(new int[] {i + j, j, nums.get(i).get(j)});
            }
        }

        arr.sort((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        int[] ans = new int[arr.size()];
        for (int i = 0; i < arr.size(); ++i) {
            ans[i] = arr.get(i)[2];
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1424DiagonalTraverseII`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `findDiagonalOrder`。各语言的实现编号见第 11 节。

`python3 run.py --id 1424 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1424 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序。

**改错一处会怎样？** 在 Python 解法 1 中，把 `i + j` 改为 `i - j`，计算时用反了加减号。本地样例 1 的参数为 `[[[1,2,3],[4,5,6],[7,8,9]]]`，修改后得到 `[3,2,6,1,5,9,4,8,7]`，参考结果为 `[1,4,2,7,5,3,8,6,9]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 中元素的个数。 |
| Java 2 | 队列 | 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。 |
| Java 3 | 哈希表 | 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。 |
| Python 2 · C++ 2 | 广度优先搜索 | 时间 O(m * n)，空间 O(m) |
| C++ 3 | 位运算 | 时间 O(m * n)，空间 O(m * n) |

## 12 · 解法与取舍

先对照 **排序** 与 **队列**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>排序 · 补充实现</summary>

```python
class Solution:
    def findDiagonalOrder(self, nums: list[list[int]]) -> list[int]:
        arr = []
        for i, row in enumerate(nums):
            for j, v in enumerate(row):
                arr.append((i + j, j, v))
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr.sort()
        return [v[2] for v in arr]
```

</details>

<details>
<summary>队列</summary>

用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>哈希表</summary>

完整实现位于本题的 Java 文件。返回处 `return list.stream().mapToInt(Integer -> Integer).toArray()` 给出了这一版最终取值的位置。

</details>

<details>
<summary>广度优先搜索</summary>

用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>位运算</summary>

完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「355 设计推特」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10

</details>

## 14 · 英文回答

> I’ll walk through one step of `findDiagonalOrder` using the Python version. With `nums=[[1,2,3],[4,5,6],[7,8,9]], v=9`, the expression `[v[2] for v in arr]` returns `[1,4,2,7,5,3,8,6,9]`.

> I choose a sort key that puts related elements together. I check the tie rule and whether the original positions matter.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [355 设计推特](<LT_0355_堆与TopK_设计推特.md>) | 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/diagonal-traverse-ii/) · [美国站](https://leetcode.com/problems/diagonal-traverse-ii/) · [中文官方正文](https://leetcode.com/problems/diagonal-traverse-ii/editorial/)

官方正文列出 Approach 1: Group Elements by the Sum of Row and Column Indices、Approach 2: Breadth First Search。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1424_diagonal_traverse_ii/Solution.java) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1424.java) · [C++2 / C++3 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/diagonal-traverse-ii.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 11.51，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

</details>
