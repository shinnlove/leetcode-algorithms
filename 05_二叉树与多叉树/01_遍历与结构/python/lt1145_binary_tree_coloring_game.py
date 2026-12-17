# LeetCode 1145 · 二叉树着色游戏 / Binary Tree Coloring Game · Medium
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1327
# https://leetcode.cn/problems/binary-tree-coloring-game/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1145.Binary%20Tree%20Coloring%20Game/README.md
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
# 先手占据 $x$ 后，树被分成左子树、右子树与父方向三块。后手只需选三块中最大一块的根着色，即可独占该块。若这块结点数超过 $n/2$，后手必胜。找到 $x$ 后统计左右子树大小即可得到三块人数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点总数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1145.Binary%20Tree%20Coloring%20Game/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def btreeGameWinningMove(self, root: Optional[TreeNode], n: int, x: int) -> bool:
        def dfs(root):
            if root is None or root.val == x:
                return root
            return dfs(root.left) or dfs(root.right)

        def count(root):
            if root is None:
                return 0
            return 1 + count(root.left) + count(root.right)

        node = dfs(root)
        l, r = count(node.left), count(node.right)
        return max(l, r, n - l - r - 1) > n // 2

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return blue > n-blue` 给出了这一版最终取值的位置。
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-tree-coloring-game.cpp
# Time:  O(n)
# Space: O(h)

# Definition for a binary tree node.
class TreeNodeV2(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None


class SolutionV2(object):
    def btreeGameWinningMove(self, root, n, x):
        """
        :type root: TreeNodeV2
        :type n: int
        :type x: int
        :rtype: bool
        """
        def count(node, x, left_right):
            if not node:
                return 0
            left, right = count(node.left, x, left_right), count(node.right, x, left_right)
            if node.val == x:
                left_right[0], left_right[1] = left, right
            return left + right + 1

        left_right = [0, 0]
        count(root, x, left_right)
        blue = max(max(left_right), n-(sum(left_right)+1))
        return blue > n-blue
