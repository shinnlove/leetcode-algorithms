# LT_0052_回溯_N_皇后_II

[Java（3 解）](<LT0052NQueensII.java>) · [Python（3 解）](<lt0052_n_queens_ii.py>) · [C++（3 解）](<LT0052NQueensII.cpp>)

全局 **#0251 / 2000** · **54.04 分** · 困难 · 10_回溯 / 02_约束搜索与剪枝

中国站 52 · 美国站 52 · N-Queens II · 回溯、X 算法

## 题意与边界

n 皇后问题 研究的是如何将 n 个皇后放置在 n × n 的棋盘上，并且使皇后彼此之间不能相互攻击。 

 给你一个整数 n ，返回 n 皇后问题 不同的解决方案的数量。

1 <= n <= 9

输入 `[4]` → `2`

输入 `[1]` → `1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 回溯 | 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 是皇后的数量。 |
| Java 2 · Python 2 · C++ 2 | 回溯 (哈希集合) | 时间: O(n!) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 回溯 (Bit Mask) | 时间: O(n!) 空间: O(n) for recursion stack. |

### 回溯

本题只要求方案数，不必输出棋盘。若先构造全部解再计数， $n ≤ 9$ 可以完成，但字符串与棋盘拷贝都是多余开销。
约束与 N 皇后相同：每行恰好一个皇后，列与两条对角线互不冲突，仍可用数组 $O(1)$ 标记占用。
因此同样按行回溯，到达第 $n$ 行时将计数加一即可，无需维护棋盘。

我们设计一个函数 $dfs(i)$，表示从第 $i$ 行开始搜索，搜索到的结果累加到答案中。

在第 $i$ 行，我们枚举第 $i$ 行的每一列，如果当前列不与前面已经放置的皇后发生冲突，那么我们就可以放置一个皇后，然后继续搜索下一行，即调用 $dfs(i + 1)$。

如果发生冲突，那么我们就跳过当前列，继续枚举下一列。

判断是否发生冲突，我们需要用三个数组分别记录每一列、每一条正对角线、每一条反对角线是否已经放置了皇后。

具体地，我们用 $cols$ 数组记录每一列是否已经放置了皇后，用 $dg$ 数组记录每一条正对角线是否已经放置了皇后，用 $udg$ 数组记录每一条反对角线是否已经放置了皇后。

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

### 回溯 (哈希集合)

Instead of scanning the board to check for conflicts, we can track which columns and diagonals are already occupied using hash sets. Each column has a unique index. For diagonals, cells on the same positive diagonal (bottom-left to top-right) share the same value of `row + col`, while cells on the same negative diagonal (top-left to bottom-right) share the same value of `row - col`. By checking set membership, we determine in constant time whether a position is under attack.

### 回溯 (Bit Mask)

Bit manipulation offers the most compact representation for tracking occupied columns and diagonals. We use three integers as bitmasks: each bit in `col` represents whether that column is occupied, and similarly for the two diagonal masks. Checking if a position is attacked becomes a single bitwise AND operation. Setting and unsetting bits is done with XOR. This approach is both space-efficient and cache-friendly.

## 手写时容易漏掉

- 只返回方案数，可不保存棋盘。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

## 三语源码与本地验证

Java 类 `LT0052NQueensII`，包名 `com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints`。题目入口 `totalNQueens`。每种语言的编号与上表一致。

`python3 run.py --id 52 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [51 N 皇后](<LT_0051_回溯_N_皇后.md>) | 棋盘每行放一个皇后，用列与对角线判冲突 |
| [93 复原 IP 地址](<LT_0093_回溯_复原_IP_地址.md>) | IP 段长度和值范围限制，注意前导零 |
| [131 分割回文串](<LT_0131_回溯_分割回文串.md>) | 先判定回文，再枚举切分位置 |
| [36 有效的数独](<../../01_数组与哈希/01_查找与计数/LT_0036_数组与哈希_有效的数独.md>) | 只验证当前盘面是否合法，不需要搜索 |
| [37 解数独](<LT_0037_回溯_解数独.md>) | 数独行列宫约束，选择更少候选的位置可加速 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/n-queens-ii/) · [美国站](https://leetcode.com/problems/n-queens-ii/) · [中文官方正文](https://leetcode.cn/problems/n-queens-ii/solutions/nhuang-hou-ii-by-leetcode-solution/)

官方正文列出 方法一：基于集合的回溯、方法二：基于位运算的回溯。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0052.N-Queens%20II/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens-ii.md)

公司样本命中 Google、Amazon、Meta。F 频率 16.14，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 2.0。
