# LeetCode 95 · 不同的二叉搜索树 II / Unique Binary Search Trees II · Medium
# 配套笔记  ../LT_0095_二叉树与多叉树_不同的二叉搜索树_II.md
# 手算样例 1（参数列表 → 参考结果）  [3] → [[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #551
# https://leetcode.cn/problems/unique-binary-search-trees-ii/
# DFS、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0095.Unique%20Binary%20Search%20Trees%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees-ii.md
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
# 以 dfs(i, v - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 要枚举 $1..n$ 能构成的全部二叉搜索树。一旦选定根 $v$，左子树只能用 $[1, v-1]$，右子树只能用 $[v+1, n]$，左右彼此独立。因此可以按区间切分：枚举根，递归生成左右所有形态，再做笛卡尔积；空区间对应一棵空树。 $n ≤ 8$，卡特兰数不大，直接搜索即可。 我们设计一个函数 $dfs(i, j)$，返回由 $[i, j]$ 组成的所有可行的二叉搜索树，那么答案就是 $dfs(1, n)$。 函数 $dfs(i, j)$ 的执行步骤如下： 1. 如果 $i > j$，那么说明此时没有数字可以构成二叉搜索树，返回由一个空节点组成的列表。
# 时间复杂度 O(n × G(n))，空间复杂度 O(n × G(n))。其中 G(n) 是卡特兰数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0095.Unique%20Binary%20Search%20Trees%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def generateTrees(self, n: int) -> list[Optional[TreeNode]]:
        def dfs(i: int, j: int) -> list[Optional[TreeNode]]:
            if i > j:
                return [None]
            ans = []
            for v in range(i, j + 1):
                left = dfs(i, v - 1)
                right = dfs(v + 1, j)
                for l in left:
                    for r in right:
                        # 样例 1 中的一步  v=3, l=节点(2), r=None → ans=[节点(2),节点(3)]。
                        ans.append(TreeNode(v, l, r))
            return ans

        return dfs(1, n)

# 解法 2 · 递归
# To generate all unique BSTs with values from `1` to `n`, we pick each value as the root and recursively generate all possible left and right subtrees. When `val` is the root, values `1` to `val-1` form the left subtree and values `val+1` to `n` form the right subtree. We combine every `leftTree` with every `rightTree` to create all unique trees with that root.
# 时间: O(\frac {4 ^ n}{√ {n}}) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees-ii.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def generateTrees(self, n: int) -> List[Optional[TreeNode]]:
        def generate(left, right):
            # 边界自测  令 left 恰好等于 right，不会进入这一分支。若改变比较符号，最小反例是什么？
            if left > right:
                return [None]

            res = []
            for val in range(left, right + 1):
                for leftTree in generate(left, val - 1):
                    for rightTree in generate(val + 1, right):
                        root = TreeNode(val, leftTree, rightTree)
                        res.append(root)
            return res

        return generate(1, n)

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution recomputes the same ranges multiple times. For example, `generate(2, 4)` might be called from different parent recursions. We can cache results for each `(left, right)` pair to avoid regenerating the same subtrees.
# 时间: O(\frac {4 ^ n}{√ {n}}) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees-ii.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def generateTrees(self, n: int) -> List[Optional[TreeNode]]:
        dp = {}

        def generate(left, right):
            # 边界自测  令 left 恰好等于 right，不会进入这一分支。若改变比较符号，最小反例是什么？
            if left > right:
                return [None]
            if (left, right) in dp:
                return dp[(left, right)]

            res = []
            for val in range(left, right + 1):
                for leftTree in generate(left, val - 1):
                    for rightTree in generate(val + 1, right):
                        root = TreeNode(val, leftTree, rightTree)
                        res.append(root)

            dp[(left, right)] = res
            return res

        return generate(1, n)

Solution = SolutionV1
