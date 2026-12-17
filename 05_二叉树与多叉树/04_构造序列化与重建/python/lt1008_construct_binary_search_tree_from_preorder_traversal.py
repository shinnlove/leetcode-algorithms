# LeetCode 1008 · 前序遍历构造二叉搜索树 / Construct Binary Search Tree from Preorder Traversal · Medium
# 配套笔记  ../LT_1008_二叉树与多叉树_前序遍历构造二叉搜索树.md
# 手算样例 1（参数列表 → 参考结果）  [[8,5,1,7,10,12]] → [8,5,10,1,7,null,12]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #515
# https://leetcode.cn/problems/construct-binary-search-tree-from-preorder-traversal/
# DFS + 二分查找、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1008.Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1008.%20Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal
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

# 解法 1 · DFS + 二分查找
# 先序首元素为根，其后线性扫描找到第一个更大的值即可划分左右子树， $n≤ 100$ 时 $O(n^2)$ 可过，但每次划分都重复走过多段。 先序在 BST 上的片段仍保持「左子树键均小于根、右子树键均大于根」，且左段之后的元素单调地大于根，因此第一个大于根的下标可以用二分找到。 递归 $dfs(i,j)$ 以 $preorder[i]$ 为根，二分得到右子树起点后再构造两侧，总时间 $O(n log n)$。 我们设计一个函数 $dfs(i, j)$，表示构造出从 $preorder[i]$ 到 $preorder[j]$ 这些节点构成的二叉搜索树。那么答案就是 $dfs(0, n - 1)$。 在 $dfs(i, j)$ 中，我们首先构造根节点，即 $preorder[i]$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 preorder 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1008.Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal/README.md
class SolutionV1:
    def bstFromPreorder(self, preorder: list[int]) -> Optional[TreeNode]:
        def dfs(i: int, j: int) -> Optional[TreeNode]:
            if i > j:
                return None
            # 1. 样例 1 中的一步  preorder[0]=8, i=0 → root=节点(8)。
            root = TreeNode(preorder[i])
            l, r = i + 1, j + 1
            while l < r:
                mid = (l + r) >> 1
                if preorder[mid] > preorder[i]:
                    r = mid
                else:
                    l = mid + 1
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root.left = dfs(i + 1, l - 1)
            root.right = dfs(l, j)
            return root

        return dfs(0, len(preorder) - 1)

# 解法 2 · 栈
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1008.%20Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal
class SolutionV2:
  def bstFromPreorder(self, preorder: list[int]) -> TreeNode | None:
    root = TreeNode(preorder[0])
    stack = [root]

    for i in range(1, len(preorder)):
      parent = stack[-1]
      child = TreeNode(preorder[i])
      # Adjust the parent.
      while stack and stack[-1].val < child.val:
        parent = stack.pop()
      # Create parent-child link according to BST property.
      if parent.val > child.val:
        parent.left = child
      else:
        parent.right = child
      stack.append(child)

    return root

Solution = SolutionV1



# 解法 3 · 省去二分定位的实现
# 与首解相比，省去二分定位。 完整实现位于本题的 Python 文件。返回处 `return bstFromPreorderHelper(preorder, float("-inf"), float("inf"), [0])` 给出了这一版最终取值的位置。
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-binary-search-tree-from-preorder-traversal.cpp
# Time:  O(n)
# Space: O(h)

# Definition for a binary tree node.
class TreeNodeV3(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None


class SolutionV3(object):
    def bstFromPreorder(self, preorder):
        """
        :type preorder: List[int]
        :rtype: TreeNodeV3
        """
        def bstFromPreorderHelper(preorder, left, right, index):
            if index[0] == len(preorder) or \
               preorder[index[0]] < left or \
               preorder[index[0]] > right:
                return None

            root = TreeNodeV3(preorder[index[0]])
            index[0] += 1
            root.left = bstFromPreorderHelper(preorder, left, root.val, index)
            root.right = bstFromPreorderHelper(preorder, root.val, right, index)
            return root
        
        return bstFromPreorderHelper(preorder, float("-inf"), float("inf"), [0])
