# LT_0337_动态规划_打家劫舍_III

[Java（2 解）](<java/LT0337HouseRobberIII.java>) · [Python（2 解）](<python/lt0337_house_robber_iii.py>) · [C++（2 解）](<cpp/LT0337HouseRobberIII.cpp>)

全局 **#0327 / 2000** · **49.45 分** · 中等 · 11_动态规划 / 07_区间与树形DP

中国站 337 · 美国站 337 · House Robber III · 树、深度优先搜索、动态规划、二叉树、树形 DP

[中国站](https://leetcode.cn/problems/house-robber-iii/) · [美国站](https://leetcode.com/problems/house-robber-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

小偷又发现了一个新的可行窃的地区。这个地区只有一个入口，我们称之为 root 。

除了 root 之外，每栋房子有且只有一个“父“房子与之相连。一番侦察之后，聪明的小偷意识到“这个地方的所有房屋的排列类似于一棵二叉树”。 如果 两个直接相连的房子在同一天晚上被打劫 ，房屋将自动报警。

给定二叉树的 root 。返回 在不触动警报的情况下 ，小偷能够盗取的最高金额 。

树的节点数在 [1, 10^(4)] 范围内
0 <= Node.val <= 10^(4)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `root = [3,2,3,null,3,null,1]` | `7` |
| 2 | `root = [3,4,5,1,3,null,1]` | `9` |

样例 1 的层序数组对应下图。空位置没有子节点。

```mermaid
flowchart TD
    n0["3"] -->|左| n1["2"]
    n0["3"] -->|右| n2["3"]
    n1["2"] -->|右| n4["3"]
    n2["3"] -->|右| n6["1"]
```

后序返回二元组：偷根、不偷根。

## 03 · 先想一个直接做法

树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。

## 04 · 找到瓶颈

后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。

## 05 · 推导算法

<details>
<summary>查看推导 · 树形 DP</summary>

树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。
后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。根处再取二者最大。每个结点只访问一次。

我们定义一个函数 $dfs(root)$，表示偷取以 $root$ 为根的二叉树的最大金额。该函数返回一个二元组 $(a, b)$，其中 $a$ 表示偷取 $root$ 节点时能得到的最大金额，而 $b$ 表示不偷取 $root$ 节点时能得到的最大金额。

函数 $dfs(root)$ 的计算过程如下：

如果 $root$ 为空，那么显然有 $dfs(root) = (0, 0)$。

否则，我们首先计算出左右子节点的结果，即 $dfs(root.left)$ 和 $dfs(root.right)$，这样就得到了两对值 $(l_a, l_b)$ 以及 $(r_a, r_b)$。对于 $dfs(root)$ 的结果，我们可以分为两种情况：

- 如果偷取 $root$ 节点，那么不能偷取其左右子节点，结果为 $root.val + l_b + r_b$；
- 如果不偷取 $root$ 节点，那么可以偷取其左右子节点，结果为 $max(l_a, l_b) + max(r_a, r_b)$。

**对照 Java 的关键语句**

1. 树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。 后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。根处再取二者最大。每个结点只访问一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `root = [3,2,3,null,3,null,1]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `root is None` | `root=节点(3)` | `False` |
| 判断 `root is None` | `root=节点(3)` | `False` |
| `dfs` 返回 | `root=节点(3), root.val=3, lb=0` | `(3,0)` |
| `dfs` 返回 | `root=节点(2), root.val=2, lb=0` | `(2,3)` |
| `la, lb = dfs(root.left)` | `root.left=None, root=节点(3)` | `la=0, lb=0` |
| `ra, rb = dfs(root.right)` | `root.right=None, root=节点(1)` | `ra=0, rb=0` |
| `dfs` 返回 | `root=节点(3), root.val=3, lb=0` | `(3,1)` |
| 返回 `max(dfs(root))` | `root=节点(3)` | `7` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每个节点同时返回选与不选两个状态。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **树形 DP**。

树上相邻结点不能同时偷。若对每个结点分别计算「偷/不偷」再重复遍历子树，同一子树会被多次展开。 后序返回二元组：偷根、不偷根。偷根则左右只能取不偷；不偷根则左右各自取较大者。根处再取二者最大。每个结点只访问一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 比较可行的状态转移，确定最优值，留意 ans
2. 分配数组空间，检查各维大小和边界下标

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int rob(TreeNode root) {
        int[] ans = dfs(root);
        return /* TODO 1 · 比较可行的状态转移，确定最优值，留意 ans */;
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return /* TODO 2 · 分配数组空间，检查各维大小和边界下标 */;
        }
        int[] l = dfs(root.left);
        int[] r = dfs(root.right);
        return new int[] {root.val + l[1] + r[1], Math.max(l[0], l[1]) + Math.max(r[0], r[1])};
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 树形 DP</summary>

```java
class Solution {
    public int rob(TreeNode root) {
        int[] ans = dfs(root);
        return Math.max(ans[0], ans[1]);
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[2];
        }
        int[] l = dfs(root.left);
        int[] r = dfs(root.right);
        return new int[] {root.val + l[1] + r[1], Math.max(l[0], l[1]) + Math.max(r[0], r[1])};
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0337HouseRobberIII`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.interval`。题目入口 `rob`。各语言的实现编号见第 11 节。

`python3 run.py --id 337 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 337 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 每个节点同时返回选与不选两个状态。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

**改错一处会怎样？** 在 Python 解法 1 中，把 `max(la, lb)` 改为 `min(la, lb)`，这里需要保留较大的候选值。本地样例 2 的参数为 `[[3,4,5,1,3,null,1]]`，修改后得到 `8`，参考结果为 `9`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 树形 DP | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。 |
| Java 2 · Python 2 · C++ 2 | 递归 | 时间: O(2 ^ n) 空间: O(n) for recursion stack. |

## 12 · 解法与取舍

先对照 **树形 DP** 与 **递归**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>树形 DP · 补充实现</summary>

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

</details>

<details>
<summary>递归</summary>

This is a tree version of the classic house robber problem.
At each node, we have two choices: rob it or skip it.
If we rob the current node, we cannot rob its immediate children, so we must skip to the grandchildren.
If we skip the current node, we can consider robbing its children.
We take the maximum of these two options.

</details>

## 13 · 面试追问

**把条件换成「124 二叉树中的最大路径和」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

向上只能交一条分支，答案可同时连接左右两条

</details>

## 14 · 英文回答

> I state what one recursive call must accomplish and test the base case first. I also account for the maximum depth of the call stack.

> Let me test `rob` with `root = [3,2,3,null,3,null,1]`. The sample gives `7`. I would trace the step that produces this result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [124 二叉树中的最大路径和](<../../05_二叉树与多叉树/03_路径与子树汇总/LT_0124_二叉树与多叉树_二叉树中的最大路径和.md>) | 向上只能交一条分支，答案可同时连接左右两条 |
| [968 监控二叉树](<../../05_二叉树与多叉树/03_路径与子树汇总/LT_0968_二叉树与多叉树_监控二叉树.md>) | 摄像头覆盖用后序状态区分未覆盖、有摄像头、已覆盖 |
| [96 不同的二叉搜索树](<LT_0096_动态规划_不同的二叉搜索树.md>) | 枚举根的左右子树规模，用卡特兰式计数 |
| [312 戳气球](<LT_0312_动态规划_戳气球.md>) | 把区间中最后戳破的气球作为分割点 |
| [543 二叉树的直径](<../../05_二叉树与多叉树/03_路径与子树汇总/LT_0543_二叉树与多叉树_二叉树的直径.md>) | 向上返回高度，答案使用左右高度之和 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/house-robber-iii/) · [美国站](https://leetcode.com/problems/house-robber-iii/) · [中文官方正文](https://leetcode.cn/problems/house-robber-iii/solutions/da-jia-jie-she-iii-by-leetcode-solution/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0337.House%20Robber%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-iii.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 21.00，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
