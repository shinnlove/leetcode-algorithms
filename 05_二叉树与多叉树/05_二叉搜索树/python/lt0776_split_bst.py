# LeetCode 776 · 拆分二叉搜索树 / Split BST · Medium
# 配套笔记  ../LT_0776_二叉树与多叉树_拆分二叉搜索树.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,6,1,3,5,7],2] → [[2,1],[4,3,6,null,null,5,7]]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1545
# https://leetcode.cn/problems/split-bst/
# 递归、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0776.Split%20BST/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/776.%20Split%20BST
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
# 按阈值把 BST 拆成 $≤ target$ 与 $>target$ 两棵，仍保持 BST。节点很少，递归按根与阈值的关系切开即可。 根 $≤ target$ 则整棵左子树都在较小那棵，只需拆右子树，把较小的右半接回根。根较大则对称拆左子树。 返回一对根指针。空树返回两个空。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0776.Split%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def splitBST(
        self, root: Optional[TreeNode], target: int
    ) -> list[Optional[TreeNode]]:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return [None, None]
            if root.val <= target:
                # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                l, r = dfs(root.right)
                root.right = l
                return [root, r]
            else:
                # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                l, r = dfs(root.left)
                root.left = r
                return [l, root]

        return dfs(root)

# 解法 2 · 逐项维护状态
# 时间 O(h)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/776.%20Split%20BST
class SolutionV2:
  def splitBST(self, root: TreeNode | None, target: int) -> list[TreeNode | None]:
    if not root:
      return None, None
    if root.val > target:
      left, right = self.splitBST(root.left, target)
      root.left = right
      return left, root
    else:  # root.val <= target
      left, right = self.splitBST(root.right, target)
      root.right = left
      return root, right

Solution = SolutionV1
