# LeetCode 1457 · 二叉树中的伪回文路径 / Pseudo-Palindromic Paths in a Binary Tree · Medium
# 配套笔记  ../LT_1457_二叉树与多叉树_二叉树中的伪回文路径.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,1,3,1,null,1]] → 2
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1713
# https://leetcode.cn/problems/pseudo-palindromic-paths-in-a-binary-tree/
# DFS + 位运算、显式栈 + 位运算、深度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pseudo-palindromic-paths-in-a-binary-tree.md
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

# 解法 1 · DFS + 位运算
# 路径可重排成回文，当且仅当奇数次字符至多一个。节点值在 $1$～ $9$， $n≤ 10^5$，用 $10$ 位掩码的异或记录奇偶。 走到叶子时若 $mask$ 至多一位为 $1$（即 $mask\&(mask-1)=0$）则计一条。DFS 下传掩码，左右子树方案相加。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def pseudoPalindromicPaths(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode], mask: int):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            # 2. 样例 1 中的一步  mask=0, root.val=2, root=节点(2) → mask=4。
            mask ^= 1 << root.val
            if root.left is None and root.right is None:
                return int((mask & (mask - 1)) == 0)
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root.left, mask) + dfs(root.right, mask)

        return dfs(root, 0)

# 解法 2 · 显式栈 + 位运算
# 一条从根到叶子的路径能重排成回文，当且仅当奇数次出现的数字至多一个。结点值只在 $1$ 到 $9$， $n$ 可以到 $10^5$，用一个 $10$ 位掩码的异或记下每个数字出现次数的奇偶。 走到叶子时检查掩码，再把左右子树的方案数相加，递归就能数完。搜索先进入左孩子，一条左链的长度可以到 $n$，调用栈会在叶子判定之前溢出。掩码只依赖从根到当前结点的路径，左右孩子互不影响。 因此把结点和到达它之前的掩码放进显式栈。弹出后把当前值异或进掩码；叶子上若 $mask \& (mask-1) = 0$ 就计一条，否则先压右孩子再压左孩子，都带上更新后的掩码。 每个结点入栈一次，叶子上的计数之和就是伪回文路径的条数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def pseudoPalindromicPaths(self, root: Optional[TreeNode]) -> int:
        ans = 0
        stk = [(root, 0)]
        while stk:
            node, mask = stk.pop()
            # 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            mask ^= 1 << node.val
            if node.left is None and node.right is None:
                ans += (mask & (mask - 1)) == 0
            else:
                stk.append((node.right, mask))
                stk.append((node.left, mask))
        return ans

# 解法 3 · 深度优先搜索
# 以 dfs(cur) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# A path can form a palindrome if at most one digit has an odd count (that digit would go in the middle). As we traverse from root to leaf, we track the count of each digit and maintain a running count of how many digits have odd frequency. At each leaf, we check if the odd count is at most `1`.
# 时间: O(n) 空间: O(h) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pseudo-palindromic-paths-in-a-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def pseudoPalindromicPaths(self, root: Optional[TreeNode]) -> int:
        count = defaultdict(int)
        odd = 0

        def dfs(cur):
            nonlocal odd
            if not cur:
                return 0

            count[cur.val] += 1
            odd_change = 1 if count[cur.val] % 2 == 1 else -1
            odd += odd_change

            if not cur.left and not cur.right:
                res = 1 if odd <= 1 else 0
            else:
                res = dfs(cur.left) + dfs(cur.right)

            odd -= odd_change
            count[cur.val] -= 1
            return res

        return dfs(root)

Solution = SolutionV1
