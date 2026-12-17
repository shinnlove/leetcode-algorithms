# LeetCode 2265 · 统计值等于子树平均值的节点数 / Count Nodes Equal to Average of Subtree · Medium
# 配套笔记  ../LT_2265_二叉树与多叉树_统计值等于子树平均值的节点数.md
# 手算样例 1（参数列表 → 参考结果）  [[4,8,5,0,1,null,6]] → 5
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #790
# https://leetcode.cn/problems/count-nodes-equal-to-average-of-subtree/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2265.Count%20Nodes%20Equal%20to%20Average%20of%20Subtree/README.md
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
# 统计子树平均值（向下取整）等于自身值的节点。 $n ≤ 10^3$，对每个节点再扫一遍子树会重复。一次后序遍历即可带回子树和与节点数。 $dfs$ 返回 $(s, n)$，当前节点的平均为 $⌊ s/n ⌋$，与 $root.val$ 比较后累加答案。空树返回 $(0,0)$。 我们设计一个函数 $dfs$，它的作用是计算以当前节点为根的子树的和以及节点个数。 函数 $dfs$ 的执行过程如下： - 如果当前节点为空，返回 $(0, 0)$。 - 否则，我们递归计算左右子树的和以及节点个数，分别记为 $(ls, \ln)$ 和 $(rs, rn)$。那么，以当前节点为根的子树的和 $s$ 和节点个数 $n$ 分别为 $ls + rs + root.val$ 和 $\ln + rn + 1$。如果 $s / n = root.val$，则说明当前节点满足题目要求，我们将答案 $ans$ 自增 $1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2265.Count%20Nodes%20Equal%20to%20Average%20of%20Subtree/README.md
class SolutionV1:
    def averageOfSubtree(self, root: TreeNode) -> int:
        def dfs(root) -> tuple:
            if not root:
                return 0, 0
            # 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            ls, ln = dfs(root.left)
            rs, rn = dfs(root.right)
            s = ls + rs + root.val
            n = ln + rn + 1
            nonlocal ans
            # 2. 样例 1 中的一步  ans=1, s=1, n=1 → ans=2。
            ans += int(s // n == root.val)
            return s, n

        ans = 0
        dfs(root)
        return ans

Solution = SolutionV1
