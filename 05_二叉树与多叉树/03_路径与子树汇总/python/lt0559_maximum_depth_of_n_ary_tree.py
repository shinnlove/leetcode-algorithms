# LeetCode 559 · N 叉树的最大深度 / Maximum Depth of N-ary Tree · Easy
# 配套笔记  ../LT_0559_二叉树与多叉树_N_叉树的最大深度.md
# 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → 3
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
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
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return 0
        mx = 0
        for child in root.children:
            # 2. mx 是滚动维护的历史最大值。新候选 self.maxDepth(child) 不能改进时保留原值。
            mx = max(mx, self.maxDepth(child))
        return 1 + mx

Solution = SolutionV1
