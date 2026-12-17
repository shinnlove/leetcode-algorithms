# LeetCode 1666 · 改变二叉树的根节点 / Change the Root of a Binary Tree · Medium
# 配套笔记  ../LT_1666_二叉树与多叉树_改变二叉树的根节点.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],7] → [7,2,null,5,4,3,6,null,null,null,1,null,null,0,8]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1796
# https://leetcode.cn/problems/change-the-root-of-a-binary-tree/
# 自底向上模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1666.Change%20the%20Root%20of%20a%20Binary%20Tree/README.md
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

# 解法 1 · 自底向上模拟
# 要把叶结点提成新根，沿叶到旧根的父链翻转边：孩子变父，父变左子，原左子若存在则改挂到右。 自底向上走这条链，维护当前结点、父与祖父，切断旧边并改指针，最后把新根的 $parent$ 置空。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为二叉树节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1666.Change%20the%20Root%20of%20a%20Binary%20Tree/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val):
        self.val = val
        self.left = None
        self.right = None
        self.parent = None
"""


class SolutionV1:
    def flipBinaryTree(self, root: "Node", leaf: "Node") -> "Node":
        # 样例 1 中的一步  leaf=节点(7) → cur=节点(7)。
        cur = leaf
        p = cur.parent
        while cur != root:
            gp = p.parent
            if cur.left:
                cur.right = cur.left
            cur.left = p
            p.parent = cur
            if p.left == cur:
                p.left = None
            elif p.right == cur:
                p.right = None
            cur = p
            p = gp
        leaf.parent = None
        return leaf

Solution = SolutionV1
