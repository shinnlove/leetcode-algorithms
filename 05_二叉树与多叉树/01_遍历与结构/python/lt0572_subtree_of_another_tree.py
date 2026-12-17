# LeetCode 572 · 另一棵树的子树 / Subtree of Another Tree · Easy
# 配套笔记  ../LT_0572_二叉树与多叉树_另一棵树的子树.md
# 在每个候选根做同树判断。
# 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2],[4,1,2]] → true
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #316
# https://leetcode.cn/problems/subtree-of-another-tree/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0572.Subtree%20of%20Another%20Tree/README.md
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
# 判断 $subRoot$ 是否等于 $root$ 的某一棵子树。对每个节点做一次树相等比较，最坏 $O(mn)$，在本题规模下可接受。 $same$ 同时走两棵树比较结构与值。外层 DFS 在每个节点调用 $same$，命中即返回真。先比根再比左右，短路失败分支。 我们定义一个辅助函数 $same(p, q)$，用于判断以 $p$ 为根节点的树和以 $q$ 为根节点的树是否相等。如果两棵树的根节点的值相等，并且它们的左子树和右子树也分别相等，那么这两棵树是相等的。 在 $isSubtree(root, subRoot)$ 函数中，我们首先判断 $root$ 是否为空，如果为空，则返回 $false$。否则，我们判断 $root$ 和 $subRoot$ 是否相等，如果相等，则返回 $true$。否则，我们递归地判断 $root$ 的左子树和右子树是否包含 $subRoot$。
# 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别是树 root 和树 subRoot 的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0572.Subtree%20of%20Another%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        def same(p: Optional[TreeNode], q: Optional[TreeNode]) -> bool:
            # 1. 处理 p 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if p is None or q is None:
                return p is q
            return p.val == q.val and same(p.left, q.left) and same(p.right, q.right)

        # 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return False
        return (
            same(root, subRoot)
            or self.isSubtree(root.left, subRoot)
            or self.isSubtree(root.right, subRoot)
        )

Solution = SolutionV1



# 解法 2 · Serialization And Pattern Matching
# Instead of comparing trees directly, we can first turn each tree into a string and then just check whether one string is contained in the other. 1. Serialize both `root` and `subRoot` into strings using the same traversal (for example, preorder). 2. While serializing, we must include markers for `null` children (like `#`) and separators (like `$`) so different shapes don't accidentally look the same in the string. 3.
# 时间: O(m + n) 空间: O(m + n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subtree-of-a-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV2:
    def serialize(self, root: Optional[TreeNode]) -> str:
        res = []

        def dfs(node):
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                res.append("$#")
                return

            res.append("$")
            res.append(str(node.val))
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left)
            dfs(node.right)

        dfs(root)
        return "".join(res)

    def z_function(self, s: str) -> list:
        z = [0] * len(s)
        l, r, n = 0, 0, len(s)
        for i in range(1, n):
            if i <= r:
                z[i] = min(r - i + 1, z[i - l])
            while i + z[i] < n and s[z[i]] == s[i + z[i]]:
                z[i] += 1
            if i + z[i] - 1 > r:
                l, r = i, i + z[i] - 1
        return z

    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        serialized_root = self.serialize(root)
        serialized_subRoot = self.serialize(subRoot)
        combined = serialized_subRoot + "|" + serialized_root

        z_values = self.z_function(combined)
        sub_len = len(serialized_subRoot)

        for i in range(sub_len + 1, len(combined)):
            if z_values[i] == sub_len:
                return True
        return False
