# LeetCode 543 · 二叉树的直径 / Diameter of Binary Tree · Easy
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #94
# https://leetcode.cn/problems/diameter-of-binary-tree/
# 枚举 + DFS、枚举所有候选、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0543.Diameter%20of%20Binary%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-diameter.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/543.%20Diameter%20of%20Binary%20Tree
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

# 解法 1 · 枚举 + DFS
# 直径是任意两点路径的最长边数。枚举所有点对再求路径不现实。任一直径必经过某节点，等于该节点左右子树高度之和。 DFS 返回子树高度，并在回溯时用 $l+r$ 更新全局答案，同时向父节点返回 $1+max(l,r)$。每个节点只访问一次，高度与直径一起算出。 我们可以枚举二叉树的每个节点，以该节点为根节点，计算其左右子树的最大深度 $l$ 和 $r$，则该节点的直径为 $l + r$。取所有节点的直径的最大值即为二叉树的直径。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0543.Diameter%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]) -> int:
            if root is None:
                return 0
            l, r = dfs(root.left), dfs(root.right)
            nonlocal ans
            ans = max(ans, l + r)
            return 1 + max(l, r)

        ans = 0
        dfs(root)
        return ans

# 解法 2 · 枚举所有候选
# For any node in a tree, the longest path that goes through it is: - height of left subtree + height of right subtree So to find the tree’s diameter, we check this value for every node. We also compare it with the best diameter found in the left and right subtrees.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-diameter.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV2:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0

        leftHeight = self.maxHeight(root.left)
        rightHeight = self.maxHeight(root.right)
        diameter = leftHeight + rightHeight
        sub = max(self.diameterOfBinaryTree(root.left),
                  self.diameterOfBinaryTree(root.right))
        return max(diameter, sub)


    def maxHeight(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0

        return 1 + max(self.maxHeight(root.left), self.maxHeight(root.right))

# 解法 3 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/543.%20Diameter%20of%20Binary%20Tree
class SolutionV3:
  def diameterOfBinaryTree(self, root: TreeNode | None) -> int:
    ans = 0

    def maxDepth(root: TreeNode | None) -> int:
      nonlocal ans
      if not root:
        return 0

      l = maxDepth(root.left)
      r = maxDepth(root.right)
      ans = max(ans, l + r)
      return 1 + max(l, r)

    maxDepth(root)
    return ans

Solution = SolutionV1
