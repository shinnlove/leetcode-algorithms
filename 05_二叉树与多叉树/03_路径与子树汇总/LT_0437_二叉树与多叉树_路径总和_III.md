# LT_0437_二叉树与多叉树_路径总和_III

[Java（3 解）](<LT0437PathSumIII.java>) · [Python（3 解）](<lt0437_path_sum_iii.py>) · [C++（3 解）](<LT0437PathSumIII.cpp>)

全局 **#0095 / 2000** · **72.84 分** · 中等 · 05_二叉树与多叉树 / 03_路径与子树汇总

中国站 437 · 美国站 437 · Path Sum III · 树、深度优先搜索、二叉树

## 题意与边界

给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。 

 路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。

二叉树的节点个数的范围是 [0,1000] 
 <meta charset="UTF-8" /> -10^(9) <= Node.val <= 10^(9) 
 -1000 <= targetSum <= 1000

输入 `[[10,5,-3,3,2,null,11,3,-2,null,1],8]` → `3`

输入 `[[5,4,8,11,null,13,4,7,2,null,null,5,1],22]` → `3`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 递归维护当前祖先路径的前缀频数 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。 |
| Java 2 · Python 2 · C++ 2 | 枚举起点，从起点向下累加 | 时间 O(nh)，偏斜树最坏 O(n²)，辅助 O(h)。 |
| Java 3 · Python 3 · C++ 3 | 显式入栈与退出事件维护前缀频数 | 期望时间 O(n)，辅助 O(h)，h 为树高。 |

### 递归维护当前祖先路径的前缀频数

路径必须向下，枚举每个祖先再向下扫描是 $O(n^2)$。路径和等于 $targetSum$ 可改写成「当前前缀和减去某个祖先前缀和」。
先序累加前缀和 $s$，用哈希表统计根到当前结点的前缀出现次数， $cnt[s-targetSum]$ 即以此为终点的合法路径数。回溯时撤销 $s$，避免把另一条分支算进来。
初始 $cnt[0]=1$，对应从根出发整段刚好等于目标。先查询再插入，路径不含「当前结点用两次」。

我们可以运用前缀和的思想，对二叉树进行递归遍历，同时用哈希表 $cnt$ 统计从根节点到当前节点的路径上各个前缀和出现的次数。

我们设计一个递归函数 $dfs(node, s)$，表示当前遍历到的节点为 $node$，从根节点到当前节点的路径上的前缀和为 $s$。函数的返回值是统计以 $node$ 节点及其子树节点作为路径终点且路径和为 $targetSum$ 的路径数目。那么答案就是 $dfs(root, 0)$。

函数 $dfs(node, s)$ 的递归过程如下：

- 如果当前节点 $node$ 为空，则返回 $0$。
- 计算从根节点到当前节点的路径上的前缀和 $s$。

```python
class Solution:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> int:
        def dfs(node, s):
            if node is None:
                return 0
            s += node.val
            ans = cnt[s - targetSum]
            cnt[s] += 1
            ans += dfs(node.left, s)
            ans += dfs(node.right, s)
            cnt[s] -= 1
            return ans

        cnt = Counter({0: 1})
        return dfs(root, 0)
```

### 枚举起点，从起点向下累加

每条路径有唯一的起始节点。外层枚举树节点，内层沿所有向下分支累加并统计。节点值可能为负，不能在当前和超过目标时提前终止。

### 显式入栈与退出事件维护前缀频数

进入节点时先查询 sum−target 的已有次数，再登记本节点。退出事件负责撤销登记，使左子树的前缀不会泄漏到右子树。Java 和 C++ 的累计前缀用 64 位。

## 手写时容易漏掉

- 路径可从任意节点开始，前缀和频次必须回溯撤销。
- 检查重连后是否遗失子链/子树，是否意外留下环；本地测试为每个解法重新构造输入。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

## 三语源码与本地验证

Java 类 `LT0437PathSumIII`，包名 `com.shinnlove.springall.algorithm.leetcode.tree_05.paths`。题目入口 `pathSum`。每种语言的编号与上表一致。

`python3 run.py --id 437 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [113 路径总和 II](<LT_0113_二叉树与多叉树_路径总和_II.md>) | 要返回所有路径，回溯时恢复路径状态 |
| [543 二叉树的直径](<LT_0543_二叉树与多叉树_二叉树的直径.md>) | 向上返回高度，答案使用左右高度之和 |
| [129 求根节点到叶节点数字之和](<LT_0129_二叉树与多叉树_求根节点到叶节点数字之和.md>) | 传递十进制路径值，叶子结算 |
| [112 路径总和](<LT_0112_二叉树与多叉树_路径总和.md>) | 只认可根到叶路径的目标和 |
| [124 二叉树中的最大路径和](<LT_0124_二叉树与多叉树_二叉树中的最大路径和.md>) | 向上只能交一条分支，答案可同时连接左右两条 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/path-sum-iii/) · [美国站](https://leetcode.com/problems/path-sum-iii/) · [中文官方正文](https://leetcode.cn/problems/path-sum-iii/solutions/lu-jing-zong-he-iii-by-leetcode-solution-z9td/)

官方正文列出 方法一：深度优先搜索、方法二: 前缀和。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0437.Path%20Sum%20III/README.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 24.39，B 覆盖 12.45，C 官方清单 17.0，T 迁移 15.0，E 学习成本 4.0。
