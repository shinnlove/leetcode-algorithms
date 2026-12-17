# LeetCode 2471 · 逐层排序二叉树所需的最少操作数目 / Minimum Number of Operations to Sort a Binary Tree by Level · Medium
# 配套笔记  ../LT_2471_二叉树与多叉树_逐层排序二叉树所需的最少操作数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,3,7,6,8,5,null,null,null,null,9,null,10]] → 3
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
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
            m = {v: i for i, v in enumerate(sorted(t))}
            for i in range(n):
                t[i] = m[t[i]]
            ans = 0
            for i in range(n):
                while t[i] != i:
                    swap(t, i, t[i])
                    # 1. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
            return ans

        # 2. 样例 1 中的一步  root=节点(1) → q=[节点(1)]。
        q = deque([root])
        ans = 0
        while q:
            t = []
            # 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                t.append(node.val)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            # 4. 本轮对 ans 的贡献是 f(t)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f(t)
        return ans

Solution = SolutionV1



# 解法 2 · 广度优先搜索, 排序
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
            idx.sort(key=lambda x: q[x].val)
            for i in range(len(q)):
                while idx[i] != i:
                    idx[idx[i]], idx[i] = idx[i], idx[idx[i]]
                    result += 1
            q = new_q
        return result
