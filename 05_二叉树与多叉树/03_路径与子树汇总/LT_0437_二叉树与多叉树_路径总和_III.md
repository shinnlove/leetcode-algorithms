# LT_0437_二叉树与多叉树_路径总和_III

[Java（3 解）](<java/LT0437PathSumIII.java>) · [Python（3 解）](<python/lt0437_path_sum_iii.py>) · [C++（3 解）](<cpp/LT0437PathSumIII.cpp>)

全局 **#0095 / 2000** · **72.84 分** · 中等 · 05_二叉树与多叉树 / 03_路径与子树汇总

中国站 437 · 美国站 437 · Path Sum III · 树、深度优先搜索、二叉树

[中国站](https://leetcode.cn/problems/path-sum-iii/) · [美国站](https://leetcode.com/problems/path-sum-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。

路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。

二叉树的节点个数的范围是 [0,1000]
-10^(9) <= Node.val <= 10^(9)
-1000 <= targetSum <= 1000

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8` | `3` |
| 2 | `root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22` | `3` |

样例 1 的层序数组对应下图。空位置没有子节点。

```mermaid
flowchart TD
    n0["10"] -->|左| n1["5"]
    n0["10"] -->|右| n2["-3"]
    n1["5"] -->|左| n3["3"]
    n1["5"] -->|右| n4["2"]
    n2["-3"] -->|右| n6["11"]
    n3["3"] -->|左| n7["3"]
    n3["3"] -->|右| n8["-2"]
    n4["2"] -->|右| n10["1"]
```

目标为 8 时有三条向下路径。它们分别是 5→3、5→2→1 和 −3→11。起点不必是根，终点也不必是叶子。

## 03 · 先想一个直接做法

把每个节点各当一次起点，向下枚举所有后代，检查路径和是否为 8。

## 04 · 找到瓶颈

在一条长链上，后面的节点会被前面每个起点再次访问。

## 05 · 推导算法

<details>
<summary>查看推导 · 递归维护当前祖先路径的前缀频数</summary>

路径必须向下，枚举每个祖先再向下扫描是 $O(n^2)$。路径和等于 $targetSum$ 可改写成「当前前缀和减去某个祖先前缀和」。
先序累加前缀和 $s$，用哈希表统计根到当前结点的前缀出现次数， $cnt[s-targetSum]$ 即以此为终点的合法路径数。回溯时撤销 $s$，避免把另一条分支算进来。
初始 $cnt[0]=1$，对应从根出发整段刚好等于目标。先查询再插入，路径不含「当前结点用两次」。

我们可以运用前缀和的思想，对二叉树进行递归遍历，同时用哈希表 $cnt$ 统计从根节点到当前节点的路径上各个前缀和出现的次数。

我们设计一个递归函数 $dfs(node, s)$，表示当前遍历到的节点为 $node$，从根节点到当前节点的路径上的前缀和为 $s$。函数的返回值是统计以 $node$ 节点及其子树节点作为路径终点且路径和为 $targetSum$ 的路径数目。那么答案就是 $dfs(root, 0)$。

函数 $dfs(node, s)$ 的递归过程如下：

- 如果当前节点 $node$ 为空，则返回 $0$。
- 计算从根节点到当前节点的路径上的前缀和 $s$。

**对照 Java 的关键语句**

1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
2. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
3. cnt 用 s 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
4. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 1 → 1。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `s += node.val` | `s=0, node.val=10, node=节点(10)` | `s=10` |
| `cnt[s] += 1` | `s=10` | `cnt[10]=1` |
| `ans += dfs(node.left, s)` | `ans=1, node.left=节点(3), node=节点(3)` | `ans=1` |
| `ans += dfs(node.right, s)` | `ans=1, node.right=节点(-2), node=节点(3)` | `ans=1` |
| `ans = cnt[s - targetSum]` | `cnt[10]=1, s=18, targetSum=8` | `ans=1` |
| `ans += dfs(node.left, s)` | `ans=0, node.left=节点(5), node=节点(10)` | `ans=2` |
| `dfs` 返回 | `node=节点(-3), s=7, ans=1` | `1` |
| 返回 `dfs(root, 0)` | `root=节点(10), targetSum=8` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

走到当前节点时，根至此处的和为 s。若某段路径的和要等于 8，应该在当前祖先链里找多少个前缀和为 s−8 的位置？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **递归维护当前祖先路径的前缀频数**。

处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新 cnt 的键值映射，明确初始值
2. 调用 dfs，如何确定首个子问题的参数？
3. 选取要递归访问的子树并传入所需参数
4. 更新 cnt 的键值映射，考虑 s

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private Map<Long, Integer> cnt = new HashMap<>();
    private int targetSum;

    public int pathSum(TreeNode root, int targetSum) {
        /* TODO 1 · 更新 cnt 的键值映射，明确初始值 */;
        this.targetSum = targetSum;
        return /* TODO 2 · 调用 dfs，如何确定首个子问题的参数？ */;
    }

    private int dfs(TreeNode node, long s) {
        if (node == null) {
            return 0;
        }
        s += node.val;
        int ans = cnt.getOrDefault(s - targetSum, 0);
        cnt.merge(s, 1, Integer::sum);
        ans += /* TODO 3 · 选取要递归访问的子树并传入所需参数 */;
        ans += dfs(node.right, s);
        /* TODO 4 · 更新 cnt 的键值映射，考虑 s */;
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 递归维护当前祖先路径的前缀频数</summary>

```java
class Solution {
    private Map<Long, Integer> cnt = new HashMap<>();
    private int targetSum;

    public int pathSum(TreeNode root, int targetSum) {
        cnt.put(0L, 1);
        this.targetSum = targetSum;
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, long s) {
        if (node == null) {
            return 0;
        }
        s += node.val;
        int ans = cnt.getOrDefault(s - targetSum, 0);
        cnt.merge(s, 1, Integer::sum);
        ans += dfs(node.left, s);
        ans += dfs(node.right, s);
        cnt.merge(s, -1, Integer::sum);
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0437PathSumIII`，包名 `com.shinnlove.springall.algorithm.leetcode.tree_05.paths`。题目入口 `pathSum`。各语言的实现编号见第 11 节。

`python3 run.py --id 437 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 437 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 路径可从任意节点开始，前缀和频次必须回溯撤销。
- 检查重连后是否遗失子链/子树，是否意外留下环；本地测试为每个解法重新构造输入。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

**改错一处会怎样？** 在 Python 解法 1 中，把 `cnt[s] += 1` 改为 `cnt[s] -= 1`，该位置的更新方向反了。本地样例 1 的参数为 `[[10,5,-3,3,2,null,11,3,-2,null,1],8]`，修改后得到 `-3`，参考结果为 `3`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 递归维护当前祖先路径的前缀频数 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。 |
| Java 2 · Python 2 · C++ 2 | 枚举起点，从起点向下累加 | 时间 O(nh)，偏斜树最坏 O(n²)，辅助 O(h)。 |
| Java 3 · Python 3 · C++ 3 | 显式入栈与退出事件维护前缀频数 | 期望时间 O(n)，辅助 O(h)，h 为树高。 |

## 12 · 解法与取舍

先对照 **递归维护当前祖先路径的前缀频数** 与 **枚举起点，从起点向下累加**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>递归维护当前祖先路径的前缀频数 · 补充实现</summary>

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

</details>

<details>
<summary>枚举起点，从起点向下累加</summary>

每条路径有唯一的起始节点。外层枚举树节点，内层沿所有向下分支累加并统计。节点值可能为负，不能在当前和超过目标时提前终止。

</details>

<details>
<summary>显式入栈与退出事件维护前缀频数</summary>

进入节点时先查询 sum−target 的已有次数，再登记本节点。退出事件负责撤销登记，使左子树的前缀不会泄漏到右子树。Java 和 C++ 的累计前缀用 64 位。

</details>

## 13 · 面试追问

**为什么一开始就要给前缀和 0 记一次？**

<details>
<summary>展开参考思路</summary>

它代表根节点之前的空路径。当根到当前节点的总和恰好等于目标时，减去这个空前缀就形成一条合法路径。

</details>

## 14 · 英文回答

> I count matching prefix sums along the current root-to-node path. I remove each contribution on the way back so that sibling branches stay independent.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [113 路径总和 II](<LT_0113_二叉树与多叉树_路径总和_II.md>) | 要返回所有路径，回溯时恢复路径状态 |
| [543 二叉树的直径](<LT_0543_二叉树与多叉树_二叉树的直径.md>) | 向上返回高度，答案使用左右高度之和 |
| [129 求根节点到叶节点数字之和](<LT_0129_二叉树与多叉树_求根节点到叶节点数字之和.md>) | 传递十进制路径值，叶子结算 |
| [112 路径总和](<LT_0112_二叉树与多叉树_路径总和.md>) | 只认可根到叶路径的目标和 |
| [124 二叉树中的最大路径和](<LT_0124_二叉树与多叉树_二叉树中的最大路径和.md>) | 向上只能交一条分支，答案可同时连接左右两条 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/path-sum-iii/) · [美国站](https://leetcode.com/problems/path-sum-iii/) · [中文官方正文](https://leetcode.cn/problems/path-sum-iii/solutions/lu-jing-zong-he-iii-by-leetcode-solution-z9td/)

官方正文列出 方法一：深度优先搜索、方法二: 前缀和。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0437.Path%20Sum%20III/README.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 24.39，B 覆盖 12.45，C 官方清单 17.0，T 迁移 15.0，E 学习成本 4.0。

</details>
