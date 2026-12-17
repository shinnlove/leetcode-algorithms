# LeetCode 285 · 二叉搜索树中的中序后继 / Inorder Successor in BST · Medium
# 配套笔记  ../LT_0285_二叉树与多叉树_二叉搜索树中的中序后继.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3],1] → 2
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1204
# https://leetcode.cn/problems/inorder-successor-in-bst/
# 二分搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0285.Inorder%20Successor%20in%20BST/README.md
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

# 解法 1 · 二分搜索
# 中序后继是值大于 $p$ 的最小结点。BST 上可像二分一样走：当前值大于 $p$ 则它是候选并转向左，否则转向右。 走完整条路径后记下的候选即为后继，高度时间内完成。
# 时间复杂度 O(h)，空间复杂度 O(1)。其中 h 为二叉搜索树的高度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0285.Inorder%20Successor%20in%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV1:
    def inorderSuccessor(self, root: TreeNode, p: TreeNode) -> Optional[TreeNode]:
        ans = None
        while root:
            if root.val > p.val:
                # 样例 1 中的一步  root=节点(2) → ans=节点(2)。
                ans = root
                root = root.left
            else:
                root = root.right
        return ans

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/285.%20Inorder%20Successor%20in%20BST
class SolutionV2:
  def inorderSuccessor(
      self,
      root: TreeNode | None,
      p: TreeNode | None,
  ) -> TreeNode | None:
    if not root:
      return None
    if root.val <= p.val:
      return self.inorderSuccessor(root.right, p)
    return self.inorderSuccessor(root.left, p) or root
