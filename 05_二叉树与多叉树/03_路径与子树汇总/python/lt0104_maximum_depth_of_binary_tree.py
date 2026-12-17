# LeetCode 104 · 二叉树的最大深度 / Maximum Depth of Binary Tree · Easy
# 配套笔记  ../LT_0104_二叉树与多叉树_二叉树的最大深度.md
# 返回左右子树高度最大值加一。
# 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → 3
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #91
# https://leetcode.cn/problems/maximum-depth-of-binary-tree/
# 递归、逐层 BFS 计数、显式 DFS 栈携带路径深度
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0104.Maximum%20Depth%20of%20Binary%20Tree/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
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
# 树的深度是根到最远叶子的边数加一。层序统计层数可行， $n ≤ 10^4$ 时间足够。树本身按递归定义，当前树的深度等于左右子树深度的较大值再加一，空树深度为 $0$。为此对左右子树递归求深度后取最大即可。 递归遍历左右子树，求左右子树的最大深度，然后取最大值加 $1$ 即可。
# 时间复杂度 O(n)。其中 n 是二叉树的节点数。每个节点在递归中只被遍历一次。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0104.Maximum%20Depth%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def maxDepth(self, root: TreeNode) -> int:
        # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return 0
        l, r = self.maxDepth(root.left), self.maxDepth(root.right)
        return 1 + max(l, r)

# 解法 2 · 逐层 BFS 计数
# 队列的当前长度确定一层的边界。处理完所有当前节点才把深度加一。
# 时间 O(n)，辅助 O(w)，w 为最大层宽。
# 本版依据题面独立实现
class SolutionV2:
    def maxDepth(self, root):
        level = [root] if root else []
        depth = 0
        while level:
            depth += 1
            level = [v for u in level for v in (u.left, u.right) if v]
        return depth

# 解法 3 · 显式 DFS 栈携带路径深度
# 入栈时记录到根的节点数。遇到深度更大的节点就更新最大值，处理偏斜树时避开语言递归限制。
# 时间 O(n)，辅助 O(h)，h 为树高。
# 本版依据题面独立实现
class SolutionV3:
    def maxDepth(self, root):
        work = [(root, 1)] if root else []
        best = 0
        while work:
            node, depth = work.pop()
            # best 是滚动维护的历史最大值。新候选 depth 不能改进时保留原值。
            best = max(best, depth)
            if node.left: work.append((node.left, depth + 1))
            if node.right: work.append((node.right, depth + 1))
        return best

Solution = SolutionV1
