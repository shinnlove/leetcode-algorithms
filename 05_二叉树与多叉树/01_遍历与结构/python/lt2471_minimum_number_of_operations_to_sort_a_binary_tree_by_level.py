# LeetCode 2471 · 逐层排序二叉树所需的最少操作数目 / Minimum Number of Operations to Sort a Binary Tree by Level · Medium
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1157
# https://leetcode.cn/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/
# BFS + 离散化 + 元素交换
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2471.Minimum%20Number%20of%20Operations%20to%20Sort%20a%20Binary%20Tree%20by%20Level/README.md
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

# 解法 1 · BFS + 离散化 + 元素交换
# 每层独立排序，操作是交换任意两值。最少交换次数等于置换中「不在循环里的错位」所形成的循环长度之和减循环个数，即把排列还原为恒等的交换次数。 BFS 取层；层内离散化到 $0..len-1$ 后，对每个位置沿 $t[i]$ 交换直到归位并计数。
# 时间复杂度 O(n log n)。其中 n 为二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2471.Minimum%20Number%20of%20Operations%20to%20Sort%20a%20Binary%20Tree%20by%20Level/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def minimumOperations(self, root: Optional[TreeNode]) -> int:
        def swap(arr, i, j):
            arr[i], arr[j] = arr[j], arr[i]

        def f(t):
            n = len(t)
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            m = {v: i for i, v in enumerate(sorted(t))}
            for i in range(n):
                t[i] = m[t[i]]
            ans = 0
            for i in range(n):
                while t[i] != i:
                    swap(t, i, t[i])
                    ans += 1
            return ans

        q = deque([root])
        ans = 0
        while q:
            t = []
            for _ in range(len(q)):
                # 从队首取出待扩展状态；新发现的状态从队尾加入。
                node = q.popleft()
                t.append(node.val)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            ans += f(t)
        return ans

Solution = SolutionV1



# 解法 2 · 广度优先搜索, 排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlogn)，空间 O(w)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-operations-to-sort-a-binary-tree-by-level.cpp
# Time:  O(nlogn)
# Space: O(w)

class TreeNodeV2(object):
    def __init__(self, val=0, left=None, right=None):
        pass


# bfs, sort
class SolutionV2(object):
    def minimumOperations(self, root):
        """
        :type root: Optional[TreeNodeV2]
        :rtype: int
        """
        result = 0
        q = [root]
        while q:
            new_q = []
            for node in q:
                if node.left:
                    new_q.append(node.left)
                if node.right:
                    new_q.append(node.right)
            idx = list(range(len(q)))
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            idx.sort(key=lambda x: q[x].val)
            for i in range(len(q)):
                while idx[i] != i:
                    idx[idx[i]], idx[i] = idx[i], idx[idx[i]]
                    result += 1
            q = new_q
        return result
