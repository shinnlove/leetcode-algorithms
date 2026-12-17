# LeetCode 1676 · 二叉树的最近公共祖先 IV / Lowest Common Ancestor of a Binary Tree IV · Medium
# 配套笔记  ../LT_1676_二叉树与多叉树_二叉树的最近公共祖先_IV.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],[4,7]] → 2
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #885
# https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-iv/
# 哈希表 + DFS、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1676.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1676.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 哈希表 + DFS
# 求一组结点的 LCA，结点保证都在树中。把目标放进集合后，标准树 LCA 递归仍然成立：子树返回命中的目标或已算出的祖先。 当前结点本身是目标则直接返回；左右都非空则当前为祖先，否则传递非空一侧。 我们用一个哈希表 $s$ 记录数组 $nodes$ 中所有节点的值，然后使用深度优先搜索，当遍历到的节点为空或者节点的值在哈希表 $s$ 中时，返回当前节点。否则，递归遍历左右子树，如果左右子树的返回值都不为空，说明当前节点就是最近公共祖先，否则返回不为空的那个子树的返回值。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是二叉树的节点数和数组 nodes 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1676.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV1:
    def lowestCommonAncestor(
        self, root: 'TreeNode', nodes: 'list[TreeNode]'
    ) -> 'TreeNode':
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None or root.val in s:
                return root
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            left, right = dfs(root.left), dfs(root.right)
            if left and right:
                return root
            return left or right

        # 3. 样例 1 中的一步  nodes=[节点(4),节点(7)] → s={4,7}。
        s = {node.val for node in nodes}
        return dfs(root)

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1676.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV
class SolutionV2:
  def lowestCommonAncestor(
      self,
      root: 'TreeNode',
      nodes: 'list[TreeNode]',
  ) -> 'TreeNode':
    nodes = set(nodes)

    def lca(root: 'TreeNode') -> 'TreeNode':
      if not root:
        return None
      if root in nodes:
        return root
      left = lca(root.left)
      right = lca(root.right)
      if left and right:
        return root
      return left or right

    return lca(root)

Solution = SolutionV1



# 解法 3 · 深度优先搜索、哈希集合
# 以 dfs(node, lookup) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lowest-common-ancestor-of-a-binary-tree-iv.cpp

class SolutionV3(object):
    def lowestCommonAncestor(self, root, nodes):
        """
        :type root: TreeNode
        :type nodes: List[TreeNode]
        """
        def dfs(node, lookup):
            if not node or node in lookup:
                return node
            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            left, right = dfs(node.left, lookup), dfs(node.right, lookup)
            if left and right:
                return node
            return left or right
        
        return dfs(root, set(nodes))
