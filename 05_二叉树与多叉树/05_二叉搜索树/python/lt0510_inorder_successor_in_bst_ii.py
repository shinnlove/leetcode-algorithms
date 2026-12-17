# LeetCode 510 · 二叉搜索树中的中序后继 II / Inorder Successor in BST II · Medium
# 配套笔记  ../LT_0510_二叉树与多叉树_二叉搜索树中的中序后继_II.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3],1] → 2
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1497
# https://leetcode.cn/problems/inorder-successor-in-bst-ii/
# 分情况讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0510.Inorder%20Successor%20in%20BST%20II/README.md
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

# 解法 1 · 分情况讨论
# 普通 BST 中序后继可中序遍历或从根下行，但本题只有父指针、没有整棵树入口，不能从根重走。 后继只有两类：存在右子树时，是右子树最左节点；否则沿父指针上爬，直到当前节点是其父的左孩子，父节点即为后继。两种情况都沿一条链走，无需额外存储。
# 时间复杂度 O(h)，空间复杂度 O(1)。其中 h 是二叉树的高度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0510.Inorder%20Successor%20in%20BST%20II/README.md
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
    def inorderSuccessor(self, node: "Node") -> "Optional[Node]":
        if node.right:
            node = node.right
            while node.left:
                node = node.left
            return node
        while node.parent and node.parent.right is node:
            # 样例 2 中的一步  node.parent=节点(5), node=节点(6) → node=节点(5)。
            node = node.parent
        return node.parent

Solution = SolutionV1
