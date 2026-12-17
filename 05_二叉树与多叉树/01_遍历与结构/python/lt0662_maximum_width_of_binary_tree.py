# LeetCode 662 · 二叉树最大宽度 / Maximum Width of Binary Tree · Medium
# 配套笔记  ../LT_0662_二叉树与多叉树_二叉树最大宽度.md
# 用完全二叉树编号求宽度，每层归一化避免溢出。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,5,3,null,9]] → 4
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #260
# https://leetcode.cn/problems/maximum-width-of-binary-tree/
# BFS、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0662.Maximum%20Width%20of%20Binary%20Tree/README.md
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

# 解法 1 · BFS
# 层宽定义为该层最左到最右编号之差加一，中间空位也算。只存节点无法看到空洞。 给根编号 $1$，左孩子 $i\ll 1$、右孩子 $i\ll 1|1$。BFS 一层内队尾编号减队首再加一，取全局最大。 对节点进行编号，初始根节点编号为 $1$。 对于一个编号为 `i` 的节点，它的左节点编号为 `i<<1`，右节点编号为 `i<<1|1`。 采用 BFS 进行层序遍历，求每层的宽度时，用该层的最大节点编号减去最小节点编号再加一即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0662.Maximum%20Width%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def widthOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        ans = 0
        # 1. 样例 1 中的一步  root=节点(1) → q=[(节点(1),1)]。
        q = deque([(root, 1)])
        while q:
            # 2. ans 是滚动维护的历史最大值。新候选 q[-1][1] - q[0][1] + 1 不能改进时保留原值。
            ans = max(ans, q[-1][1] - q[0][1] + 1)
            for _ in range(len(q)):
                root, i = q.popleft()
                if root.left:
                    q.append((root.left, i << 1))
                if root.right:
                    q.append((root.right, i << 1 | 1))
        return ans

# 解法 2 · DFS
# BFS 要队列。DFS 记下每层第一次访问的编号，之后用当前编号减该值加一更新答案，编号规则相同。 定义 `dfs(root, depth, i)` 表示从深度为 `depth`，且编号为 `i` 的节点 `root` 开始往下搜索。记录每一层最先访问到的节点的编号。访问到当前层其它节点时，求当前节点编号与当前层最小编号的差再加一，更新当前层的最大宽度。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0662.Maximum%20Width%20of%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def widthOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        def dfs(root, depth, i):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if len(t) == depth:
                t.append(i)
            else:
                nonlocal ans
                # 2. ans 是滚动维护的历史最大值。新候选 i - t[depth] + 1 不能改进时保留原值。
                ans = max(ans, i - t[depth] + 1)
            dfs(root.left, depth + 1, i << 1)
            # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right, depth + 1, i << 1 | 1)

        ans = 1
        t = []
        dfs(root, 0, 1)
        return ans

Solution = SolutionV1
