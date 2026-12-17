# LeetCode 2458 · 移除子树后的二叉树高度 / Height of Binary Tree After Subtree Removal Queries · Hard
# 配套笔记  ../LT_2458_二叉树与多叉树_移除子树后的二叉树高度.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,4,2,null,6,5,null,null,null,null,null,7],[4]] → [2]
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1280
# https://leetcode.cn/problems/height-of-binary-tree-after-subtree-removal-queries/
# 两次 DFS、DFS、记忆化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2458.Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2458.%20Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries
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

# 解法 1 · 两次 DFS
# 每次删除一个非根子树后问树高， $n ≤ 10^5$、 $q ≤ 10^4$，不能每次重算。删去 $x$ 后的高度，是根到其他叶子的最长链，等于「经过 $x$ 的兄弟侧」与「祖先上其他分叉」的较大者。 第一次 DFS 记下每棵子树高度 $d$。第二次带着「删除当前点后的高度 $rest$」下行：进入左子时， $rest$ 与「当前深度 $+$ 右子高度」取大；右子对称。结果写入 $res[val]$。
# 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是树的节点数和查询数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2458.Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def treeQueries(self, root: Optional[TreeNode], queries: list[int]) -> list[int]:
        def f(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            l, r = f(root.left), f(root.right)
            d[root] = 1 + max(l, r)
            return d[root]

        def dfs(root, depth, rest):
            if root is None:
                return
            depth += 1
            res[root.val] = rest
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, depth, max(rest, depth + d[root.right]))
            dfs(root.right, depth, max(rest, depth + d[root.left]))

        d = defaultdict(int)
        f(root)
        res = [0] * (len(d) + 1)
        dfs(root, -1, 0)
        return [res[v] for v in queries]

# 解法 2 · DFS、记忆化
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2458.%20Height%20of%20Binary%20Tree%20After%20Subtree%20Removal%20Queries
class SolutionV2:
  def treeQueries(self, root: TreeNode | None, queries: list[int]) -> list[int]:
    # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
    @lru_cache(None)
    def height(root: TreeNode | None) -> int:
      if not root:
        return 0
      return 1 + max(height(root.left), height(root.right))

    # valToMaxHeight[val] := the maximum height without the node with `val`
    valToMaxHeight = {}

    # maxHeight := the maximum height without the current node `root`
    def dfs(root: TreeNode | None, depth: int, maxHeight: int) -> None:
      if not root:
        return
      valToMaxHeight[root.val] = maxHeight
      # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
      dfs(root.left, depth + 1, max(maxHeight, depth + height(root.right)))
      dfs(root.right, depth + 1, max(maxHeight, depth + height(root.left)))

    dfs(root, 0, 0)
    return [valToMaxHeight[query] for query in queries]

Solution = SolutionV1



# 解法 3 · 显式栈深搜
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/height-of-binary-tree-after-subtree-removal-queries.cpp
# Time:  O(n)
# Space: O(n)

import collections


class TreeNodeV3(object):
    def __init__(self, val=0, left=None, right=None):
        pass


# iterative dfs
class SolutionV3(object):
    def treeQueries(self, root, queries):
        """
        :type root: Optional[TreeNodeV3]
        :type queries: List[int]
        :rtype: List[int]
        """
        def iter_dfs(root):
            top = collections.defaultdict(lambda: [0]*2)
            depth, height = {}, {}
            stk = [(1, (root, 0))]
            while stk:
                step, (curr, d) = stk.pop()
                if step == 1:
                    if not curr:
                        continue
                    stk.append((2, (curr, d)))
                    stk.append((1, (curr.right, d+1)))
                    stk.append((1, (curr.left, d+1)))
                elif step == 2:
                    h = 1+max((height[curr.left.val] if curr.left else 0), 
                              (height[curr.right.val] if curr.right else 0))
                    if h > top[d][0]:
                        top[d][0], top[d][1] = h, top[d][0]
                    elif h > top[d][1]:
                        top[d][1] = h
                    depth[curr.val], height[curr.val] = d, h
            return top, depth, height

        top, depth, height = iter_dfs(root)
        return [(depth[q]-1)+(top[depth[q]][0] if height[q] != top[depth[q]][0] else top[depth[q]][1]) for q in queries]


# Time:  O(n)
# Space: O(n)
import collections


# dfs
