# LT_0337_动态规划_打家劫舍_III

[Java（2 解）](<LT0337HouseRobberIII.java>) · [Python（2 解）](<lt0337_house_robber_iii.py>) · [C++（2 解）](<LT0337HouseRobberIII.cpp>)

全局 **#0327 / 2000** · **49.45 分** · 中等 · 11_动态规划 / 07_区间与树形DP

中国站 337 · 美国站 337 · House Robber III · 树、深度优先搜索、动态规划、二叉树、树形 DP

## 题意与边界

小偷又发现了一个新的可行窃的地区。这个地区只有一个入口，我们称之为<meta charset="UTF-8" /> root 。 

 除了<meta charset="UTF-8" /> root 之外，每栋房子有且只有一个“父“房子与之相连。一番侦察之后，聪明的小偷意识到“这个地方的所有房屋的排列类似于一棵二叉树”。 如果 两个直接相连的房子在同一天晚上被打劫 ，房屋将自动报警。 

 给定二叉树的 root 。返回 在不触动警报的情况下 ，小偷能够盗取的最高金额 。

<meta charset="UTF-8" /> 

 
 树的节点数在 [1, 10^(4)] 范围内 
 0 <= Node.val <= 10^(4)

输入 `[[3,2,3,null,3,null,1]]` → `7`

输入 `[[3,4,5,1,3,null,1]]` → `9`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 树形 DP | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。 |
| Java 2 · Python 2 · C++ 2 | 递归 | 时间: O(2 ^ n) 空间: O(n) for recursion stack. |

### 树形 DP

树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。
后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。根处再取二者最大。每个结点只访问一次。

我们定义一个函数 $dfs(root)$，表示偷取以 $root$ 为根的二叉树的最大金额。该函数返回一个二元组 $(a, b)$，其中 $a$ 表示偷取 $root$ 节点时能得到的最大金额，而 $b$ 表示不偷取 $root$ 节点时能得到的最大金额。

函数 $dfs(root)$ 的计算过程如下：

如果 $root$ 为空，那么显然有 $dfs(root) = (0, 0)$。

否则，我们首先计算出左右子节点的结果，即 $dfs(root.left)$ 和 $dfs(root.right)$，这样就得到了两对值 $(l_a, l_b)$ 以及 $(r_a, r_b)$。对于 $dfs(root)$ 的结果，我们可以分为两种情况：

- 如果偷取 $root$ 节点，那么不能偷取其左右子节点，结果为 $root.val + l_b + r_b$；
- 如果不偷取 $root$ 节点，那么可以偷取其左右子节点，结果为 $max(l_a, l_b) + max(r_a, r_b)$。


```python
class Solution:
    def rob(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]) -> (int, int):
            if root is None:
                return 0, 0
            la, lb = dfs(root.left)
            ra, rb = dfs(root.right)
            return root.val + lb + rb, max(la, lb) + max(ra, rb)

        return max(dfs(root))
```

### 递归

This is a tree version of the classic house robber problem.
At each node, we have two choices: rob it or skip it.
If we rob the current node, we cannot rob its immediate children, so we must skip to the grandchildren.
If we skip the current node, we can consider robbing its children.
We take the maximum of these two options.

## 手写时容易漏掉

- 每个节点同时返回选与不选两个状态。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

## 三语源码与本地验证

Java 类 `LT0337HouseRobberIII`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.interval`。题目入口 `rob`。每种语言的编号与上表一致。

`python3 run.py --id 337 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [124 二叉树中的最大路径和](<../../05_二叉树与多叉树/03_路径与子树汇总/LT_0124_二叉树与多叉树_二叉树中的最大路径和.md>) | 向上只能交一条分支，答案可同时连接左右两条 |
| [968 监控二叉树](<../../05_二叉树与多叉树/03_路径与子树汇总/LT_0968_二叉树与多叉树_监控二叉树.md>) | 摄像头覆盖用后序状态区分未覆盖、有摄像头、已覆盖 |
| [96 不同的二叉搜索树](<LT_0096_动态规划_不同的二叉搜索树.md>) | 枚举根的左右子树规模，用卡特兰式计数 |
| [312 戳气球](<LT_0312_动态规划_戳气球.md>) | 把区间中最后戳破的气球作为分割点 |
| [543 二叉树的直径](<../../05_二叉树与多叉树/03_路径与子树汇总/LT_0543_二叉树与多叉树_二叉树的直径.md>) | 向上返回高度，答案使用左右高度之和 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/house-robber-iii/) · [美国站](https://leetcode.com/problems/house-robber-iii/) · [中文官方正文](https://leetcode.cn/problems/house-robber-iii/solutions/da-jia-jie-she-iii-by-leetcode-solution/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0337.House%20Robber%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-iii.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 21.00，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
