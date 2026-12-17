# LeetCode 2415 · 反转二叉树的奇数层 / Reverse Odd Levels of Binary Tree · Medium
# 配套笔记  ../LT_2415_二叉树与多叉树_反转二叉树的奇数层.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,5,8,13,21,34]] → [2,5,3,8,13,21,34]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1897
# https://leetcode.cn/problems/reverse-odd-levels-of-binary-tree/
# BFS、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2415.Reverse%20Odd%20Levels%20of%20Binary%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2415.%20Reverse%20Odd%20Levels%20of%20Binary%20Tree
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
# 完美二叉树层内节点连续，反转奇数层只需交换该层从两端向中间的节点值。层序遍历自然按层给出节点序列，不必改指针。 用队列 BFS：层号为奇数时在队列两端交换 $val$，再把下一层子女入队。时间与节点数线性。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2415.Reverse%20Odd%20Levels%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def reverseOddLevels(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        # 1. 样例 1 中的一步  root=节点(2) → q=[节点(2)]。
        q = deque([root])
        i = 0
        while q:
            if i & 1:
                l, r = 0, len(q) - 1
                while l < r:
                    q[l].val, q[r].val = q[r].val, q[l].val
                    l, r = l + 1, r - 1
            # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                if node.left:
                    q.append(node.left)
                    q.append(node.right)
            i += 1
        return root

# 解法 2 · DFS
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2415.%20Reverse%20Odd%20Levels%20of%20Binary%20Tree
class SolutionV2:
  def reverseOddLevels(self, root: TreeNode | None) -> TreeNode | None:
    def dfs(left: TreeNode | None, right: TreeNode | None, isOddLevel: bool) -> None:
      if not left:
        return
      if isOddLevel:
        left.val, right.val = right.val, left.val
      dfs(left.left, right.right, not isOddLevel)
      dfs(left.right, right.left, not isOddLevel)

    # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
    dfs(root.left, root.right, True)
    return root

Solution = SolutionV1



# 解法 3 · 广度优先搜索
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/reverse-odd-levels-of-binary-tree.cpp
# Time:  O(n)
# Space: O(n)

# Definition for a binary tree node.
class TreeNodeV3(object):
    def __init__(self, val=0, left=None, right=None):
        pass


# bfs
class SolutionV3(object):
    def reverseOddLevels(self, root):
        """
        :type root: Optional[TreeNodeV3]
        :rtype: Optional[TreeNodeV3]
        """
        q = [root]
        parity = 0
        while q:
            if parity:
                left, right = 0, len(q)-1
                # 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while left < right:
                    q[left].val, q[right].val = q[right].val, q[left].val
                    left += 1
                    right -= 1
            if not q[0].left:
                break
            new_q = []
            for node in q:
                new_q.append(node.left)
                new_q.append(node.right)
            q = new_q       
            parity ^= 1
        return root
