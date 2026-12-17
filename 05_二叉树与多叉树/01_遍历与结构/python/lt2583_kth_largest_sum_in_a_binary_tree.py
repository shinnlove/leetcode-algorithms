# LeetCode 2583 · 二叉树中的第 K 大层和 / Kth Largest Sum in a Binary Tree · Medium
# 配套笔记  ../LT_2583_二叉树与多叉树_二叉树中的第_K_大层和.md
# 手算样例 1（参数列表 → 参考结果）  [[5,8,9,2,1,3,7,4,6],2] → 13
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1189
# https://leetcode.cn/problems/kth-largest-sum-in-a-binary-tree/
# BFS + 排序、DFS + 排序、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/335/b/README.md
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

# 解法 1 · BFS + 排序
# 求层和中第 $k$ 大的值，层数不足则返回 $-1$。BFS 按层累加结点值，收集后取第 $k$ 大。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def kthLargestLevelSum(self, root: Optional[TreeNode], k: int) -> int:
        arr = []
        # 1. 样例 1 中的一步  root=节点(5) → q=[节点(5)]。
        q = deque([root])
        while q:
            t = 0
            # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                root = q.popleft()
                t += root.val
                if root.left:
                    q.append(root.left)
                if root.right:
                    q.append(root.right)
            arr.append(t)
        return -1 if len(arr) < k else nlargest(k, arr)[-1]

# 解法 2 · DFS + 排序
# 方法一依赖队列。DFS 带深度同样可把值加到对应层，再取第 $k$ 大，层和的收集方式不同，排序步骤相同。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def kthLargestLevelSum(self, root: Optional[TreeNode], k: int) -> int:
        def dfs(root, d):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if len(arr) <= d:
                arr.append(0)
            arr[d] += root.val
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, d + 1)
            dfs(root.right, d + 1)

        arr = []
        dfs(root, 0)
        return -1 if len(arr) < k else nlargest(k, arr)[-1]

# 解法 3 · 排序
# 首先，利用 BFS，可以得到二叉树每一层的节点值之和，具体请看【基础算法精讲 13】，本文用双数组实现。 BFS 的同时，把每一层的节点值之和保存到一个列表 $a$ 中，把 $a$ 排序后就可以得到第 $k$ 大。此外，也可以用快速选择得到第 $k$ 大。 如果 $k$ 大于 $a$ 的长度，返回 $-1$。
# 时间复杂度：排序写法 O(nlog n)，快速选择写法 O(n)，其中 n 为二叉树的节点个数。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/335/b/README.md
class SolutionV3:
    def kthLargestLevelSum(self, root: Optional[TreeNode], k: int) -> int:
        a = []
        q = [root]
        while q:
            s = 0
            tmp = q
            q = []
            for node in tmp:
                # 1. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                s += node.val
                if node.left:  q.append(node.left)
                if node.right: q.append(node.right)
            a.append(s)
        if k > len(a):
            return -1
        # 2. 直接重排 a 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        a.sort()
        return a[-k]

Solution = SolutionV1
