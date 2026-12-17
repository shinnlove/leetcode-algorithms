# LeetCode 1080 · 根到叶路径上的不足节点 / Insufficient Nodes in Root to Leaf Paths · Medium
# 配套笔记  ../LT_1080_二叉树与多叉树_根到叶路径上的不足节点.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14],1] → [1,2,3,4,null,null,7,8,9,null,14]
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1273
# https://leetcode.cn/problems/insufficient-nodes-in-root-to-leaf-paths/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1080.Insufficient%20Nodes%20in%20Root%20to%20Leaf%20Paths/README.md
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
# 要删掉所有根到叶路径和小于 $limit$ 的节点。从叶往上：一条路径的合法性在叶子才能判定，父节点仅当左右都删光时才失去存在意义。 $n≤ 5000$，一次后序即可。 下行时把 $limit$ 减去当前值。叶子在剩余 $limit>0$ 时删除。内部节点先处理左右孩子，若两边都空则自身也删。 返回新的子树根，可能为空。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1080.Insufficient%20Nodes%20in%20Root%20to%20Leaf%20Paths/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def sufficientSubset(
        self, root: Optional[TreeNode], limit: int
    ) -> Optional[TreeNode]:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return None
        # 2. 样例 1 中的一步  limit=0, root.val=2, root=节点(2) → limit=-2。
        limit -= root.val
        if root.left is None and root.right is None:
            return None if limit > 0 else root
        root.left = self.sufficientSubset(root.left, limit)
        root.right = self.sufficientSubset(root.right, limit)
        return None if root.left is None and root.right is None else root

Solution = SolutionV1
