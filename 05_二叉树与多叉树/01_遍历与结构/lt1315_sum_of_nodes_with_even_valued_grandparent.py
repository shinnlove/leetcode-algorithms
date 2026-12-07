# LeetCode 1315 · 祖父节点值为偶数的节点和 / Sum of Nodes with Even-Valued Grandparent · Medium
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1149
# https://leetcode.cn/problems/sum-of-nodes-with-even-valued-grandparent/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1315.Sum%20of%20Nodes%20with%20Even-Valued%20Grandparent/README.md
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
# 累加「祖父为偶数」的节点值。自底向上再回头找祖父，需要额外存父指针。自顶向下传递父节点的值：当前节点的父值为偶数时，其两个孩子恰为祖父为偶数的节点，直接加到答案里，再把自身值传给子树。根没有祖父，传入奇数占位即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1315.Sum%20of%20Nodes%20with%20Even-Valued%20Grandparent/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def sumEvenGrandparent(self, root: TreeNode) -> int:
        def dfs(root: TreeNode, x: int) -> int:
            if root is None:
                return 0
            ans = dfs(root.left, root.val) + dfs(root.right, root.val)
            if x % 2 == 0:
                if root.left:
                    ans += root.left.val
                if root.right:
                    ans += root.right.val
            return ans

        return dfs(root, 1)

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return sumEvenGrandparentHelper(root, None, None)` 给出了这一版最终取值的位置。
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-nodes-with-even-valued-grandparent.cpp
# Time:  O(n)
# Space: O(h)

# Definition for a binary tree node.
class TreeNodeV2(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None


class SolutionV2(object):
    def sumEvenGrandparent(self, root):
        """
        :type root: TreeNodeV2
        :rtype: int
        """
        def sumEvenGrandparentHelper(root, p, gp):
            return sumEvenGrandparentHelper(root.left, root.val, p) + \
                   sumEvenGrandparentHelper(root.right, root.val, p) + \
                   (root.val if gp is not None and gp % 2 == 0 else 0) if root else 0

        return sumEvenGrandparentHelper(root, None, None)
