# LeetCode 563 · 二叉树的坡度 / Binary Tree Tilt · Easy
# 配套笔记  ../LT_0563_二叉树与多叉树_二叉树的坡度.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1396
# https://leetcode.cn/problems/binary-tree-tilt/
# 递归、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0563.Binary%20Tree%20Tilt/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/563.%20Binary%20Tree%20Tilt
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

# 解法 1 · 递归
# 坡度是左右子树节点和之差的绝对值，整棵树的坡度是各节点坡度之和。每个节点都需要两棵子树的和，适合后序。 DFS 返回子树节点和，回溯时把 $|l-r|$ 加进答案，并向上返回 $l+r+val$。一次遍历同时求出所有坡度。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0563.Binary%20Tree%20Tilt/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def findTilt(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]) -> int:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            l, r = dfs(root.left), dfs(root.right)
            nonlocal ans
            # 3. 本轮对 ans 的贡献是 abs(l - r)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += abs(l - r)
            return l + r + root.val

        ans = 0
        dfs(root)
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/563.%20Binary%20Tree%20Tilt
class SolutionV2:
  def findTilt(self, root: TreeNode | None) -> int:
    ans = 0

    def summ(root: TreeNode | None) -> None:
      nonlocal ans
      if not root:
        return 0

      l = summ(root.left)
      r = summ(root.right)
      # 本轮对 ans 的贡献是 abs(l - r)。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += abs(l - r)
      return root.val + l + r

    summ(root)
    return ans

Solution = SolutionV1
