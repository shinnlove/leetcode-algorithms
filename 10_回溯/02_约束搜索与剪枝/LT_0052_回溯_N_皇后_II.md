# LT_0052_回溯_N_皇后_II

[Java（3 解）](<java/LT0052NQueensII.java>) · [Python（3 解）](<python/lt0052_n_queens_ii.py>) · [C++（3 解）](<cpp/LT0052NQueensII.cpp>)

全局 **#0251 / 2000** · **54.04 分** · 困难 · 10_回溯 / 02_约束搜索与剪枝

中国站 52 · 美国站 52 · N-Queens II · 回溯、X 算法

[中国站](https://leetcode.cn/problems/n-queens-ii/) · [美国站](https://leetcode.com/problems/n-queens-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

n 皇后问题 研究的是如何将 n 个皇后放置在 n × n 的棋盘上，并且使皇后彼此之间不能相互攻击。

给你一个整数 n ，返回 n 皇后问题 不同的解决方案的数量。

1 <= n <= 9

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 4` | `2` |
| 2 | `n = 1` | `1` |

从上到下记录各行皇后所在的列，列号从 1 算起。4 阶棋盘恰有 [2,4,1,3] 和 [3,1,4,2] 两种合法放法，彼此镜像也要分别计数。

## 03 · 先想一个直接做法

枚举所有列号排列，每行放一个皇后，再检查是否存在两个皇后共用一条斜线。

## 04 · 找到瓶颈

若前两行已经冲突，继续枚举剩余行毫无意义。按行放置，记录已占用的列和两组斜线，就能在下一个皇后落子前排除冲突。

## 05 · 推导算法

<details>
<summary>查看推导 · 回溯</summary>

本题只要求方案数，不必输出棋盘。若先构造全部解再计数， $n ≤ 9$ 可以完成，但字符串与棋盘拷贝都是多余开销。
约束与 N 皇后相同：每行恰好一个皇后，列与两条对角线互不冲突，仍可用数组 $O(1)$ 标记占用。
因此同样按行回溯，到达第 $n$ 行时将计数加一即可，无需维护棋盘。

我们设计一个函数 $dfs(i)$，表示从第 $i$ 行开始搜索，搜索到的结果累加到答案中。

在第 $i$ 行，我们枚举第 $i$ 行的每一列，如果当前列不与前面已经放置的皇后发生冲突，那么我们就可以放置一个皇后，然后继续搜索下一行，即调用 $dfs(i + 1)$。

如果发生冲突，那么我们就跳过当前列，继续枚举下一列。

判断是否发生冲突，我们需要用三个数组分别记录每一列、每一条正对角线、每一条反对角线是否已经放置了皇后。

具体地，我们用 $cols$ 数组记录每一列是否已经放置了皇后，用 $dg$ 数组记录每一条正对角线是否已经放置了皇后，用 $udg$ 数组记录每一条反对角线是否已经放置了皇后。

**对照 Java 的关键语句**

1. 本题只要求方案数，不必输出棋盘。若先构造全部解再计数， n \le 9 可以完成，但字符串与棋盘拷贝都是多余开销。 约束与 N 皇后相同：每行恰好一个皇后，列与两条对角线互不冲突，仍可用数组 O(1) 标记占用。 因此同样按行回溯，到达第 n 行时将计数加一即可，无需维护棋盘。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 4`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `cols = [False] * 10` | — | `cols=[False,False,False,False,False,False,False,…]` |
| 判断 `i == n` | `i=0, n=4` | `False` |
| `cols[j] = dg[a] = udg[b] = True` | `j=1, a=3, b=5` | `cols[1]=True, dg[3]=True, udg[5]=True` |
| `ans += 1` | `ans=0` | `ans=1` |
| `ans += 1` | `ans=1` | `ans=2` |
| 判断 `cols[j] or dg[a] or udg[b]` | `cols[0]=True, j=0, dg[3]=True` | `True` |
| `cols[j] = dg[a] = udg[b] = False` | `j=3, a=3, b=1` | `cols[3]=False, dg[3]=False, udg[1]=False` |
| 返回 `ans` | `n=4, ans=2` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

从 (i,j) 向右下走一步，行列之差不变。向左下走一步，行列之和不变。差值可能为负，因此代码给它加上 n 再用作下标。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **回溯**。

本题只要求方案数，不必输出棋盘。若先构造全部解再计数， n \le 9 可以完成，但字符串与棋盘拷贝都是多余开销。 约束与 N 皇后相同：每行恰好一个皇后，列与两条对角线互不冲突，仍可用数组 O(1) 标记占用。 因此同样按行回溯，到达第 n 行时将计数加一即可，无需维护棋盘。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. i、n 满足什么条件才执行下面的操作？
2. 更新 ans，判断该处应增加还是减少
3. 用 i、j 推导 a 的取值
4. cols、j、dg 在什么情况下应跳过本轮？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private int n;
    private int ans;
    private boolean[] cols = new boolean[10];
    private boolean[] dg = new boolean[20];
    private boolean[] udg = new boolean[20];

    public int totalNQueens(int n) {
        this.n = n;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (/* TODO 1 · i、n 满足什么条件才执行下面的操作？ */) {
            /* TODO 2 · 更新 ans，判断该处应增加还是减少 */;
            return;
        }
        for (int j = 0; j < n; ++j) {
            int a = /* TODO 3 · 用 i、j 推导 a 的取值 */, b = i - j + n;
            if (/* TODO 4 · cols、j、dg 在什么情况下应跳过本轮？ */) {
                continue;
            }
            cols[j] = true;
            dg[a] = true;
            udg[b] = true;
            /* TODO 5 · 根据本轮选择，构造 dfs 的下一层参数 */;
            cols[j] = false;
            dg[a] = false;
            udg[b] = false;
        }
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 回溯</summary>

```java
class Solution {
    private int n;
    private int ans;
    private boolean[] cols = new boolean[10];
    private boolean[] dg = new boolean[20];
    private boolean[] udg = new boolean[20];

    public int totalNQueens(int n) {
        this.n = n;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i == n) {
            ++ans;
            return;
        }
        for (int j = 0; j < n; ++j) {
            int a = i + j, b = i - j + n;
            if (cols[j] || dg[a] || udg[b]) {
                continue;
            }
            cols[j] = true;
            dg[a] = true;
            udg[b] = true;
            dfs(i + 1);
            cols[j] = false;
            dg[a] = false;
            udg[b] = false;
        }
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0052NQueensII`，包名 `com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints`。题目入口 `totalNQueens`。各语言的实现编号见第 11 节。

`python3 run.py --id 52 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 52 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 只返回方案数，可不保存棋盘。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(n)` 改为 `range(n - 1)`，循环非空时就会少处理最后一项。本地样例 1 的参数为 `[4]`，修改后得到 `0`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 回溯 | 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 是皇后的数量。 |
| Java 2 · Python 2 · C++ 2 | 回溯 (哈希集合) | 时间: O(n!) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 回溯 (Bit Mask) | 时间: O(n!) 空间: O(n) for recursion stack. |

## 12 · 解法与取舍

先对照 **回溯** 与 **回溯 (哈希集合)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>回溯 · 补充实现</summary>

```python
class Solution:
    def totalNQueens(self, n: int) -> int:
        def dfs(i: int):
            if i == n:
                nonlocal ans
                ans += 1
                return
            for j in range(n):
                a, b = i + j, i - j + n
                if cols[j] or dg[a] or udg[b]:
                    continue
                cols[j] = dg[a] = udg[b] = True
                dfs(i + 1)
                cols[j] = dg[a] = udg[b] = False

        cols = [False] * 10
        dg = [False] * 20
        udg = [False] * 20
        ans = 0
        dfs(0)
        return ans
```

</details>

<details>
<summary>回溯 (哈希集合)</summary>

Instead of scanning the board to check for conflicts, we can track which columns and diagonals are already occupied using hash sets. Each column has a unique index. For diagonals, cells on the same positive diagonal (bottom-left to top-right) share the same value of `row + col`, while cells on the same negative diagonal (top-left to bottom-right) share the same value of `row - col`. By checking set membership, we determine in constant time whether a position is under attack.

</details>

<details>
<summary>回溯 (Bit Mask)</summary>

Bit manipulation offers the most compact representation for tracking occupied columns and diagonals. We use three integers as bitmasks: each bit in `col` represents whether that column is occupied, and similarly for the two diagonal masks. Checking if a position is attacked becomes a single bitwise AND operation. Setting and unsetting bits is done with XOR. This approach is both space-efficient and cache-friendly.

</details>

## 13 · 面试追问

**如果只要方案数，为什么不保存具体棋盘也可以？**

<details>
<summary>展开参考思路</summary>

每次选定一列就唯一确定了这一行的皇后位置。递归到第 n 行时，这条选择路径已经代表一个完整方案，计数加一即可。

</details>

## 14 · 英文回答

> I place one queen per row and track occupied columns and diagonals. I undo each placement after exploring its branch and count a solution only when all rows are filled.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [51 N 皇后](<LT_0051_回溯_N_皇后.md>) | 棋盘每行放一个皇后，用列与对角线判冲突 |
| [93 复原 IP 地址](<LT_0093_回溯_复原_IP_地址.md>) | IP 段长度和值范围限制，注意前导零 |
| [131 分割回文串](<LT_0131_回溯_分割回文串.md>) | 先判定回文，再枚举切分位置 |
| [36 有效的数独](<../../01_数组与哈希/01_查找与计数/LT_0036_数组与哈希_有效的数独.md>) | 只验证当前盘面是否合法，不需要搜索 |
| [37 解数独](<LT_0037_回溯_解数独.md>) | 数独行列宫约束，选择更少候选的位置可加速 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/n-queens-ii/) · [美国站](https://leetcode.com/problems/n-queens-ii/) · [中文官方正文](https://leetcode.cn/problems/n-queens-ii/solutions/nhuang-hou-ii-by-leetcode-solution/)

官方正文列出 方法一：基于集合的回溯、方法二：基于位运算的回溯。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0052.N-Queens%20II/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens-ii.md)

公司样本命中 Google、Amazon、Meta。F 频率 16.14，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 2.0。

</details>
