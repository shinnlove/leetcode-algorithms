# LT_2689_二叉树与多叉树_从_Rope_树中提取第_K_个字符

[Java（2 解）](<LT2689ExtractKthCharacterFromTheRopeTree.java>) · [Python（2 解）](<lt2689_extract_kth_character_from_the_rope_tree.py>) · [C++（2 解）](<LT2689ExtractKthCharacterFromTheRopeTree.cpp>)

全局 **#1660 / 2000** · **21.14 分** · 简单 · 05_二叉树与多叉树 / 01_遍历与结构

中国站 2689 · 美国站 2689 · Extract Kth Character From The Rope Tree · 树、深度优先搜索、二叉树

## 题意与边界

给定一个二叉树的根节点 root 和整数 k 。除了左右孩子之外，该树的每个节点还有另外两个属性：一个仅包含小写英文字母（可能为空）的 字符串 node.val 和一个非负整数 node.len 。这棵树中有两种类型的节点： 

 
 叶子节点 ：这些节点没有子节点， node.len = 0 ， node.val 是一个 非空 字符串。 
 内部节点 ：这些节点至少有一个子节点（最多两个子节点）， node.len > 0 ， node.val 是一个 空 字符串。 
 

 上述描述的树被称为 Rope 二叉树。现在我们用以下递归方式定义 S[node] ： 

 
 如果 node 是一个叶子节点，则 S[node] = node.val ， 
 否则，如果 node 是一个内部节点，则 S[node] = concat(S[node.left], S[node.right]) ，且 S[node].length = node.len 。 
 

 返回字符串 S[root] 的第 k 个字符。 

 注意 ：如果 s 和 p 是两个字符串，则 concat(s, p) 是将字符串 p 连接到 s 后面的字符串。例如， concat("ab", "zz") = "abzz" 。

这棵树的节点数量在区间 [1, 10^(3)] 
 node.val 仅包含小写英文字母 
 0 <= node.val.length <= 50 
 0 <= node.len <= 10^(4) 
 对于叶子节点， node.len = 0 且 node.val 是非空的 
 对于内部节点， node.len > 0 且 node.val 为空 
 1 <= k <= S[root].length

输入 `[[10,4,"abcpoe","g","rta"],6]` → `"b"`

输入 `[[12,6,6,"abc","efg","hij","klm"],3]` → `"c"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | DFS | 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树中节点的个数。 |
| Java 2 · Python 2 · C++ 2 | 迭代 | 时间 O(n)，空间 O(log n) |

### DFS

绳子树把字符串存在叶上，内部节点用长度描述拼接。要第 $k$ 个字符。树规模允许先还原整串再下标访问，尽管理论上可按长度走单条路径。 DFS：叶返回 $val$，内部返回左右串拼接，最后取 $[k-1]$。

```python
class Solution:
    def getKthCharacter(self, root: Optional[object], k: int) -> str:
        def dfs(root):
            if root is None:
                return ""
            if root.len == 0:
                return root.val
            return dfs(root.left) + dfs(root.right)

        return dfs(root)[k - 1]
```

### 迭代

完整实现位于本题的 Python 文件。返回处 `return self.getKthCharacter(root.right, k - leftLen)` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT2689ExtractKthCharacterFromTheRopeTree`，包名 `com.shinnlove.springall.algorithm.leetcode.tree_05.traversal`。题目入口 `getKthCharacter`。每种语言的编号与上表一致。

`python3 run.py --id 2689 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [199 二叉树的右视图](<LT_0199_二叉树与多叉树_二叉树的右视图.md>) | 同一专题。比较「二叉树的右视图」的BFS与本题的DFS各自维护什么状态。 |
| [101 对称二叉树](<LT_0101_二叉树与多叉树_对称二叉树.md>) | 同一专题。比较「对称二叉树」的递归与本题的DFS各自维护什么状态。 |
| [226 翻转二叉树](<LT_0226_二叉树与多叉树_翻转二叉树.md>) | 同一专题。比较「翻转二叉树」的递归与本题的DFS各自维护什么状态。 |
| [94 二叉树的中序遍历](<LT_0094_二叉树与多叉树_二叉树的中序遍历.md>) | 同一专题。比较「二叉树的中序遍历」的递归遍历与本题的DFS各自维护什么状态。 |
| [100 相同的树](<LT_0100_二叉树与多叉树_相同的树.md>) | 同一专题。比较「相同的树」的DFS与本题的DFS各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/extract-kth-character-from-the-rope-tree/) · [美国站](https://leetcode.com/problems/extract-kth-character-from-the-rope-tree/) · [官方正文未核实](https://leetcode.com/problems/extract-kth-character-from-the-rope-tree/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2689.Extract%20Kth%20Character%20From%20The%20Rope%20Tree/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2689.%20Extract%20Kth%20Character%20From%20The%20Rope%20Tree)

公司样本命中 Google。F 频率 3.84，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 5。
