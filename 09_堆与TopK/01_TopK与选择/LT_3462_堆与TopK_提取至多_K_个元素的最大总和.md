# LT_3462_堆与TopK_提取至多_K_个元素的最大总和

[Java（3 解）](<java/LT3462MaximumSumWithAtMostKElements.java>) · [Python（2 解）](<python/lt3462_maximum_sum_with_at_most_k_elements.py>) · [C++（2 解）](<cpp/LT3462MaximumSumWithAtMostKElements.cpp>)

全局 **#1464 / 2000** · **22.76 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3462 · 美国站 3462 · Maximum Sum With at Most K Elements · 贪心、数组、矩阵、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/maximum-sum-with-at-most-k-elements/) · [美国站](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个大小为 n x m 的二维矩阵 grid ，以及一个长度为 n 的整数数组 limits ，和一个整数 k 。你的目标是从矩阵 grid 中提取出 至多 k 个元素，并计算这些元素的最大总和，提取时需满足以下限制 ：

从 grid 的第 i 行提取的元素数量不超过 limits[i] 。

返回最大总和。

给你一个大小为 n x m 的二维矩阵 grid ，以及一个长度为 n 的整数数组 limits ，和一个整数 k 。你的目标是从矩阵 grid 中提取出 至多 k 个元素，并计算这些元素的最大总和，提取时需满足以下限制 ：

从 grid 的第 i 行提取的元素数量不超过 limits[i] 。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `grid = [[1,2],[3,4]], limits = [1,2], k = 2` | `7` |
| 2 | `grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3` | `21` |

先在行内排序，只保留该行最大的 $limit$ 个，再在这些候选里选 $k$ 个最大。

## 03 · 先想一个直接做法

每行至多取 $limits[i]$ 个，总共至多 $k$ 个，求和最大。

## 04 · 找到瓶颈

应优先取全局最大的合法格子。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（小根堆）</summary>

每行至多取 $limits[i]$ 个，总共至多 $k$ 个，求和最大。应优先取全局最大的合法格子。 先在行内排序，只保留该行最大的 $limit$ 个，再在这些候选里选 $k$ 个最大。 小根堆维持当前选中的 $k$ 个数：行内从大到小入堆，堆超过 $k$ 就弹出最小值。堆内之和即答案。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 limit 的变化（节选）  1 → 2。
2. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
3. 先允许第 k+1 个候选进入，再按堆顶的优先级淘汰一项，新加入的也可能马上出局。
4. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `grid = [[1,2],[3,4]], limits = [1,2], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pq = []` | — | `pq=[]` |
| `nums.sort()` | `nums=[1,2]` | `nums=[1,2]` |
| `heappush(pq, nums.pop())` | `pq=[], nums=[1,2]` | `pq=[2]` |
| `nums.sort()` | `nums=[3,4]` | `nums=[3,4]` |
| `heappush(pq, nums.pop())` | `pq=[2], nums=[3,4]` | `pq=[2,4]` |
| 判断 `len(pq) > k` | `pq=[2,4,3], k=2, grid=[[1],[]]` | `True` |
| `heappop(pq)` | `pq=[2,4,3]` | `pq=[3,4]` |
| 返回 `sum(pq)` | `grid=[[1],[]], limits=[1,2], k=2` | `7` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

小根堆维持当前选中的 $k$ 个数：行内从大到小入堆，堆超过 $k$ 就弹出最小值。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（小根堆）**。

样例 1 中，观察本行执行后 limit 的变化（节选）  1 → 2。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 将 nums 排成后续扫描需要的顺序
2. 向 pq 放入下一个候选，考虑 nums、j
3. pq、k 何时满足数量限制或触发边界处理？
4. 从 pq 移除本轮不再需要的元素

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long maxSum(int[][] grid, int[] limits, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int n = grid.length;
        for (int i = 0; i < n; ++i) {
            int[] nums = grid[i];
            int limit = limits[i];

            /* TODO 1 · 将 nums 排成后续扫描需要的顺序 */;
            for (int j = 0; j < limit; ++j) {
                /* TODO 2 · 向 pq 放入下一个候选，考虑 nums、j */;
                if (/* TODO 3 · pq、k 何时满足数量限制或触发边界处理？ */) {
                    /* TODO 4 · 从 pq 移除本轮不再需要的元素 */;
                }
            }
        }
        long ans = 0;
        for (int x : pq) {
            ans += x;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（小根堆）</summary>

```java
class Solution {
    public long maxSum(int[][] grid, int[] limits, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int n = grid.length;
        for (int i = 0; i < n; ++i) {
            int[] nums = grid[i];
            int limit = limits[i];

            Arrays.sort(nums);
            for (int j = 0; j < limit; ++j) {
                pq.offer(nums[nums.length - j - 1]);
                if (pq.size() > k) {
                    pq.poll();
                }
            }
        }
        long ans = 0;
        for (int x : pq) {
            ans += x;
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3462MaximumSumWithAtMostKElements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maxSum`。各语言的实现编号见第 11 节。

`python3 run.py --id 3462 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3462 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `len(pq) > k` 改为 `len(pq) >= k`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `[[[1,2],[3,4]],[1,2],2]`，修改后得到 `4`，参考结果为 `7`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(nm(log m + log k))，空间复杂度 O(k)。其中 n 和 m 分别为矩阵 grid 的行数和列数。 |
| Java 2 | 动态规划、排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Java 3 | 堆、排序 | 时间 O(nmlog nm)，空间 O(k) |
| Python 2 · C++ 2 | 贪心, 快速选择 | 时间 O(n * m)，空间 O(1) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（小根堆）** 与 **动态规划、排序**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def maxSum(self, grid: list[list[int]], limits: list[int], k: int) -> int:
        pq = []
        for nums, limit in zip(grid, limits):
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            nums.sort()
            for _ in range(limit):
                heappush(pq, nums.pop())
                if len(pq) > k:
                    # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    heappop(pq)
        return sum(pq)
```

</details>

<details>
<summary>动态规划、排序</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

<details>
<summary>堆、排序</summary>

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>贪心, 快速选择</summary>

完整实现位于本题的 Python 文件。返回处 `return sum(candidates[i] for i in range(k))` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `maxSum` using the Python version. With `pq=[2,4,3], k=2, grid=[[1],[]]`, the condition `len(pq) > k` evaluates to `True`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 同一专题。比较「矩阵中战斗力最弱的 K 行」的题解实现与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [1738 找出第 K 大的异或坐标值](<LT_1738_堆与TopK_找出第_K_大的异或坐标值.md>) | 同一专题。比较「找出第 K 大的异或坐标值」的二维前缀异或 + 排序或快速选择与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的贪心 + 优先队列（小根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-sum-with-at-most-k-elements/) · [美国站](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/) · [官方正文未核实](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3462_maximum_sum_with_at_most_k_elements/Solution.java) · [Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3462.%20Maximum%20Sum%20With%20at%20Most%20K%20Elements) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-with-at-most-k-elements.cpp)

公司样本命中 Amazon。F 频率 6.46，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>
