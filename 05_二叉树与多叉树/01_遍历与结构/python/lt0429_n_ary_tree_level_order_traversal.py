# LeetCode 429 · N 叉树的层序遍历 / N-ary Tree Level Order Traversal · Medium
# 配套笔记  ../LT_0429_二叉树与多叉树_N_叉树的层序遍历.md
# 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [[1],[3,2,4],[5,6]]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1771
# https://leetcode.cn/problems/n-ary-tree-level-order-traversal/
# BFS、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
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
# 层序结果按层分组。深度优先若不分层，会把不同层的值混在一起。 队列记录当前层：每次先记下队长，弹出这些节点写入本层列表，并把它们的孩子入队。空根返回空列表。 用队长界定一层，保证同一层从左到右，且孩子在下一轮才被处理。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""


class SolutionV1:
    def levelOrder(self, root: 'Node') -> list[list[int]]:
        ans = []
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return ans
        # 2. 样例 1 中的一步  root=节点(1) → q=[节点(1)]。
        q = deque([root])
        while q:
            t = []
            # 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                root = q.popleft()
                t.append(root.val)
                q.extend(root.children)
            ans.append(t)
        return ans

# 解法 2 · DFS
# 以 dfs(root, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 方法一依赖队列。若按深度递归，把节点值追加到 $ans[i]$，层数不足时先扩一层，同样能得到层序。 少一个队列，递归栈承担层信息；同一层仍按孩子从左到右的访问顺序写入。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""


class SolutionV2:
    def levelOrder(self, root: 'Node') -> list[list[int]]:
        def dfs(root, i):
            # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if len(ans) <= i:
                ans.append([])
            ans[i].append(root.val)
            for child in root.children:
                dfs(child, i + 1)

        ans = []
        dfs(root, 0)
        return ans

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n)，辅助 O(w)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/n-ary-tree-level-order-traversal.cpp
# Time:  O(n)
# Space: O(w)

class NodeV3(object):
    def __init__(self, val, children):
        self.val = val
        self.children = children


class SolutionV3(object):
    def levelOrder(self, root):
        """
        :type root: NodeV3
        :rtype: List[List[int]]
        """
        if not root:
            return []
        result, q = [], [root]
        while q:
            result.append([node.val for node in q])
            q = [child for node in q for child in node.children if child]
        return result

