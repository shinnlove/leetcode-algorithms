# LeetCode 1302 · 层数最深叶子节点的和 / Deepest Leaves Sum · Medium
# 配套笔记  ../LT_1302_二叉树与多叉树_层数最深叶子节点的和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,null,6,7,null,null,null,null,8]] → 15
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1195
# https://leetcode.cn/problems/deepest-leaves-sum/
# BFS、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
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

# 解法 1 · BFS
# 最深一层叶子的和，可以先求树高再扫一遍累加，但两次遍历并无必要。层序遍历按深度推进，每一层的节点值和都可以在出队时当场求出。 队列为空时所记录的那一层，恰为最深一层。为此用队列存放当前层，逐层覆盖 $ans$，遍历结束时 $ans$ 即为最深叶子之和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def deepestLeavesSum(self, root: Optional[TreeNode]) -> int:
        # 1. 样例 1 中的一步  root=节点(1) → q=[节点(1)]。
        q = deque([root])
        while q:
            ans = 0
            # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                # 3. 本轮对 ans 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += node.val
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
        return ans

# 解法 2 · DFS
# 广度优先需要与最宽一层成正比的额外空间。若改为递归，只需在下降时携带深度：等于当前最大深度则累加，超过则重置和与最大深度。一次遍历即可同时维护最深叶子之和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def deepestLeavesSum(self, root: Optional[TreeNode]) -> int:
        def dfs(root, i):
            nonlocal ans, mx
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if i == mx:
                # 2. 本轮对 ans 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += root.val
            elif i > mx:
                ans = root.val
                mx = i
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, i + 1)
            dfs(root.right, i + 1)

        ans = mx = 0
        dfs(root, 1)
        return ans

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n)，辅助 O(w)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/deepest-leaves-sum.cpp
# Time:  O(n)
# Space: O(w)

# Definition for a binary tree node.
class TreeNodeV3(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None


class SolutionV3(object):
    def deepestLeavesSum(self, root):
        """
        :type root: TreeNodeV3
        :rtype: int
        """
        curr = [root]
        while curr:
            prev, curr = curr, [child for p in curr for child in [p.left, p.right] if child]
        return sum(node.val for node in prev)
