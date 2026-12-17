# LeetCode 894 · 所有可能的真二叉树 / All Possible Full Binary Trees · Medium
# 配套笔记  ../LT_0894_二叉树与多叉树_所有可能的真二叉树.md
# 手算样例 2（参数列表 → 参考结果）  [3] → [[0,0,0]]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #893
# https://leetcode.cn/problems/all-possible-full-binary-trees/
# 记忆化搜索、递归、递归 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0894.All%20Possible%20Full%20Binary%20Trees/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/all-possible-full-binary-trees.md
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

# 解法 1 · 记忆化搜索
# 满二叉树每个结点有 $0$ 或 $2$ 个孩子，结点数 $n≤ 20$。偶数个结点无法构成，奇数时可枚举左子结点个数。 记忆化 $dfs(n)$：根占一个，剩余 $n-1$ 分给左右。对每对左右子树的笛卡尔积挂到新根上。 $n=1$ 只有单结点。 如果 $n=1$，直接返回单个节点的列表。 如果 $n \gt 1$，我们可以枚举左子树的节点数量 $i$，那么右子树的节点数量为 $n-1-i$。对于每种情况，我们递归地构造左子树和右子树的所有可能的真二叉树。然后将左子树和右子树两两组合，得到所有可能的真二叉树。 此过程可以用记忆化搜索，避免重复计算。
# 时间复杂度 O(\frac{2^n}{√{n}})，空间复杂度 O(\frac{2^n}{√{n}})。其中 n 是节点数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0894.All%20Possible%20Full%20Binary%20Trees/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def allPossibleFBT(self, n: int) -> list[Optional[TreeNode]]:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(n: int) -> list[Optional[TreeNode]]:
            if n == 1:
                return [TreeNode()]
            ans = []
            for i in range(n - 1):
                j = n - 1 - i
                for left in dfs(i):
                    for right in dfs(j):
                        # 2. 样例 1 中的一步  left=节点(0), right=节点(0), ans=[] → ans=[节点(0)]。
                        ans.append(TreeNode(0, left, right))
            return ans

        return dfs(n)

# 解法 2 · 递归
# A full binary tree has every node with either 0 or 2 children. If we have `n` nodes, one becomes the root, and we split the remaining `n-1` nodes between the left and right subtrees. Each subtree must also be a full binary tree. We try all possible ways to distribute `n-1` nodes between left and right. For each valid split, we recursively generate all possible left subtrees and all possible right subtrees, then combine each…
# 时间: O(2 ^ n) 空间: O(n * 2 ^ n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/all-possible-full-binary-trees.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def allPossibleFBT(self, n: int) -> List[Optional[TreeNode]]:
        def backtrack(n):
            if n == 0:
                return []
            if n == 1:
                return [TreeNode(0)]

            res = []
            for l in range(n):
                r = n - 1 - l
                leftTrees, rightTrees = backtrack(l), backtrack(r)

                for t1 in leftTrees:
                    for t2 in rightTrees:
                        res.append(TreeNode(0, t1, t2))
            return res

        return backtrack(n)

# 解法 3 · 递归 (优化)
# A full binary tree with `n` nodes only exists when `n` is odd. Every full binary tree has one root plus pairs of nodes in the subtrees, so the total must be odd. This lets us prune impossible cases immediately. Additionally, we only need to try odd values for the `left` subtree size since each subtree must also form a valid full binary tree (requiring an odd count). This cuts the search space roughly in half.
# 时间: O(2 ^ n) 空间: O(n * 2 ^ n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/all-possible-full-binary-trees.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def allPossibleFBT(self, n: int) -> List[Optional[TreeNode]]:
        if n % 2 == 0:
            return []
        if n == 1:
            return [TreeNode(0)]

        res = []
        for left in range(1, n, 2):
            leftSubTree = self.allPossibleFBT(left)
            rightSubTree = self.allPossibleFBT(n - 1 - left)
            for l in leftSubTree:
                for r in rightSubTree:
                    root = TreeNode(0, l, r)
                    res.append(root)
        return res

Solution = SolutionV1
