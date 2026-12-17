# LeetCode 968 · 监控二叉树 / Binary Tree Cameras · Hard
# 配套笔记  ../LT_0968_二叉树与多叉树_监控二叉树.md
# 摄像头覆盖用后序状态区分未覆盖、有摄像头、已覆盖。
# 手算样例 1（参数列表 → 参考结果）  [[0,0,null,0,0]] → 1
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #396
# https://leetcode.cn/problems/binary-tree-cameras/
# 动态规划（树形 DP）、显式栈上的树形 DP
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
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

# 解法 1 · 动态规划（树形 DP）
# 摄像头覆盖自身、父与子，求最少个数。每个结点的最优依赖于子树状态，需区分“本结点有摄像头 / 被子覆盖 / 未被覆盖”。树形 DP 自底向上返回三种最小值，根不能处于未被覆盖状态。 对于每个节点，我们定义三种状态： - `a`：当前节点有摄像头 - `b`：当前节点无摄像头，但被子节点监控 - `c`：当前节点无摄像头，也没被子节点监控 接下来，我们设计一个函数 $dfs(root)$，它将返回一个长度为 3 的数组，表示以 $root$ 为根的子树中，三种状态下的最小摄像头数量。那么答案就是 $min(dfs(root)[0], dfs(root)[1])$。 函数 $dfs(root)$ 的计算过程如下： 如果 $root$ 为空，则返回 $[inf, 0, 0]$，其中 $inf$ 表示一个很大的数，它用于表示不可能的情况。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def minCameraCover(self, root: Optional[TreeNode]) -> int:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return inf, 0, 0
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            la, lb, lc = dfs(root.left)
            ra, rb, rc = dfs(root.right)
            # 3. 样例 1 中的一步  la=inf, lb=0, lc=0 → a=1。
            a = min(la, lb, lc) + min(ra, rb, rc) + 1
            b = min(la + rb, lb + ra, la + ra)
            c = lb + rb
            return a, b, c

        a, b, _ = dfs(root)
        return min(a, b)

# 解法 2 · 显式栈上的树形 DP
# 摄像头覆盖自身、父结点与子结点，最少个数取决于每个结点怎么放置。自底向上区分三种状态：本结点有摄像头、被子结点覆盖、未被覆盖。在较短的树上，递归返回这三种最小值，根不能停在未被覆盖的状态。 结点个数可达 $1000$。左链使这次后序遍历按结点个数递归，调用栈会溢出。 每个结点的三种状态只由左右子树的三种状态决定，所以必须先处理孩子，再处理父亲。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子，退出时按原来的三个式子写入该结点的状态。根的答案取前两个状态的较小值。 对于每个节点，我们定义三种状态： - `a`：当前节点有摄像头 - `b`：当前节点无摄像头，但被子节点监控 - `c`：当前节点无摄像头，也没被子节点监控 空结点对应 $(inf, 0, 0)$，其中 $inf$ 是一个很大的数，表示不可能的情况。 我们用显式栈对二叉树做后序遍历。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def minCameraCover(self, root: Optional[TreeNode]) -> int:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return 0
        stk = [(root, 0)]
        sub = {}
        while stk:
            node, state = stk.pop()
            # 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            if state == 0:
                stk.append((node, 1))
                stk.append((node.right, 0))
                stk.append((node.left, 0))
                continue
            la, lb, lc = sub[id(node.left)] if node.left is not None else (inf, 0, 0)
            ra, rb, rc = sub[id(node.right)] if node.right is not None else (inf, 0, 0)
            a = min(la, lb, lc) + min(ra, rb, rc) + 1
            b = min(la + rb, lb + ra, la + ra)
            c = lb + rb
            sub[id(node)] = (a, b, c)
        a, b, _ = sub[id(root)]
        return min(a, b)

Solution = SolutionV1
