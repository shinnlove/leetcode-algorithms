# LT_0885_矩阵与模拟_螺旋矩阵_III

[Java（2 解）](<java/LT0885SpiralMatrixIii.java>) · [Python（2 解）](<python/lt0885_spiral_matrix_iii.py>) · [C++（1 解）](<cpp/LT0885SpiralMatrixIii.cpp>)

全局 **#1692 / 2000** · **20.95 分** · 中等 · 16_矩阵与模拟 / 01_矩阵变换与模拟

中国站 885 · 美国站 885 · Spiral Matrix III · 数组、矩阵、模拟

[中国站](https://leetcode.cn/problems/spiral-matrix-iii/) · [美国站](https://leetcode.com/problems/spiral-matrix-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

在 rows x cols 的网格上，你从单元格 (rStart, cStart) 面朝东面开始。网格的西北角位于第一行第一列，网格的东南角位于最后一行最后一列。

你需要以顺时针按螺旋状行走，访问此网格中的每个位置。每当移动到网格的边界之外时，需要继续在网格之外行走（但稍后可能会返回到网格边界）。

最终，我们到过网格的所有 rows x cols 个空间。

按照访问顺序返回表示网格位置的坐标列表。

1 <= rows, cols <= 100
0 <= rStart < rows
0 <= cStart < cols

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `rows = 1, cols = 4, rStart = 0, cStart = 0` | `[[0,0],[0,1],[0,2],[0,3]]` |
| 2 | `rows = 5, cols = 6, rStart = 1, cStart = 4` | `[[1,4],[1,5],[2,5],[2,4],[2,3],[1,3],[0,3],[0,4],[0,5],[3,5],[3,4],[3,3],[3,2],[2,2],[1,2],[0,2],[4,5],[4,4],[4,3],[4,2],[4,1],[3,1],[2,1],[1,1],[0,1],[4,0],[3,0],[2,0],[1,0],[0,0]]` |

按方向与当前步长前进，落在界内则记录。

## 03 · 先想一个直接做法

从给定起点按东、南、西、北螺旋走遍网格。

## 04 · 找到瓶颈

步长模式为 $1,1,2,2,3,3,\ldots$，网格至多 $100× 100$，模拟即可。

## 05 · 推导算法

<details>
<summary>查看推导 · 逐项维护状态</summary>

从给定起点按东、南、西、北螺旋走遍网格。步长模式为 $1,1,2,2,3,3,\ldots$，网格至多 $100× 100$，模拟即可。 按方向与当前步长前进，落在界内则记录。走完东南后步长加一，走完西北后再加一。收集满 $rows· cols$ 个点即停。

**对照 Java 的关键语句**

1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
2. 样例 1 中，观察本行执行后 r 的变化（节选）  0 → 1 → 0 → -1。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `rows = 1, cols = 4, rStart = 0, cStart = 0`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = [[rStart, cStart]]` | `rStart=0, cStart=0` | `ans=[[0,0]]` |
| `ans.append([rStart, cStart])` | `rStart=0, cStart=1, ans=[[0,0]]` | `ans=[[0,0],[0,1]]` |
| `k += 2` | `k=1` | `k=3` |
| `ans.append([rStart, cStart])` | `rStart=0, cStart=2, ans=[[0,0],[0,1]]` | `ans=[[0,0],[0,1],[0,2]]` |
| `cStart += dc` | `cStart=-1, dc=-1` | `cStart=-2` |
| `rStart += dr` | `rStart=-1, dr=-1` | `rStart=-2` |
| `ans.append([rStart, cStart])` | `rStart=0, cStart=3, ans=[[0,0],[0,1],[0,2]]` | `ans=[[0,0],[0,1],[0,2],[0,3]]` |
| 返回 `ans` | `rows=1, cols=4, rStart=0` | `[[0,0],[0,1],[0,2],[0,3]]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

走完东南后步长加一，走完西北后再加一。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **逐项维护状态**。

从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. cnt 满足什么条件可立即得出结果？
2. dk 满足什么边界关系才继续循环？
3. rStart、rows、cStart 如何比较？注意等号归哪一侧
4. 用 rStart、cStart 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int cnt = rows * cols;
        int[][] ans = new int[cnt][2];
        ans[0] = new int[] {rStart, cStart};
        if (/* TODO 1 · cnt 满足什么条件可立即得出结果？ */) {
            return ans;
        }
        for (int k = 1, idx = 1;; k += 2) {
            int[][] dirs = new int[][] {{0, 1, k}, {1, 0, k}, {0, -1, k + 1}, {-1, 0, k + 1}};
            for (int[] dir : dirs) {
                int r = dir[0], c = dir[1], dk = dir[2];
                while (/* TODO 2 · dk 满足什么边界关系才继续循环？ */) {
                    rStart += r;
                    cStart += c;
                    if (/* TODO 3 · rStart、rows、cStart 如何比较？注意等号归哪一侧 */) {
                        ans[idx++] = /* TODO 4 · 用 rStart、cStart 选取正确的下标并计算本轮的值 */;
                        if (/* TODO 5 · idx、cnt 满足什么条件可立即得出结果？ */) {
                            return ans;
                        }
                    }
                }
            }
        }
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 逐项维护状态</summary>

```java
class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int cnt = rows * cols;
        int[][] ans = new int[cnt][2];
        ans[0] = new int[] {rStart, cStart};
        if (cnt == 1) {
            return ans;
        }
        for (int k = 1, idx = 1;; k += 2) {
            int[][] dirs = new int[][] {{0, 1, k}, {1, 0, k}, {0, -1, k + 1}, {-1, 0, k + 1}};
            for (int[] dir : dirs) {
                int r = dir[0], c = dir[1], dk = dir[2];
                while (dk-- > 0) {
                    rStart += r;
                    cStart += c;
                    if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols) {
                        ans[idx++] = new int[] {rStart, cStart};
                        if (idx == cnt) {
                            return ans;
                        }
                    }
                }
            }
        }
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0885SpiralMatrixIii`，包名 `com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation`。题目入口 `spiralMatrixIII`。各语言的实现编号见第 11 节。

`python3 run.py --id 885 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 885 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `cnt == 1`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　螺旋遍历只剩一行时，走完上边就可能结束。继续无条件遍历下边会把这一行再读一遍。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 逐项维护状态 | 设远角与起点最大切比雪夫距离为 R，螺旋行走 O(R²)，除返回坐标外辅助 O(1)。 |
| Java 2 | 递归调用实现 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 2 | 逐项维护状态 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |

## 12 · 解法与取舍

先对照 **逐项维护状态** 与 **递归调用实现**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>逐项维护状态 · 补充实现</summary>

```python
class Solution:
    def spiralMatrixIII(
        self, rows: int, cols: int, rStart: int, cStart: int
    ) -> list[list[int]]:
        ans = [[rStart, cStart]]
        if rows * cols == 1:
            return ans
        k = 1
        while True:
            for dr, dc, dk in [[0, 1, k], [1, 0, k], [0, -1, k + 1], [-1, 0, k + 1]]:
                for _ in range(dk):
                    rStart += dr
                    cStart += dc
                    if 0 <= rStart < rows and 0 <= cStart < cols:
                        ans.append([rStart, cStart])
                        if len(ans) == rows * cols:
                            return ans
            k += 2
```

</details>

<details>
<summary>递归调用实现</summary>

代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return localX` 给出了这一版最终取值的位置。

</details>

<details>
<summary>逐项维护状态</summary>

这个题目和普通的矩阵遍历的区别就是，它可以走到矩阵的外边。但这也降低了难度。

既然如此，那么我们就完全可以直接按照自己的步骤去走就行，当走到矩阵内部的时候，才去添加到结果之中。

所以，使用了一个生成器，每次就生成下一步走到哪了，不考虑外界条件。然后调用这个生成器，判断是否在矩阵之中并且是否所有的位置都已经遍历了。

代码如下：

</details>

## 13 · 面试追问

**把条件换成「54 螺旋矩阵」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「螺旋矩阵」的模拟，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `spiralMatrixIII` using the Python version. With `rows=1, cols=4, rStart=0`, the expression `ans` returns `[[0,0],[0,1],[0,2],[0,3]]`.

> I map source coordinates to destination coordinates and check the corners before deciding whether an in-place update is safe.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [54 螺旋矩阵](<LT_0054_矩阵与模拟_螺旋矩阵.md>) | 题面列出的相似题。对照「螺旋矩阵」的模拟，观察输入条件与返回值的变化。 |
| [59 螺旋矩阵 II](<LT_0059_矩阵与模拟_螺旋矩阵_II.md>) | 题面列出的相似题。对照「螺旋矩阵 II」的模拟，观察输入条件与返回值的变化。 |
| [289 生命游戏](<LT_0289_矩阵与模拟_生命游戏.md>) | 同一专题。比较「生命游戏」的原地标记与本题的题解实现各自维护什么状态。 |
| [498 对角线遍历](<LT_0498_矩阵与模拟_对角线遍历.md>) | 同一专题。比较「对角线遍历」的定点遍历与本题的题解实现各自维护什么状态。 |
| [867 转置矩阵](<LT_0867_矩阵与模拟_转置矩阵.md>) | 同一专题。比较「转置矩阵」的模拟与本题的题解实现各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/spiral-matrix-iii/) · [美国站](https://leetcode.com/problems/spiral-matrix-iii/) · [中文官方正文](https://leetcode.cn/problems/spiral-matrix-iii/solutions/luo-xuan-ju-zhen-iii-by-leetcode/)

官方正文列出 方法：螺旋形行走。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0885_spiral_matrix_iii/Solution.java) · [Python2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/885.%20Spiral%20Matrix%20III%20%E8%9E%BA%E6%97%8B%E7%9F%A9%E9%98%B5%20III.md)

公司样本命中 Google、Meta。F 频率 4.35，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
