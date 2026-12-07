# LeetCode 897 · 递增顺序搜索树 / Increasing Order Search Tree · Easy
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1322
# https://leetcode.cn/problems/increasing-order-search-tree/
# DFS 中序遍历、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0897.Increasing%20Order%20Search%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/897.%20Increasing%20Order%20Search%20Tree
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

# 解法 1 · DFS 中序遍历
# 把二叉搜索树展成只有右孩子的递增链。中序恰好是递增序，结点至多 $100$ 个，中序时改指针即可，不必先收集再重建。 哑结点接在链头，访问到一个结点就接到 $prev$ 右侧并清空左孩子，再继续中序。最后返回哑结点的右孩子。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0897.Increasing%20Order%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def increasingBST(self, root: TreeNode) -> TreeNode:
        def dfs(root):
            if root is None:
                return
            nonlocal prev
            dfs(root.left)
            prev.right = root
            root.left = None
            prev = root
            dfs(root.right)

        dummy = prev = TreeNode(right=root)
        dfs(root)
        return dummy.right

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return res` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/897.%20Increasing%20Order%20Search%20Tree
class SolutionV2:
  def increasingBST(self, root: TreeNode, tail: TreeNode = None) -> TreeNode:
    if not root:
      return tail

    res = self.increasingBST(root.left, root)
    root.left = None
    root.right = self.increasingBST(root.right, tail)
    return res

Solution = SolutionV1
