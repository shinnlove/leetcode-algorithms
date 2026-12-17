# LeetCode 919 · 完全二叉树插入器 / Complete Binary Tree Inserter · Medium
# 配套笔记  ../LT_0919_数据结构设计_完全二叉树插入器.md
# 手算样例 1（参数列表 → 参考结果）  [["CBTInserter","insert","insert","get_root"],[[[1,2]],[3],[4],[]]] → [null,1,2,[1,2,3,4]]
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1283
# https://leetcode.cn/problems/complete-binary-tree-inserter/
# BFS、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0919.Complete%20Binary%20Tree%20Inserter/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/919.%20Complete%20Binary%20Tree%20Inserter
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
# 完全二叉树插入总是填最左空位。每次从根层序寻找空位，插入次数较多时会重复遍历已满的节点。层序把节点存进数组后，下标满足堆性质：新节点的父节点在 $(sz-1)//2$，插入与取根均为常数时间。
# 时间复杂度方面，初始化时需要 O(n) 的时间，插入节点和获取根节点的时间复杂度均为 O(1)。空间复杂度为 O(n)。其中 n 为树中节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0919.Complete%20Binary%20Tree%20Inserter/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class CBTInserterV1:

    def __init__(self, root: Optional[TreeNode]):
        self.tree = []
        q = deque([root])
        while q:
            for _ in range(len(q)):
                node = q.popleft()
                self.tree.append(node)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

    def insert(self, val: int) -> int:
        p = self.tree[(len(self.tree) - 1) // 2]
        node = TreeNode(val)
        self.tree.append(node)
        if p.left is None:
            p.left = node
        else:
            p.right = node
        return p.val

    def get_root(self) -> Optional[TreeNode]:
        return self.tree[0]


# Your CBTInserterV1 object will be instantiated and called as such:
# obj = CBTInserterV1(root)
# param_1 = obj.insert(val)
# param_2 = obj.get_root()

# 解法 2 · 逐项维护状态
# 时间 Constructor: O(n) insert(v: int) get_root(): O(1)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/919.%20Complete%20Binary%20Tree%20Inserter
class CBTInserterV2:
  def __init__(self, root: TreeNode | None):
    self.tree = [root]
    for node in self.tree:
      if node.left:
        self.tree.append(node.left)
      if node.right:
        self.tree.append(node.right)

  def insert(self, v: int) -> int:
    n = len(self.tree)
    self.tree.append(TreeNode(v))
    parent = self.tree[(n - 1) // 2]
    if n % 2 == 1:
      parent.left = self.tree[-1]
    else:
      parent.right = self.tree[-1]
    return parent.val

  def get_root(self) -> TreeNode | None:
    return self.tree[0]

CBTInserter = CBTInserterV1
