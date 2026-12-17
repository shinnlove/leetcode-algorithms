# LeetCode 1379 · 找出克隆二叉树中的相同节点 / Find a Corresponding Node of a Binary Tree in a Clone of That Tree · Easy
# 配套笔记  ../LT_1379_二叉树与多叉树_找出克隆二叉树中的相同节点.md
# 手算样例 1（参数列表 → 参考结果）  [[7,4,3,null,null,6,19],3] → 3
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1462
# https://leetcode.cn/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1379.Find%20a%20Corresponding%20Node%20of%20a%20Binary%20Tree%20in%20a%20Clone%20of%20That%20Tree/README.md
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
# 在结构相同的克隆树上找到与 $target$ 对应的节点。节点值可以用来对照，但进阶允许重复值，故不能只比数值。两棵树同步 DFS，在原树走到 $target$ 时返回克隆树上的同位节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1379.Find%20a%20Corresponding%20Node%20of%20a%20Binary%20Tree%20in%20a%20Clone%20of%20That%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV1:
    def getTargetCopy(
        self, original: TreeNode, cloned: TreeNode, target: TreeNode
    ) -> TreeNode:
        def dfs(root1: TreeNode, root2: TreeNode) -> TreeNode:
            # 1. 处理 root1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root1 is None:
                return None
            if root1 == target:
                return root2
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root1.left, root2.left) or dfs(root1.right, root2.right)

        return dfs(original, cloned)

Solution = SolutionV1



# 解法 2 · 栈
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree.cpp
# Time:  O(n)
# Space: O(h)

import itertools


# Definition for a binary tree node.
class TreeNodeV2(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None


class SolutionV2(object):
    def getTargetCopy(self, original, cloned, target):
        """
        :type original: TreeNodeV2
        :type cloned: TreeNodeV2
        :type target: TreeNodeV2
        :rtype: TreeNodeV2
        """
        def preorder_gen(node):
            stk = [node]
            while stk:
                node = stk.pop()
                if not node:
                    continue
                yield node
                stk.append(node.right)
                stk.append(node.left)
            
        for node1, node2 in zip(preorder_gen(original),
                                           preorder_gen(cloned)):
            if node1 == target:
                return node2
