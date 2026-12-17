# LeetCode 938 · 二叉搜索树的范围和 / Range Sum of BST · Easy
# 配套笔记  ../LT_0938_二叉树与多叉树_二叉搜索树的范围和.md
# 范围外子树可剪枝。
# 手算样例 1（参数列表 → 参考结果）  [[10,5,15,3,7,null,18],7,15] → 32
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #462
# https://leetcode.cn/problems/range-sum-of-bst/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0938.Range%20Sum%20of%20BST/README.md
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

# 解法 1 · DFS
# 求 BST 中落在 $[low,high]$ 的结点值和。中序遍历整棵树可行，但可用有序性剪枝：当前值已 $≤ low$ 则左子树不必看，已 $≥ high$ 则右子树不必看。递归累加落在区间内的结点。 我们设计一个函数 $dfs(root)$，表示求以 $root$ 为根的子树中，值位于范围 $[low, high]$ 之间的所有结点的值的和。那么答案就是 $dfs(root)$。 函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，返回 $0$。 - 如果 $root$ 的值 $x$ 在范围 $[low, high]$ 之间，那么函数 $dfs(root)$ 的初始答案就是 $x$，否则为 $0$。 - 如果 $x > low$，说明 $root$ 的左子树中可能有值在范围 $[low, high]$ 之间的结点，所以我们需要递归调用 $dfs(root.left)$，并将结果加到答案上。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的结点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0938.Range%20Sum%20of%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def rangeSumBST(self, root: Optional[TreeNode], low: int, high: int) -> int:
        def dfs(root: Optional[TreeNode]) -> int:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            x = root.val
            # 2. 样例 1 中的一步  low=7, x=10, high=15 → ans=10。
            ans = x if low <= x <= high else 0
            if x > low:
                # 3. 本轮对 ans 的贡献是 dfs(root.left)。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += dfs(root.left)
            if x < high:
                # 4. 本轮对 ans 的贡献是 dfs(root.right)。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += dfs(root.right)
            return ans

        return dfs(root)

Solution = SolutionV1



# 解法 2 · 深度优先搜索 (优化)
# We can leverage the BST property to prune unnecessary branches. If the current node's value is greater than `high`, all values in the right subtree are also too large, so we only need to search left. Similarly, if the current value is less than `low`, we only search right. This eliminates entire subtrees that cannot contribute to the sum.
# 时间: O(n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-of-bst.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def rangeSumBST(self, root: Optional[TreeNode], low: int, high: int) -> int:
        if not root:
            return 0

        if root.val > high:
            return self.rangeSumBST(root.left, low, high)
        if root.val < low:
            return self.rangeSumBST(root.right, low, high)

        return (
            root.val +
            self.rangeSumBST(root.left, low, high) +
            self.rangeSumBST(root.right, low, high)
        )

# 解法 3 · 迭代 深度优先搜索
# The recursive solution can be converted to an iterative one using an explicit stack. We maintain the same pruning logic: only push children onto the stack if they might contain values in range. This avoids function call overhead while preserving the efficiency of the optimal approach.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-of-bst.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def rangeSumBST(self, root: Optional[TreeNode], low: int, high: int) -> int:
        stack = [root]
        res = 0

        while stack:
            node = stack.pop()
            if not node:
                continue

            if low <= node.val <= high:
                # 本轮对 res 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                res += node.val
            if node.val > low:
                stack.append(node.left)
            if node.val < high:
                stack.append(node.right)

        return res
