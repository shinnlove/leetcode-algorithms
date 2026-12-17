# LeetCode 236 · 二叉树的最近公共祖先 / Lowest Common Ancestor of a Binary Tree · Medium
# 配套笔记  ../LT_0236_二叉树与多叉树_二叉树的最近公共祖先.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,1] → 3
# 自测  允许节点成为它自己的祖先。如果一个目标位于另一个目标的子树中，答案就是较高的那个。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #39
# https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/
# 后序汇总左右子树的命中节点、建立父指针并比较祖先链、保存根到两个目标的路径
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0236.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree.md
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

# 解法 1 · 后序汇总左右子树的命中节点
# 普通二叉树没有有序性，不能按值决定方向。LCA 是同时覆盖 $p$ 与 $q$ 的最深结点。 后序递归：子树中找到目标则上送该结点；左右都非空则当前根为 LCA，否则上送非空一侧。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0236.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV1:
    def lowestCommonAncestor(
        self, root: "TreeNode", p: "TreeNode", q: "TreeNode"
    ) -> "TreeNode":
        if root in (None, p, q):
            return root
        # 样例 1 中的一步  root.left=节点(5), root=节点(3), p=节点(5) → left=节点(5)。
        left = self.lowestCommonAncestor(root.left, p, q)
        right = self.lowestCommonAncestor(root.right, p, q)
        return root if left and right else (left or right)

# 解法 2 · 建立父指针并比较祖先链
# Instead of recursion, we can use BFS to build a parent pointer map for each node. Once we have parent pointers, we trace the path from `p` to the root and store all ancestors. Then we trace from `q` upward until we hit a node that's already in `p`'s ancestor set. That node is the LCA.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None

class SolutionV2:
    def lowestCommonAncestor(
        self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode'
    ) -> 'TreeNode':
        parent = {root: None}
        queue = deque([root])
        while p not in parent or q not in parent:
            node = queue.popleft()
            if node.left:
                parent[node.left] = node
                queue.append(node.left)
            if node.right:
                parent[node.right] = node
                queue.append(node.right)

        ancestors = set()
        while p:
            ancestors.add(p)
            p = parent[p]

        while q not in ancestors:
            q = parent[q]

        return q

# 解法 3 · 保存根到两个目标的路径
# 以 dfs(node) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The lowest common ancestor (LCA) is the deepest node that has both `p` and `q` as descendants. We traverse the tree and track whether each subtree contains `p`, `q`, or both. The first node where we find both targets in its subtree (including itself) is the LCA. Once found, we can stop searching.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None

class SolutionV3:
    def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':
        lca = None

        def dfs(node):
            nonlocal lca
            if not node:
                return [False, False]
            if lca:
                return [False, False]

            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            left = dfs(node.left)
            right = dfs(node.right)
            res = [left[0] or right[0] or (node == p), left[1] or right[1] or (node == q)]
            if res[0] and res[1] and not lca:
                lca = node

            return res

        dfs(root)
        return lca

Solution = SolutionV1
