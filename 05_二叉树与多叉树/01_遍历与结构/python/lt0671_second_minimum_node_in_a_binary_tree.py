# LeetCode 671 · 二叉树中第二小的节点 / Second Minimum Node In a Binary Tree · Easy
# 配套笔记  ../LT_0671_二叉树与多叉树_二叉树中第二小的节点.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,5,null,null,5,7]] → 5
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1277
# https://leetcode.cn/problems/second-minimum-node-in-a-binary-tree/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0671.Second%20Minimum%20Node%20In%20a%20Binary%20Tree/README.md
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
# 特殊二叉树中每个内点等于两子之一的较小者，求严格次小值。不必排序整树。 根值即全局最小。DFS 收集所有大于根的节点，取其中最小者；没有则返回 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0671.Second%20Minimum%20Node%20In%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def findSecondMinimumValue(self, root: Optional[TreeNode]) -> int:
        def dfs(root):
            if root:
                # 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.left)
                dfs(root.right)
                nonlocal ans, v
                if root.val > v:
                    # 2. 样例 1 中的一步  ans=-1, root.val=5, root=节点(5) → ans=5。
                    ans = root.val if ans == -1 else min(ans, root.val)

        ans, v = -1, root.val
        dfs(root)
        return ans

Solution = SolutionV1



# 解法 2 · 堆、哈希集合
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/second-minimum-node-in-a-binary-tree.cpp
# Time:  O(n)
# Space: O(h)

import heapq


class SolutionV2(object):
    def findSecondMinimumValue(self, root):
        """
        :type root: TreeNode
        :rtype: int
        """
        def findSecondMinimumValueHelper(root, max_heap, lookup):
            if not root:
                return
            if root.val not in lookup:
                heapq.heappush(max_heap, -root.val)
                lookup.add(root.val)
                if len(max_heap) > 2:
                    lookup.remove(-heapq.heappop(max_heap))
            findSecondMinimumValueHelper(root.left, max_heap, lookup)
            findSecondMinimumValueHelper(root.right, max_heap, lookup)

        max_heap, lookup = [], set()
        findSecondMinimumValueHelper(root, max_heap, lookup)
        if len(max_heap) < 2:
            return -1
        return -max_heap[0]




# 解法 3 · 单调栈
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/python/671_Second_Minimum_Node_In_a_Binary_Tree.py
# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None

class SolutionV3(object):
    # def findSecondMinimumValue(self, root):
    #     """
    #     :type root: TreeNode
    #     :rtype: int
    #     """
    #     values = set()
    #     self.dfs(root, values)
    #     ans, min_value = float('inf'), root.val
    #     for n in values:
    #         if min_value < n and n < ans:
    #             ans = n
    #     return ans if ans < float('inf') else -1

    # def dfs(self, root, values):
    #     if not root:
    #         return
    #     values.add(root.val)
    #     self.dfs(root.left, values)
    #     self.dfs(root.right, values)

    def findSecondMinimumValue(self, root):
        if not root:
            return -1
        ans = float('inf')
        min_val = root.val
        stack = [root]
        while stack:
            curr = stack.pop()
            if not curr:
                continue
            if min_val < curr.val < ans:
                ans = curr.val
            elif curr.val == min_val:
                stack.append(curr.left)
                stack.append(curr.right)
        return ans if ans < float('inf') else -1
