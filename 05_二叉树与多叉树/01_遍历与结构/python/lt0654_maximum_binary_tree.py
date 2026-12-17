# LeetCode 654 · 最大二叉树 / Maximum Binary Tree · Medium
# 配套笔记  ../LT_0654_二叉树与多叉树_最大二叉树.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,1,6,0,5]] → [6,3,5,null,2,0,null,null,1]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1387
# https://leetcode.cn/problems/maximum-binary-tree/
# 递归、线段树、单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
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

# 解法 1 · 递归
# 根是区间最大值，左右递归同一规则。每次线性找最大值，最坏 $O(n^2)$，但 $n≤ 10^3$ 可通过。 对当前数组取 `max` 与下标，切开左右再递归即可对应定义。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def constructMaximumBinaryTree(self, nums: list[int]) -> Optional[TreeNode]:
        def dfs(nums):
            if not nums:
                return None
            # 1. 样例 1 中的一步  nums=[3,2,1,6,0,5] → val=6。
            val = max(nums)
            i = nums.index(val)
            root = TreeNode(val)
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root.left = dfs(nums[:i])
            root.right = dfs(nums[i + 1 :])
            return root

        return dfs(nums)

# 解法 2 · 线段树
# 方法一每次找最大值是线性。线段树把区间最大查询降到 $O(log n)$，再按下标切开递归，总时间 $O(n log n)$。
# 最多需要查询 n 次，因此，总的时间复杂度为 O(n log n)，空间复杂度 O(n)，其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def constructMaximumBinaryTree(self, nums: list[int]) -> Optional[TreeNode]:
        def dfs(l, r):
            if l > r:
                return None
            val = tree.query(1, l, r)
            root = TreeNode(val)
            # 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root.left = dfs(l, d[val] - 1)
            root.right = dfs(d[val] + 1, r)
            return root

        d = {v: i for i, v in enumerate(nums, 1)}
        tree = SegmentTreeV2(nums)
        return dfs(1, len(nums))


class NodeV2:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTreeV2:
    def __init__(self, nums):
        self.nums = nums
        n = len(nums)
        self.tr = [NodeV2() for _ in range(n << 2)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l, self.tr[u].r = l, r
        if l == r:
            self.tr[u].v = self.nums[l - 1]
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)
        self.pushup(u)

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            # 2. v 是滚动维护的历史最大值。新候选 self.query(u << 1, l, r) 不能改进时保留原值。
            v = max(v, self.query(u << 1, l, r))
        if r > mid:
            # 3. v 是滚动维护的历史最大值。新候选 self.query(u << 1 | 1, l, r) 不能改进时保留原值。
            v = max(v, self.query(u << 1 | 1, l, r))
        return v

    def pushup(self, u):
        self.tr[u].v = max(self.tr[u << 1].v, self.tr[u << 1 | 1].v)

# 解法 3 · 单调栈
# 线段树仍要建树。从左到右扫，单调递减栈维护「左侧最近更大元」：弹出的最后节点成为当前左孩子，栈顶则把当前收为右孩子。一次入出栈即建完。
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0654.Maximum%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def constructMaximumBinaryTree(self, nums: list[int]) -> Optional[TreeNode]:
        stk = []
        for v in nums:
            node = TreeNode(v)
            last = None
            while stk and stk[-1].val < v:
                last = stk.pop()
            node.left = last
            if stk:
                stk[-1].right = node
            stk.append(node)
        return stk[0]

Solution = SolutionV1
