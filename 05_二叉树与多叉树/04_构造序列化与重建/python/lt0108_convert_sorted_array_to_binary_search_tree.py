# LeetCode 108 · 将有序数组转换为二叉搜索树 / Convert Sorted Array to Binary Search Tree · Easy
# 配套笔记  ../LT_0108_二叉树与多叉树_将有序数组转换为二叉搜索树.md
# 数组中点分治构造平衡 BST。
# 手算样例 1（参数列表 → 参考结果）  [[-10,-3,0,5,9]] → [0,-3,9,-10,null,5]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #83
# https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/
# 二分 + 递归、迭代 DFS、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0108.Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/convert-sorted-array-to-binary-search-tree.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/108.%20Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree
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

# 解法 1 · 二分 + 递归
# 以 dfs(l, mid - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 有序数组本身就是一棵 BST 的中序序列。若总取左端或右端为根，树会退化成链，高度为 $n$，不满足高度平衡。 $n ≤ 10^4$。 区间中点作为根时，左右两侧元素个数至多相差 $1$，子树高度自然平衡。为此在 $[l,r]$ 上取中点建根，再递归左右半段。 我们设计一个递归函数 $dfs(l, r)$，表示当前待构造的二叉搜索树的节点值都在数组 $nums$ 的下标范围 $[l, r]$ 内。该函数返回构造出的二叉搜索树的根节点。 函数 $dfs(l, r)$ 的执行流程如下： 1. 如果 $l > r$，说明当前数组为空，返回 `null`。 2. 如果 $l ≤ r$，取数组中下标为 $mid = ⌊ \frac{l + r}{2} ⌋$ 的元素作为当前二叉搜索树的根节点，其中 $⌊ x ⌋$ 表示对 $x$ 向下取整。
# 时间复杂度 O(n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0108.Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def sortedArrayToBST(self, nums: list[int]) -> Optional[TreeNode]:
        def dfs(l: int, r: int) -> Optional[TreeNode]:
            if l > r:
                return None
            mid = (l + r) >> 1
            return TreeNode(nums[mid], dfs(l, mid - 1), dfs(mid + 1, r))

        return dfs(0, len(nums) - 1)

# 解法 2 · 迭代 DFS
# The recursive approach can be converted to an iterative one using an explicit stack. We store pending work items on the stack, where each item contains a node to be filled and the array bounds it should use. This simulates the recursive call stack and processes each subtree systematically without recursion.
# 时间: O(n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/convert-sorted-array-to-binary-search-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def sortedArrayToBST(self, nums: List[int]) -> TreeNode:
        if not nums:
            return None

        root = TreeNode(0)
        stack = [(root, 0, len(nums) - 1)]

        while stack:
            node, l, r = stack.pop()
            m = (l + r) // 2
            node.val = nums[m]
            if l <= m - 1:
                node.left = TreeNode(0)
                stack.append((node.left, l, m - 1))
            if m + 1 <= r:
                node.right = TreeNode(0)
                stack.append((node.right, m + 1, r))

        return root

# 解法 3 · 逐项维护状态
# 时间 O(n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/108.%20Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree
class SolutionV3:
  def sortedArrayToBST(self, nums: list[int]) -> TreeNode | None:
    def build(l: int, r: int) -> TreeNode | None:
      # 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
      if l > r:
        return None
      m = (l + r) // 2
      return TreeNode(nums[m],
                      build(l, m - 1),
                      build(m + 1, r))

    return build(0, len(nums) - 1)

Solution = SolutionV1
