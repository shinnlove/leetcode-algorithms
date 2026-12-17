# LeetCode 1506 · 找到 N 叉树的根节点 / Find Root of N-Ary Tree · Medium
# 配套笔记  ../LT_1506_二叉树与多叉树_找到_N_叉树的根节点.md
# 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1151
# https://leetcode.cn/problems/find-root-of-n-ary-tree/
# 位运算、O(n) Space
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1506.Find%20Root%20of%20N-Ary%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-root-of-n-ary-tree.md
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

# 解法 1 · 位运算
# 给定一棵 $N$ 叉树的全部节点，求根。根在列表中只出现一次，其余节点还会作为某个父亲的孩子再出现一次。用哈希表记录所有孩子后，列表中未出现在孩子集合里的节点即为根，但需要额外线性空间。 每个非根值出现偶数次、根值出现奇数次，异或恰好消去成对出现的值。遍历每个节点及其孩子，将全部值异或到 $x$，再在列表中找回值为 $x$ 的节点即可，额外空间为常数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 tree 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1506.Find%20Root%20of%20N-Ary%20Tree/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children if children is not None else []
"""


class SolutionV1:
    def findRoot(self, tree: list['Node']) -> 'Node':
        x = 0
        for node in tree:
            # 样例 1 中的一步  x=0, node.val=1, node=节点(1) → x=1。
            x ^= node.val
            for child in node.children:
                x ^= child.val
        return next(node for node in tree if node.val == x)

# 解法 2 · O(n) Space
# The root of a tree is the only node that is never a child of any other node. By collecting all child nodes into a set, we can identify the root as the node whose value does not appear in the set. Every non-root node will appear exactly once as someone's child, but the root never will.
# 时间: O(N) 空间: O(N)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-root-of-n-ary-tree.md
class SolutionV2:
    def findRoot(self, tree: List['Node']) -> 'Node':
        # set that contains all the child nodes.
        seen = set()

        # add all the child nodes into the set
        for node in tree:
            for child in node.children:
                # we could either add the value or the node itself.
                seen.add(child.val)

        # find the node that is not in the child node set.
        for node in tree:
            if node.val not in seen:
                return node

Solution = SolutionV1
