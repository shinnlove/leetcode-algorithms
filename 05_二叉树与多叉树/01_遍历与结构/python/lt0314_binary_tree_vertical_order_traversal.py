# LeetCode 314 · 二叉树的垂直遍历 / Binary Tree Vertical Order Traversal · Medium
# 配套笔记  ../LT_0314_二叉树与多叉树_二叉树的垂直遍历.md
# 同列按层序访问顺序输出。
# 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [[9],[3,15],[20],[7]]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #493
# https://leetcode.cn/problems/binary-tree-vertical-order-traversal/
# DFS、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0314.Binary%20Tree%20Vertical%20Order%20Traversal/README.md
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
# 竖直遍历按列从左到右、列内从上到下输出。DFS 访问顺序并非层序，同一列可能先深后浅。 为此在递归中记录深度与横向偏移，按列分桶后再按深度排序。列键排序保证从左到右。 DFS 遍历二叉树，记录每个节点的值、深度，以及横向的偏移量。然后对所有节点按照横向偏移量从小到大排序，再按照深度从小到大排序，最后按照横向偏移量分组。
# 时间复杂度 O(n log log n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0314.Binary%20Tree%20Vertical%20Order%20Traversal/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def verticalOrder(self, root: Optional[TreeNode]) -> list[list[int]]:
        def dfs(root, depth, offset):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            d[offset].append((depth, root.val))
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, depth + 1, offset - 1)
            dfs(root.right, depth + 1, offset + 1)

        d = defaultdict(list)
        dfs(root, 0, 0)
        ans = []
        for _, v in sorted(d.items()):
            v.sort(key=lambda x: x[0])
            # 3. 样例 1 中的一步  v=[(1,9)], ans=[] → ans=[[9]]。
            ans.append([x[1] for x in v])
        return ans

# 解法 2 · BFS
# 方法一同一列还需按深度再排序。BFS 按层推进，先入队者深度更小，列内自然有序，只需按列键排序输出。左右孩子分别带偏移 $-1$、 $+1$ 入队。 本题较好的做法应该是 BFS，从上往下逐层进行遍历。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是二叉树的结点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0314.Binary%20Tree%20Vertical%20Order%20Traversal/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def verticalOrder(self, root: Optional[TreeNode]) -> list[list[int]]:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return []
        q = deque([(root, 0)])
        d = defaultdict(list)
        while q:
            # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                root, offset = q.popleft()
                d[offset].append(root.val)
                if root.left:
                    q.append((root.left, offset - 1))
                if root.right:
                    q.append((root.right, offset + 1))
        return [v for _, v in sorted(d.items())]

Solution = SolutionV1



# 解法 3 · 哈希计数
# 时间 O(n)，辅助 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-tree-vertical-order-traversal.cpp
# Time:  O(n)
# Space: O(n)

import collections


# BFS + hash solution.
class SolutionV3(object):
    def verticalOrder(self, root):
        """
        :type root: TreeNode
        :rtype: List[List[int]]
        """
        cols = collections.defaultdict(list)
        queue = [(root, 0)]
        for node, i in queue:
            if node:
                cols[i].append(node.val)
                queue += (node.left, i - 1), (node.right, i + 1)
        return [cols[i] for i in range(min(cols.keys()),
                                        max(cols.keys()) + 1)] if cols else []

