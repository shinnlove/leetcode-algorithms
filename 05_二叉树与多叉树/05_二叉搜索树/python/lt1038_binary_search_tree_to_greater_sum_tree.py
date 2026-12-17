# LeetCode 1038 · 从二叉搜索树到更大和树 / Binary Search Tree to Greater Sum Tree · Medium
# 配套笔记  ../LT_1038_二叉树与多叉树_从二叉搜索树到更大和树.md
# 手算样例 2（参数列表 → 参考结果）  [[0,null,1]] → [1,null,1]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1092
# https://leetcode.cn/problems/binary-search-tree-to-greater-sum-tree/
# 递归、Morris 遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1038.Binary%20Search%20Tree%20to%20Greater%20Sum%20Tree/README.md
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
# 每个节点应换成不小于它的所有键之和。BST 的反序中序（右、根、左）恰按键从大到小访问，沿途累加即可就地改写。 $n≤ 100$，递归深度可接受。 先递归右子树，把当前值加入总和 $s$ 并写回，再递归左子树。 一遍遍历完成转换。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1038.Binary%20Search%20Tree%20to%20Greater%20Sum%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def bstToGst(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def dfs(root: Optional[TreeNode]):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right)
            nonlocal s
            # 3. 本轮对 s 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
            s += root.val
            root.val = s
            dfs(root.left)

        s = 0
        dfs(root)
        return root

# 解法 2 · Morris 遍历
# 递归栈随树高增长，进阶希望额外空间 $O(1)$。Morris 遍历用空的右子树最左指针暂存后继，可在不使用栈的情况下完成同一「右根左」顺序。 当前节点无右子则结算并走向左；有右子则找到后继：尚未穿线则先穿到自己再向右，已穿线则结算、拆线并走向左。累加规则与方法一相同。
# Morris 遍历无需使用栈，时间复杂度 O(n)，空间复杂度为 O(1)。核心思想是：
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1038.Binary%20Search%20Tree%20to%20Greater%20Sum%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def bstToGst(self, root: TreeNode) -> TreeNode:
        s = 0
        node = root
        while root:
            if root.right is None:
                # 本轮对 s 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                s += root.val
                root.val = s
                root = root.left
            else:
                next = root.right
                while next.left and next.left != root:
                    next = next.left
                if next.left is None:
                    next.left = root
                    root = root.right
                else:
                    s += root.val
                    root.val = s
                    next.left = None
                    root = root.left
        return node

Solution = SolutionV1
