# LeetCode 1485 · 克隆含随机指针的二叉树 / Clone Binary Tree With Random Pointer · Medium
# 配套笔记  ../LT_1485_二叉树与多叉树_克隆含随机指针的二叉树.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,null],null,[4,3],[7,0]]] → [[1,null],null,[4,3],[7,0]]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1168
# https://leetcode.cn/problems/clone-binary-tree-with-random-pointer/
# 哈希表 + DFS、DFS、哈希计数、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1485.Clone%20Binary%20Tree%20With%20Random%20Pointer/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/clone-binary-tree-with-random-pointer.cpp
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

# 解法 1 · 哈希表 + DFS
# 除左右孩子外还有 $random$，可能指向任意已访问或未访问节点，朴素递归会在环上死循环或重复复制。 用哈希表记下原节点到副本的映射：先建副本并写入表，再递归左、右、 $random$。已复制的节点直接返回映射，保证同一原节点只生成一份。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1485.Clone%20Binary%20Tree%20With%20Random%20Pointer/README.md
# Definition for Node.
# class Node:
#     def __init__(self, val=0, left=None, right=None, random=None):
#         self.val = val
#         self.left = left
#         self.right = right
#         self.random = random


class SolutionV1:
    def copyRandomBinaryTree(self, root: "Optional[Node]") -> "Optional[NodeCopy]":
        def dfs(root: Optional[Node]) -> Optional[NodeCopy]:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return None
            if root in seen:
                return seen[root]
            # 2. 样例 1 中的一步  root.val=1, root=节点(1) → copy=节点(1)。
            copy = NodeCopy(root.val)
            seen[root] = copy
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            copy.left = dfs(root.left)
            copy.right = dfs(root.right)
            copy.random = dfs(root.random)
            return copy

        seen = {}
        return dfs(root)

# 解法 2 · DFS、哈希计数、栈
# 以 dfs(node, lookup) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/clone-binary-tree-with-random-pointer.cpp
class SolutionV2(object):
    def copyRandomBinaryTree(self, root):
        """
        :type root: Node
        :rtype: NodeCopy
        """ 
        lookup = collections.defaultdict(lambda: NodeCopy())
        lookup[None] = None
        stk = [root]
        while stk:
            node = stk.pop()
            if not node:
                continue
            lookup[node].val = node.val
            lookup[node].left = lookup[node.left]
            lookup[node].right = lookup[node.right]
            lookup[node].random = lookup[node.random]
            stk.append(node.right)
            stk.append(node.left)
        return lookup[root]


# Time:  O(n)
# Space: O(n)
import collections


class Solution2_RecuV2(object):
    def copyRandomBinaryTree(self, root):
        """
        :type root: Node
        :rtype: NodeCopy
        """ 
        def dfs(node, lookup):
            if not node:
                return
            lookup[node].val = node.val
            lookup[node].left = lookup[node.left]
            lookup[node].right = lookup[node.right]
            lookup[node].random = lookup[node.random]
            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left, lookup)
            dfs(node.right, lookup)
    
        lookup = collections.defaultdict(lambda: NodeCopy())
        lookup[None] = None
        dfs(root, lookup)
        return lookup[root]


Solution = SolutionV1
