# LeetCode 1372 · 二叉树中的最长交错路径 / Longest ZigZag Path in a Binary Tree · Medium
# 配套笔记  ../LT_1372_二叉树与多叉树_二叉树中的最长交错路径.md
# 手算样例 1（参数列表 → 参考结果）  [[1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]] → 3
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #723
# https://leetcode.cn/problems/longest-zigzag-path-in-a-binary-tree/
# DFS、显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1372.Longest%20ZigZag%20Path%20in%20a%20Binary%20Tree/README.md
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
# 之字形路径须左右交替下降。从每个节点、每种方向重新搜索会重复子树。DFS 时携带「若下一步向左/向右，当前已有的交错长度」： $l$ 表示到达本节点时最后一步向左的长度， $r$ 同理向右。进入左孩子时新的向左长度是 $r+1$，向右长度清零；右孩子对称。全程维护最大值。
# 时间复杂度 O(n)。其中 n 是树中节点的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1372.Longest%20ZigZag%20Path%20in%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def longestZigZag(self, root: TreeNode) -> int:
        def dfs(root, l, r):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            nonlocal ans
            # 2. ans 是滚动维护的历史最大值。新候选 l, r 不能改进时保留原值。
            ans = max(ans, l, r)
            dfs(root.left, r + 1, 0)
            # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right, 0, l + 1)

        ans = 0
        dfs(root, 0, 0)
        return ans

# 解法 2 · 显式栈
# 交错路径必须左右交替下降。从每个结点带着到达时最后一步向左的长度 $l$、向右的长度 $r$ 向下递归，左孩子接上 $r+1$ 并把向右长度清零，右孩子对称，可以在较短的树上求出最长交错路径。 结点个数可达 $5× 10^4$。一条链会按结点个数递归，调用栈会溢出。 每个结点的 $l$ 和 $r$ 只由父结点的另一步决定，答案又只取全程最大值，不需要等子树返回。 因此用显式栈保存结点以及到达它的 $l$、 $r$。弹出后更新答案，再把右孩子、左孩子连同新的长度压入栈。左孩子后压入，因而先被处理。 我们用显式栈遍历二叉树。栈中每个元素保存当前结点，以及到达该结点时最后一步向左、向右的交错长度 $l$ 和 $r$。 弹出一个结点后，用 $max(l, r)$ 更新答案。若存在左孩子，则它的向左长度为 $r+1$、向右长度为 $0$；右孩子的向右长度为 $l+1$、向左长度为 $0$。根结点的 $l$ 和 $r$ 都是 $0$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1372.Longest%20ZigZag%20Path%20in%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def longestZigZag(self, root: TreeNode) -> int:
        ans = 0
        stk = [(root, 0, 0)]
        while stk:
            node, l, r = stk.pop()
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            # 2. ans 是滚动维护的历史最大值。新候选 l, r 不能改进时保留原值。
            ans = max(ans, l, r)
            stk.append((node.right, 0, l + 1))
            stk.append((node.left, r + 1, 0))
        return ans

Solution = SolutionV1
