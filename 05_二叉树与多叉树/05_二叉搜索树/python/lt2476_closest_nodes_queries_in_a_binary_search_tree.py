# LeetCode 2476 · 二叉搜索树最近节点查询 / Closest Nodes Queries in a Binary Search Tree · Medium
# 配套笔记  ../LT_2476_二叉树与多叉树_二叉搜索树最近节点查询.md
# 手算样例 1（参数列表 → 参考结果）  [[6,2,13,1,4,9,15,null,null,null,null,null,null,14],[2,5,16]] → [[2,2],[4,6],[15,-1]]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1645
# https://leetcode.cn/problems/closest-nodes-queries-in-a-binary-search-tree/
# 中序遍历 + 二分查找、显式栈深搜, 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2476.Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-nodes-queries-in-a-binary-search-tree.cpp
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

# 解法 1 · 中序遍历 + 二分查找
# BST 中序即为有序数组。 $n,q ≤ 10^5$，对每个查询在有序数组上二分：不超过 $x$ 的最大者与不小于 $x$ 的最小者，越界填 $-1$。
# 时间复杂度 O(n + m log n)，空间复杂度 O(n)。其中 n 和 m 分别是二叉搜索树中的节点数和查询数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2476.Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def closestNodes(
        self, root: Optional[TreeNode], queries: list[int]
    ) -> list[list[int]]:
        def dfs(root: Optional[TreeNode]):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left)
            nums.append(root.val)
            # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right)

        nums = []
        dfs(root)
        ans = []
        for x in queries:
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            # 4. 样例 1 中的一步  nums=[1,2,4,6,9,13,14,15], x=2 → i=1。
            i = bisect_left(nums, x + 1) - 1
            j = bisect_left(nums, x)
            mi = nums[i] if 0 <= i < len(nums) else -1
            mx = nums[j] if 0 <= j < len(nums) else -1
            ans.append([mi, mx])
        return ans

# 解法 2 · 显式栈深搜, 二分查找
# 时间 O(n + qlogn)，空间 O(n)；时间 O(n + qlog n)，空间 O(n + q)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-nodes-queries-in-a-binary-search-tree.cpp
# Time:  O(n + qlogn)
# Space: O(n)

import bisect


class TreeNodeV2(object):
    def __init__(self, val=0, left=None, right=None):
        pass


# iterative dfs, binary search
class SolutionV2(object):
    def closestNodes(self, root, queries):
        """
        :type root: Optional[TreeNodeV2]
        :type queries: List[int]
        :rtype: List[List[int]]
        """
        def iter_dfs():
            inorder = []
            stk = [(1, root)]
            while stk:
                step, node = stk.pop()
                if step == 1:
                    if not node:
                        continue
                    stk.append((1, node.right))
                    stk.append((2, node))
                    stk.append((1, node.left))
                elif step == 2:
                    inorder.append(node.val)
            return inorder

        inorder = iter_dfs()
        result = []
        for q in queries:
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            i = bisect.bisect_left(inorder, q)
            if i == len(inorder):
                result.append([inorder[i-1], -1])
            elif inorder[i] == q:
                result.append([inorder[i], inorder[i]])
            elif i-1 >= 0:
                result.append([inorder[i-1], inorder[i]])
            else:
                result.append([-1, inorder[i]])
        return result


# Time:  O(n + qlogn)
# Space: O(n)
import bisect


# dfs, binary search

Solution = SolutionV1
