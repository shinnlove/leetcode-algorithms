# LeetCode 1660 · 纠正二叉树 / Correct a Binary Tree · Medium
# 配套笔记  ../LT_1660_二叉树与多叉树_纠正二叉树.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2,3] → [1,null,3]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1795
# https://leetcode.cn/problems/correct-a-binary-tree/
# DFS、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1660.Correct%20a%20Binary%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1660.%20Correct%20a%20Binary%20Tree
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

# 解法 1 · DFS
# 恰好有一个结点的右指针误指向了同层右侧某结点，删掉该错误结点及其整棵子树。先访问右子树再访问左子树，同层右侧的终点就会先被看到。 先序且先右后左：若当前右孩子已在访问集合中，说明当前结点是错误点，返回空以切断。 集合 $vis$ 记录已访问结点，递归写回左右孩子。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1660.Correct%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def correctBinaryTree(self, root: TreeNode) -> TreeNode:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None or root.right in vis:
                return None
            vis.add(root)
            # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root.right = dfs(root.right)
            root.left = dfs(root.left)
            return root

        vis = set()
        return dfs(root)

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1660.%20Correct%20a%20Binary%20Tree
class SolutionV2:
  def __init__(self):
    self.seen = set()

  def correctBinaryTree(self, root: TreeNode | None) -> TreeNode | None:
    # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if root == None:
      return None
    if root.right and root.right.val in self.seen:
      return None
    self.seen.add(root.val)
    root.right = self.correctBinaryTree(root.right)
    root.left = self.correctBinaryTree(root.left)
    return root

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n)，空间 O(w)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/correct-a-binary-tree.cpp
# Time:  O(n)
# Space: O(w)

# Definition for a binary tree node.
class TreeNodeV3(object):
    def __init__(self, val=0, left=None, right=None):
        pass


class SolutionV3(object):
    def correctBinaryTree(self, root):
        """
        :type root: TreeNodeV3
        :rtype: TreeNodeV3
        """
        q = {root:None}
        while q:
            new_q = {}
            for node, parent in q.items():
                if node.right in q:
                    if parent.left == node:
                        parent.left = None
                    else:
                        parent.right = None
                    return root
                if node.left:
                    new_q[node.left] = node
                if node.right:
                    new_q[node.right] = node
            q = new_q
