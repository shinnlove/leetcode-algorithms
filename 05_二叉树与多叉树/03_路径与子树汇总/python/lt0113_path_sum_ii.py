# LeetCode 113 · 路径总和 II / Path Sum II · Medium
# 配套笔记  ../LT_0113_二叉树与多叉树_路径总和_II.md
# 要返回所有路径，回溯时恢复路径状态。
# 手算样例 1（参数列表 → 参考结果）  [[5,4,8,11,null,13,4,7,2,null,null,5,1],22] → [[5,4,11,2],[5,8,4,5]]
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #299
# https://leetcode.cn/problems/path-sum-ii/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0113.Path%20Sum%20II/README.md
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
# 与「路径总和」不同，这里要列出每一条和为 $targetSum$ 的根到叶子路径。 $n ≤ 5000$，最坏每条路径都要复制进答案，时间可达 $O(n^2)$。 深度优先向下走时把节点压入当前路径并累加和，到达叶子且和相等则拷贝一份；回溯时弹出，以便左右分支共用同一缓冲区。 我们从根节点开始，递归遍历所有从根节点到叶子节点的路径，并记录路径和。当遍历到叶子节点时，如果此时路径和等于 $targetSum$，则将此路径加入答案。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0113.Path%20Sum%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> list[list[int]]:
        def dfs(root, s):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            # 2. 本轮对 s 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
            s += root.val
            t.append(root.val)
            if root.left is None and root.right is None and s == targetSum:
                ans.append(t[:])
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, s)
            dfs(root.right, s)
            # 4. 样例 1 中的一步  t=[5,4,11,7] → t=[5,4,11]。
            t.pop()

        ans = []
        t = []
        dfs(root, 0)
        return ans

Solution = SolutionV1
