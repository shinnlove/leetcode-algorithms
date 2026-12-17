# LeetCode 114 · 二叉树展开为链表 / Flatten Binary Tree to Linked List · Medium
# 配套笔记  ../LT_0114_二叉树与多叉树_二叉树展开为链表.md
# 前序次序重连为右链，原 left 要清空。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,5,3,4,null,6]] → [1,null,2,null,3,null,4,null,5,null,6]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #143
# https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/
# 寻找前驱节点、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0114.Flatten%20Binary%20Tree%20to%20Linked%20List/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/114.%20Flatten%20Binary%20Tree%20to%20Linked%20List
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

# 解法 1 · 寻找前驱节点
# 先序展开可以用递归或栈先建出新链，但进阶要求 $O(1)$ 额外空间且原地修改。 $n ≤ 2000$。 先序中，左子树走完后的下一个节点就是原右子树的根。左子树最右节点恰是这段的前驱：把它的右指针接到原右子树，再把左子树整体接到当前右指针上并清空左指针。沿右链继续，无需递归栈。 先序遍历的访问顺序是“根、左子树、右子树”，左子树最后一个节点访问完后，接着会访问根节点的右子树节点。 因此，对于当前节点，如果其左子节点不为空，我们找到左子树的最右节点，作为前驱节点，然后将当前节点的右子节点赋给前驱节点的右子节点。然后将当前节点的左子节点赋给当前节点的右子节点，并将当前节点的左子节点置为空。然后将当前节点的右子节点作为下一个节点，继续处理，直至所有节点处理完毕。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是树中节点的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0114.Flatten%20Binary%20Tree%20to%20Linked%20List/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def flatten(self, root: Optional[TreeNode]) -> None:
        """
        Do not return anything, modify root in-place instead.
        """
        while root:
            if root.left:
                # 样例 1 中的一步  root.left=节点(2), root=节点(1) → pre=节点(2)。
                pre = root.left
                while pre.right:
                    pre = pre.right
                pre.right = root.right
                root.right = root.left
                root.left = None
            root = root.right

# 解法 2 · 递归
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/114.%20Flatten%20Binary%20Tree%20to%20Linked%20List
class SolutionV2:
  def flatten(self, root: TreeNode | None) -> None:
    if not root:
      return

    stack = [root]

    while stack:
      root = stack.pop()
      if root.right:
        stack.append(root.right)
      if root.left:
        stack.append(root.left)
      if stack:
        root.right = stack[-1]
      root.left = None

Solution = SolutionV1



# 解法 3 · Morris-like
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/114.%20Flatten%20Binary%20Tree%20to%20Linked%20List
class SolutionV3:
  def flatten(self, root: TreeNode | None) -> None:
    if not root:
      return

    self.flatten(root.left)
    self.flatten(root.right)

    left = root.left  # flattened left
    right = root.right  # flattened right

    root.left = None
    root.right = left

    # Connect the original right subtree to the end of the new right subtree.
    rightmost = root
    while rightmost.right:
      rightmost = rightmost.right
    rightmost.right = right
