# LeetCode 102 · 二叉树的层序遍历 / Binary Tree Level Order Traversal · Medium
# 配套笔记  ../LT_0102_二叉树与多叉树_二叉树的层序遍历.md
# 按当前队列大小分层。
# 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[3],[9,20],[15,7]]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #66
# https://leetcode.cn/problems/binary-tree-level-order-traversal/
# BFS、深度优先搜索、按目标深度分别做限深 DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0102.Binary%20Tree%20Level%20Order%20Traversal/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/level-order-traversal-of-binary-tree.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · BFS
# 题目要按层输出节点值。深度优先也能按深度分组，先访问左子树即可保留各层从左到右的顺序。 $n ≤ 2000$，一层最多 $O(n)$ 个节点。 广度优先天然按层扩张：队列中当前一批节点恰为一层，出队时收集取值并压入孩子，即可得到从左到右的一层结果。 我们可以使用 BFS 的方法来解决这道题。首先将根节点入队，然后不断地进行以下操作，直到队列为空： - 遍历当前队列中的所有节点，将它们的值存储到一个临时数组 $t$ 中，然后将它们的孩子节点入队。 - 将临时数组 $t$ 存储到答案数组中。 最后返回答案数组即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0102.Binary%20Tree%20Level%20Order%20Traversal/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def levelOrder(self, root: Optional[TreeNode]) -> list[list[int]]:
        ans = []
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return ans
        # 2. 样例 1 中的一步  root=节点(3) → q=[节点(3)]。
        q = deque([root])
        while q:
            t = []
            # 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                t.append(node.val)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            ans.append(t)
        return ans

# 解法 2 · 深度优先搜索
# 以 dfs(node, depth) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Level order traversal means visiting the tree level by level, from top to bottom. With DFS, instead of using a queue, we use recursion and pass the current depth. Each time we reach a node: - If this is the first time visiting this depth, create a new list for that level. - Add the node's value to the list for that depth. - Recursively explore left and right children with `depth + 1`.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/level-order-traversal-of-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV2:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        res = []

        def dfs(node, depth):
            if not node:
                return None
            if len(res) == depth:
                res.append([])

            res[depth].append(node.val)
            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left, depth + 1)
            dfs(node.right, depth + 1)

        dfs(root, 0)
        return res

# 解法 3 · 按目标深度分别做限深 DFS
# 逐次枚举要收集的深度。搜索到目标深度就输出并返回，天然维持同层从左到右的顺序。它用重复扫描换掉了宽度可能很大的 BFS 队列。
# 树高 h，最坏 O(nh) 时间，辅助 O(h)，另计返回列表。
# 本版依据题面独立实现
class SolutionV3:
    def levelOrder(self,root):
        def collect(u,depth,layer):
            if not u: return
            if depth==0: layer.append(u.val);return
            collect(u.left,depth-1,layer);collect(u.right,depth-1,layer)
        result=[]; depth=0
        while True:
            layer=[];collect(root,depth,layer)
            if not layer: return result
            result.append(layer);depth+=1

Solution = SolutionV1
