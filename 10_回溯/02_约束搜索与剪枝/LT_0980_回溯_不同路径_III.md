# LT_0980_回溯_不同路径_III

[Java（2 解）](<LT0980UniquePathsIII.java>) · [Python（2 解）](<lt0980_unique_paths_iii.py>) · [C++（3 解）](<LT0980UniquePathsIII.cpp>)

全局 **#0671 / 2000** · **36.13 分** · 困难 · 10_回溯 / 02_约束搜索与剪枝

中国站 980 · 美国站 980 · Unique Paths III · 位运算、数组、回溯、哈密顿通路、矩阵

## 题意与边界

在二维网格 grid 上，有 4 种类型的方格： 

 
 1 表示起始方格。且只有一个起始方格。 
 2 表示结束方格，且只有一个结束方格。 
 0 表示我们可以走过的空方格。 
 -1 表示我们无法跨越的障碍。 
 

 返回在四个方向（上、下、左、右）上行走时，从起始方格到结束方格的不同路径的数目 。 

 每一个无障碍方格都要通过一次，但是一条路径中不能重复通过同一个方格 。

1 <= grid.length * grid[0].length <= 20

输入 `[[[1,0,0,0],[0,0,0,0],[0,0,2,-1]]]` → `2`

输入 `[[[1,0,0,0],[0,0,0,0],[0,0,0,2]]]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 回溯 | 时间复杂度 O(3^{mn})，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。 |
| Java 2 | 回溯 | N 个可用格。无缓存回溯可用 O(4^N) 时间、O(N) 路径空间作上界；缓存已访问掩码最多 O(N·2^N) 状态。 |
| Python 2 · C++ 2 | 动态规划、位运算 | 时间 O(m * n * 2^(m * n))，空间 O(m * n * 2^(m * n)) |
| C++ 3 | 回溯法 | N 个可用格。无缓存回溯可用 O(4^N) 时间、O(N) 路径空间作上界；缓存已访问掩码最多 O(N·2^N) 状态。 |

### 回溯

从起点走到终点且途经每一个无障碍格恰好一次。格子至多 $20$，可回溯。先统计空格并定位起点，DFS 四向扩展，用访问集合避免重复；落到终点时仅当步数等于空格数加一才计一条路径。

我们可以先遍历整个网格，找出起点 $(x, y)$，并且统计空白格的数量 $cnt$。

接下来，我们可以从起点开始搜索，得到所有的路径数。我们设计一个函数 $dfs(i, j, k)$ 表示从 $(i, j)$ 出发，且当前已经走过的单元格数量为 $k$ 的路径数。

在函数中，我们首先判断当前单元格是否为终点，如果是，则判断 $k$ 是否等于 $cnt + 1$，如果是，则说明当前路径是一条有效路径，返回 $1$，否则返回 $0$。

如果当前单元格不是终点，则我们枚举当前单元格的上下左右四个邻接单元格，如果邻接单元格未被访问过，则我们将该邻接单元格标记为已访问，然后继续搜索从该邻接单元格出发的路径数，搜索完成后，我们再将该邻接单元格标记为未访问。在搜索完成后，我们返回所有邻接单元格的路径数之和。

最后，我们返回从起点出发的路径数即可，即 $dfs(x, y, 1)$。

```python
class Solution:
    def uniquePathsIII(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int, k: int) -> int:
            if grid[i][j] == 2:
                return int(k == cnt + 1)
            ans = 0
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and (x, y) not in vis and grid[x][y] != -1:
                    vis.add((x, y))
                    ans += dfs(x, y, k + 1)
                    vis.remove((x, y))
            return ans

        m, n = len(grid), len(grid[0])
        start = next((i, j) for i in range(m) for j in range(n) if grid[i][j] == 1)
        dirs = (-1, 0, 1, 0, -1)
        cnt = sum(row.count(0) for row in grid)
        vis = {start}
        return dfs(*start, 0)
```

### 回溯

完整实现位于本题的 Java 文件。返回处 `return result` 给出了这一版最终取值的位置。

### 动态规划、位运算

完整实现位于本题的 Python 文件。返回处 `return dp(grid, src, dst, todo, {})` 给出了这一版最终取值的位置。

### 回溯法

周赛最后一题却是一个很简单的题目，因为题目给定了格子的大小总共才20个！也就是说可以使用O(2^N)的解法来做，即可以使用回溯法暴力求解所有可能路径，然后判断每个路径是否符合要求。（注：2的20次方 = 1048576.）

本身很简单哈，题目其实只有两个限制：第一，所有空白格子必须走一遍；第二，不能走障碍物上。

因此，我先统计了一下总的有多少个空白格子，然后每次经过一个空白格子都累加一下，如果遍历到终点并且走过的空白格子数等于grid中初始的zerocount，那么说明走过了所有空白格子，符合要求。

至于不能走障碍物，直接判断一下就好了，这个没啥说的。总之题目很简单，暴力求解不用怕。

下面做一下回溯法的思考：

第一，我在第一遍的时候保存了经历的路径，然后使用set去重，我以为只有这样才能保证结果里面不会出现重复的路径，但事实上是不需要的。回溯法不出现重复的路径，因为我们向后退了一步之后，下一轮的时候不会再沿着刚才已经尝试过的方向走了，这也就是对方向进行遍历的意义所在。只要回到上一步的位置，然后沿着另外一个方向继续寻找，那么找到的新的路径一定是不一样的。这也是回溯法的时间复杂度是O(2^N)的原因：找到了所有可能的路径，而这些路径是不会重复的。


## 手写时容易漏掉

- 回溯：从起点走到终点且途经每一个无障碍格恰好一次。格子至多 20，可回溯。先统计空格并定位起点，DFS 四向扩展，用访问集合避免重复；落到终点时仅当步数等于空格数加一才计一条路径。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

## 三语源码与本地验证

Java 类 `LT0980UniquePathsIII`，包名 `com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints`。题目入口 `uniquePathsIII`。每种语言的编号与上表一致。

`python3 run.py --id 980 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [37 解数独](<LT_0037_回溯_解数独.md>) | 数独行列宫约束，选择更少候选的位置可加速 |
| [212 单词搜索 II](<../../18_Trie与字典检索/01_前缀与字典检索/LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [63 不同路径 II](<../../11_动态规划/05_网格与路径/LT_0063_动态规划_不同路径_II.md>) | 障碍把当前状态清零 |
| [79 单词搜索](<LT_0079_回溯_单词搜索.md>) | 同属「回溯_约束搜索与剪枝比较」，对照题的主解为原地标记与回溯。 |
| [51 N 皇后](<LT_0051_回溯_N_皇后.md>) | 同属「回溯_约束搜索与剪枝比较」，对照题的主解为DFS(回溯)。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/unique-paths-iii/) · [美国站](https://leetcode.com/problems/unique-paths-iii/) · [中文官方正文](https://leetcode.cn/problems/unique-paths-iii/solutions/bu-tong-lu-jing-iii-by-leetcode-solution-cndw/)

官方正文列出 方法一：回溯、方法二：记忆化搜索 + 状态压缩。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0980.Unique%20Paths%20III/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0980_unique_paths_iii/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/unique-paths-iii.cpp) · [C++3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/980.%20Unique%20Paths%20III%20%E4%B8%8D%E5%90%8C%E8%B7%AF%E5%BE%84%20III.md)

公司样本命中 Google、Amazon、Meta。F 频率 15.23，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。
