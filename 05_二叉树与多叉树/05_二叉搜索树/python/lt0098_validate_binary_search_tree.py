# LeetCode 98 · 验证二叉搜索树 / Validate Binary Search Tree · Medium
# 配套笔记  ../LT_0098_二叉树与多叉树_验证二叉搜索树.md
# 验证整个子树范围，不能只比较直接子节点。
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → true
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #103
# https://leetcode.cn/problems/validate-binary-search-tree/
# 递归、广度优先搜索、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0098.Validate%20Binary%20Search%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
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
# 仅检查「左孩子小于根、右孩子大于根」并不充分：左子树里的最大值也必须小于根。可以给每棵子树传入允许取值的区间，也可以利用 BST 的定义——中序序列必须严格递增。 中序时记下上一个值，当前值必须更大。递归左、比较、再递归右，一遍即可发现违规。空树合法。 我们可以对二叉树进行递归中序遍历，如果遍历到的结果是严格升序的，那么这棵树就是一个二叉搜索树。 因此，我们使用一个变量 $prev$ 来保存上一个遍历到的节点，初始时 $prev = -\infty$，然后我们递归遍历左子树，如果左子树不是二叉搜索树，直接返回 $False$，否则判断当前节点的值是否大于 $prev$，如果不是，返回 $False$，否则更新 $prev$ 为当前节点的值，然后递归遍历右子树。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0098.Validate%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        def dfs(root: Optional[TreeNode]) -> bool:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return True
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            if not dfs(root.left):
                return False
            nonlocal prev
            if prev >= root.val:
                return False
            prev = root.val
            # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root.right)

        prev = -inf
        return dfs(root)

# 解法 2 · 广度优先搜索
# A tree is a valid BST only if every node lies within a valid range defined by its ancestors. Instead of using recursion, we can use a queue (BFS) to check this level by level. - Start with the root, whose valid range is `(-∞, +∞)`. - When moving to the left child, its maximum allowed value becomes the current node’s value. - When moving to the right child, its minimum allowed value becomes the current node’s value. - If any…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV2:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        if not root:
            return True

        q = deque([(root, float("-inf"), float("inf"))])

        while q:
            node, left, right = q.popleft()
            if not (left < node.val < right):
                return False
            if node.left:
                q.append((node.left, left, node.val))
            if node.right:
                q.append((node.right, node.val, right))

        return True

# 解法 3 · 枚举所有候选
# To check if a tree is a valid Binary Search Tree (BST), every node must satisfy: - All values in its left subtree are strictly less than the node’s value. - All values in its right subtree are strictly greater than the node’s value. In this brute force idea, for each node we: 1. Check all nodes in its left subtree to confirm they are `< node.val`. 2. Check all nodes in its right subtree to confirm they are `> node.val`. 3. …
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV3:
    left_check = staticmethod(lambda val, limit: val < limit)
    right_check = staticmethod(lambda val, limit: val > limit)

    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        if not root:
            return True

        if (not self.isValid(root.left, root.val, self.left_check) or
            not self.isValid(root.right, root.val, self.right_check)):
            return False

        return self.isValidBST(root.left) and self.isValidBST(root.right)

    def isValid(self, root: Optional[TreeNode], limit: int, check) -> bool:
        if not root:
            return True
        if not check(root.val, limit):
            return False
        return (self.isValid(root.left, limit, check) and
                self.isValid(root.right, limit, check))

Solution = SolutionV1
