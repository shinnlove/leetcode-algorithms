# LeetCode 111 · 二叉树的最小深度 / Minimum Depth of Binary Tree · Easy
# 配套笔记  ../LT_0111_二叉树与多叉树_二叉树的最小深度.md
# 最小深度不能把不存在的子树当作零高度候选。
# 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → 2
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #414
# https://leetcode.cn/problems/minimum-depth-of-binary-tree/
# 递归、BFS、自顶向下 深度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/111.%20Minimum%20Depth%20of%20Binary%20Tree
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
# 最小深度是根到最近叶子的节点数。注意「只有一侧孩子」的节点不是叶子，必须继续走向仅有的那一侧，否则会把缺失的孩子当成深度 $0$。 $n ≤ 10^5$。 递归时：空树为 $0$；缺左则 $1$ 加上右子树最小深度；缺右同理；两侧都在则取较小者加 $1$。 递归的终止条件是当前节点为空，此时返回 $0$；如果当前节点左右子树有一个为空，返回不为空的子树的最小深度加 $1$；如果当前节点左右子树都不为空，返回左右子树最小深度的较小值加 $1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def minDepth(self, root: Optional[TreeNode]) -> int:
        # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return 0
        if root.left is None:
            return 1 + self.minDepth(root.right)
        if root.right is None:
            return 1 + self.minDepth(root.left)
        return 1 + min(self.minDepth(root.left), self.minDepth(root.right))

# 解法 2 · BFS
# 方法一可能先走完整棵深树才遇到最近叶子。最小深度对应最短路径，BFS 按层扩张，第一次到达叶子即可停止，偏斜树时常数更好。 使用队列实现广度优先搜索，初始时将根节点加入队列。每次从队列中取出一个节点，如果该节点是叶子节点，则直接返回当前深度；如果该节点不是叶子节点，则将该节点的所有非空子节点加入队列。继续搜索下一层节点，直到找到叶子节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def minDepth(self, root: Optional[TreeNode]) -> int:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return 0
        q = deque([root])
        ans = 0
        while 1:
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
            for _ in range(len(q)):
                node = q.popleft()
                if node.left is None and node.right is None:
                    return ans
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

# 解法 3 · 自顶向下 深度优先搜索
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/111.%20Minimum%20Depth%20of%20Binary%20Tree
class SolutionV3:
  def minDepth(self, root: TreeNode | None) -> int:
    if not root:
      return 0

    q = collections.deque([root])

    step = 1
    while q:
      for _ in range(len(q)):
        node = q.popleft()
        if not node.left and not node.right:
          return step
        if node.left:
          q.append(node.left)
        if node.right:
          q.append(node.right)
      step += 1

Solution = SolutionV1
