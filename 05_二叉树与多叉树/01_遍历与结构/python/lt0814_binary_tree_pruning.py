# LeetCode 814 · 二叉树剪枝 / Binary Tree Pruning · Medium
# 配套笔记  ../LT_0814_二叉树与多叉树_二叉树剪枝.md
# 手算样例 1（参数列表 → 参考结果）  [[1,null,0,0,1]] → [1,null,0,null,1]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #957
# https://leetcode.cn/problems/binary-tree-pruning/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0814.Binary%20Tree%20Pruning/README.md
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
# 需要删去所有不含 $1$ 的子树。自顶向下无法在见到子树之前判断，应先递归处理左右孩子，再根据子树是否已被清空决定当前结点是否保留。 后序返回后，若结点值为 $0$ 且左右皆空，则整棵子树可删。结点至多 $200$ 个，一次 DFS 即可。 我们首先判断当前节点是否为空，如果为空则直接返回空节点。 否则，我们递归地对左右子树进行剪枝，并将剪枝后的左右子树重新赋值给当前节点的左右子节点。然后判断当前节点的值是否为 0 且左右子节点都为空，如果是则返回空节点，否则返回当前节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0814.Binary%20Tree%20Pruning/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def pruneTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return root
        # 2. 样例 1 中的一步  root.left=None, root=节点(1) → root.left=None。
        root.left = self.pruneTree(root.left)
        root.right = self.pruneTree(root.right)
        if root.val == 0 and root.left == root.right:
            return None
        return root

Solution = SolutionV1
