# LeetCode 559 · N 叉树的最大深度 / Maximum Depth of N-ary Tree · Easy
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1732
# https://leetcode.cn/problems/maximum-depth-of-n-ary-tree/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0559.Maximum%20Depth%20of%20N-ary%20Tree/README.md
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
# N 叉树深度是根到最深叶子的边数加一。与二叉树相同，取所有孩子深度的最大值再加一。 空节点深度为 $0$。遍历 `children` 递归求深度，维护最大值。每个节点访问一次。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0559.Maximum%20Depth%20of%20N-ary%20Tree/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val: Optional[int] = None, children: Optional[list['Node']] = None):
        self.val = val
        self.children = children
"""


class SolutionV1:
    def maxDepth(self, root: "Node") -> int:
        if root is None:
            return 0
        mx = 0
        for child in root.children:
            mx = max(mx, self.maxDepth(child))
        return 1 + mx

Solution = SolutionV1
