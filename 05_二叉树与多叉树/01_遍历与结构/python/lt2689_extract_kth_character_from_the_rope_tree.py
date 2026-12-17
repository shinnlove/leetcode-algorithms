# LeetCode 2689 · 从 Rope 树中提取第 K 个字符 / Extract Kth Character From The Rope Tree · Easy
# 配套笔记  ../LT_2689_二叉树与多叉树_从_Rope_树中提取第_K_个字符.md
# 手算样例 1（参数列表 → 参考结果）  [[10,4,"abcpoe","g","rta"],6] → "b"
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1660
# https://leetcode.cn/problems/extract-kth-character-from-the-rope-tree/
# DFS、迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2689.Extract%20Kth%20Character%20From%20The%20Rope%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2689.%20Extract%20Kth%20Character%20From%20The%20Rope%20Tree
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
# 绳子树把字符串存在叶上，内部节点用长度描述拼接。要第 $k$ 个字符。树规模允许先还原整串再下标访问，尽管理论上可按长度走单条路径。 DFS：叶返回 $val$，内部返回左右串拼接，最后取 $[k-1]$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树中节点的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2689.Extract%20Kth%20Character%20From%20The%20Rope%20Tree/README.md
# Definition for a rope tree node.
# class RopeTreeNode(object):
#     def __init__(self, len=0, val="", left=None, right=None):
#         self.len = len
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def getKthCharacter(self, root: Optional[object], k: int) -> str:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return ""
            if root.len == 0:
                return root.val
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root.left) + dfs(root.right)

        return dfs(root)[k - 1]

# 解法 2 · 迭代
# 时间 O(n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2689.%20Extract%20Kth%20Character%20From%20The%20Rope%20Tree
class SolutionV2:
  def getKthCharacter(self, root: object | None, k: int) -> str:
    """:type root: RopeTreeNode | None"""
    if root.len == 0:
      return root.val[k - 1]
    leftLen = (0 if not root.left
               else max(root.left.len, len(root.left.val)))
    # 边界自测  令 leftLen 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
    if leftLen >= k:
      return self.getKthCharacter(root.left, k)
    return self.getKthCharacter(root.right, k - leftLen)

Solution = SolutionV1
