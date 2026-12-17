# LT_1650_二叉树与多叉树_二叉树的最近公共祖先_III

[Java（3 解）](<java/LT1650LowestCommonAncestorOfABinaryTreeIII.java>) · [Python（3 解）](<python/lt1650_lowest_common_ancestor_of_a_binary_tree_iii.py>) · [C++（3 解）](<cpp/LT1650LowestCommonAncestorOfABinaryTreeIII.cpp>)

全局 **#0333 / 2000** · **49.18 分** · 中等 · 05_二叉树与多叉树 / 02_公共祖先与树上关系

中国站 1650 · 美国站 1650 · Lowest Common Ancestor of a Binary Tree III · 树、哈希表、双指针、二叉树、最近公共祖先

[中国站](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-iii/) · [美国站](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一棵二叉树中的两个节点 p 和 q ，返回它们的最近公共祖先节点（LCA）。

每个节点都包含其父节点的引用（指针）。 Node 的定义如下：

class Node {
public int val;
public Node left;
public Node right;
public Node parent;
}

根据 维基百科中对最近公共祖先节点的定义 ：“两个节点 p 和 q 在二叉树 T 中的最近公共祖先节点是后代节点中既包括 p 又包括 q 的最深节点（我们允许 一个节点为自身的一个后代节点 ）”。一个节点 x 的后代节点是节点 x 到某一叶节点间的路径中的节点 y。

树中节点个数的范围是 [2, 10^(5)] 。
-10^(9) <= Node.val <= 10^(9)
所有的 Node.val 都是 互不相同 的。
p != q
p 和 q 存在于树中。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1` | `3` |
| 2 | `root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4` | `5` |

哈希表 $vis$ 记录 $p$ 到根的路径，随后沿 $q$ 的父链查找。

## 03 · 先想一个直接做法

结点带有父指针，不必从根向下搜索。

## 04 · 找到瓶颈

从 $p$ 走到根的链上所有点都是 $p$ 的祖先，再从 $q$ 上走，第一个落在该集合中的点即 LCA。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表</summary>

结点带有父指针，不必从根向下搜索。从 $p$ 走到根的链上所有点都是 $p$ 的祖先，再从 $q$ 上走，第一个落在该集合中的点即 LCA。
哈希表 $vis$ 记录 $p$ 到根的路径，随后沿 $q$ 的父链查找。空间与深度同阶。

我们用一个哈希表 $vis$ 记录从节点 $p$ 开始到根节点的路径上的所有节点，接下来从节点 $q$ 开始往根节点方向遍历，如果遇到一个节点存在于哈希表 $vis$ 中，那么该节点就是 $p$ 和 $q$ 的最近公共祖先节点，直接返回即可。

**对照 Java 的关键语句**

1. 结点带有父指针，不必从根向下搜索。从 p 走到根的链上所有点都是 p 的祖先，再从 q 上走，第一个落在该集合中的点即 LCA。 哈希表 vis 记录 p 到根的路径，随后沿 q 的父链查找。空间与深度同阶。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `[3,5,1,6,2,0,8,null,null,7,4], 5, 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `vis = set()` | — | `vis=set()` |
| `node = p` | `p=节点(5)` | `node=节点(5)` |
| `vis.add(node)` | `node=节点(5), vis=set()` | `vis={节点(5)}` |
| `node = node.parent` | `node.parent=节点(3), node=节点(5)` | `node=节点(3)` |
| `vis.add(node)` | `node=节点(3), vis={节点(5)}` | `vis={节点(5),节点(3)}` |
| `node = node.parent` | `node.parent=None, node=节点(3)` | `node=None` |
| `node = q` | `q=节点(1)` | `node=节点(1)` |
| `node = node.parent` | `node.parent=节点(3), node=节点(1)` | `node=节点(3)` |
| 返回 `node` | `p=节点(5), q=节点(1), node=节点(3)` | `节点(3)` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

有 parent 后转为两条祖先链求交点。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表**。

结点带有父指针，不必从根向下搜索。从 p 走到根的链上所有点都是 p 的祖先，再从 q 上走，第一个落在该集合中的点即 LCA。 哈希表 vis 记录 p 到根的路径，随后沿 q 的父链查找。空间与深度同阶。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 node 推导 node 的取值
2. 向 vis 写入本轮所需的元素，考虑 node
3. vis、node 处于什么状态时直接结束当前调用？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public Node lowestCommonAncestor(Node p, Node q) {
        Set<Node> vis = new HashSet<>();
        for (Node node = p; node != null; node = /* TODO 1 · 用 node 推导 node 的取值 */) {
            /* TODO 2 · 向 vis 写入本轮所需的元素，考虑 node */;
        }
        for (Node node = q;; node = node.parent) {
            if (/* TODO 3 · vis、node 处于什么状态时直接结束当前调用？ */) {
                return node;
            }
        }
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表</summary>

```java
class Solution {
    public Node lowestCommonAncestor(Node p, Node q) {
        Set<Node> vis = new HashSet<>();
        for (Node node = p; node != null; node = node.parent) {
            vis.add(node);
        }
        for (Node node = q;; node = node.parent) {
            if (!vis.add(node)) {
                return node;
            }
        }
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1650LowestCommonAncestorOfABinaryTreeIII`，包名 `com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor`。题目入口 `lowestCommonAncestor`。各语言的实现编号见第 11 节。

`python3 run.py --id 1650 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 1650 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 有 parent 后转为两条祖先链求交点。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。 |
| Java 2 · Python 2 · C++ 2 | 双指针 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉树的节点数。 |
| Java 3 · Python 3 · C++ 3 | 迭代推进 - I | 时间: O(n) 空间: O(1) |

## 12 · 解法与取舍

先对照 **哈希表** 与 **双指针**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 · 补充实现</summary>

```python
"""
# Definition for a Node.
class Node:
    def __init__(self, val):
        self.val = val
        self.left = None
        self.right = None
        self.parent = None
"""

class Solution:
    def lowestCommonAncestor(self, p: "Node", q: "Node") -> "Node":
        vis = set()
        node = p
        while node:
            vis.add(node)
            node = node.parent
        node = q
        while node not in vis:
            node = node.parent
        return node
```

</details>

<details>
<summary>双指针</summary>

方法一额外存整条链。两指针分别从 $p,q$ 向上，走尽则跳到对方起点，相遇点就是 LCA，与链表相交同一思路，空间 $O(1)$。

我们可以用两个指针 $a$ 和 $b$ 分别指向节点 $p$ 和 $q$，然后分别往根节点方向遍历，当 $a$ 和 $b$ 相遇时，就是 $p$ 和 $q$ 的最近公共祖先节点。否则，如果指针 $a$ 遍历到了根节点，那么我们就让它指向节点 $q$，指针 $b$ 同理。这样，当两个指针相遇时，就是 $p$ 和 $q$ 的最近公共祖先节点。

</details>

<details>
<summary>迭代推进 - I</summary>

If we know the depth of both nodes, we can align them first. We move the deeper node upward until both nodes are at the same depth. Then we move both nodes upward in lockstep until they meet. The meeting point is the LCA. This avoids using extra space for a hash set.

</details>

## 13 · 面试追问

**把条件换成「235 二叉搜索树的最近公共祖先」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

BST 可借助值域判断分叉点

</details>

## 14 · 英文回答

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

> Let me test `lowestCommonAncestor` with `root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1`. The sample gives `3`. I would trace the step that produces this result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [235 二叉搜索树的最近公共祖先](<LT_0235_二叉树与多叉树_二叉搜索树的最近公共祖先.md>) | BST 可借助值域判断分叉点 |
| [863 二叉树中所有距离为 K 的结点](<LT_0863_二叉树与多叉树_二叉树中所有距离为_K_的结点.md>) | 加父边后做距离 K 的图遍历 |
| [236 二叉树的最近公共祖先](<LT_0236_二叉树与多叉树_二叉树的最近公共祖先.md>) | 普通二叉树从左右子树汇总目标出现位置 |
| [1676 二叉树的最近公共祖先 IV](<LT_1676_二叉树与多叉树_二叉树的最近公共祖先_IV.md>) | 哈希表 + DFS：求一组结点的 LCA，结点保证都在树中。把目标放进集合后，标准树 LCA 递归仍然成立：子树返回命中的目标或已算出的祖先。   当前结点本身是目标则直接返回；左右都非空则当前为祖先，否则传递非空一侧 |
| [314 二叉树的垂直遍历](<../01_遍历与结构/LT_0314_二叉树与多叉树_二叉树的垂直遍历.md>) | 同列按层序访问顺序输出 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-iii/) · [美国站](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree-iii/) · [官方正文未核实](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree-iii/editorial/)

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1650.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20III/README.md) · [C++3 / Java3 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree-iii.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 20.73，B 覆盖 12.45，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
