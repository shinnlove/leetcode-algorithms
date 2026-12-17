# LeetCode 1026 · 节点与其祖先之间的最大差值 / Maximum Difference Between Node and Ancestor · Medium
# 配套笔记  ../LT_1026_二叉树与多叉树_节点与其祖先之间的最大差值.md
# 手算样例 1（参数列表 → 参考结果）  [[8,3,10,1,6,null,14,null,null,4,7,13]] → 7
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1139
# https://leetcode.cn/problems/maximum-difference-between-node-and-ancestor/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1026.Maximum%20Difference%20Between%20Node%20and%20Ancestor/README.md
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
# 对每个节点向上收集全部祖先再求最大差， $n≤ 5000$ 时路径重复、时间偏大。路径上真正用到的只有祖先的最小值与最大值。 下行时把当前路径的 $mi,mx$ 传给子节点，在每个节点用 $|val-mi|$ 与 $|val-mx|$ 更新全局答案，再把本节点纳入区间后继续。 一次 DFS 遍历整棵树即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1026.Maximum%20Difference%20Between%20Node%20and%20Ancestor/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def maxAncestorDiff(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode], mi: int, mx: int):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            nonlocal ans
            ans = max(ans, abs(mi - root.val), abs(mx - root.val))
            # 2. mi 是滚动维护的历史最小值。新候选 root.val 不能改进时保留原值。
            mi = min(mi, root.val)
            mx = max(mx, root.val)
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, mi, mx)
            dfs(root.right, mi, mx)

        ans = 0
        dfs(root, root.val, root.val)
        return ans

Solution = SolutionV1



# 解法 2 · 迭代 栈 solution
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-difference-between-node-and-ancestor.cpp
# Time:  O(n)
# Space: O(h)

# Definition for a binary tree node.
class TreeNodeV2(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None


# iterative stack solution
class SolutionV2(object):
    def maxAncestorDiff(self, root):
        """
        :type root: TreeNodeV2
        :rtype: int
        """
        result = 0
        stack = [(root, 0, float("inf"))]
        while stack:
            node, mx, mn = stack.pop()
            if not node:
                continue
            # 1. result 是滚动维护的历史最大值。新候选 mx-node.val, node.val-mn 不能改进时保留原值。
            result = max(result, mx-node.val, node.val-mn)
            mx = max(mx, node.val)
            # 2. mn 是滚动维护的历史最小值。新候选 node.val 不能改进时保留原值。
            mn = min(mn, node.val)
            stack.append((node.left, mx, mn))
            stack.append((node.right, mx, mn))
        return result


