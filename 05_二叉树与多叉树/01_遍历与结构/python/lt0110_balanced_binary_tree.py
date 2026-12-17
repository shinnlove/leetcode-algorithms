# LeetCode 110 · 平衡二叉树 / Balanced Binary Tree · Easy
# 配套笔记  ../LT_0110_二叉树与多叉树_平衡二叉树.md
# 后序同时返回高度和失衡信号。
# 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → true
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #276
# https://leetcode.cn/problems/balanced-binary-tree/
# 自底向上的递归、深度优先搜索、迭代 DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0110.Balanced%20Binary%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/balanced-binary-tree.md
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

# 解法 1 · 自底向上的递归
# 若对每个节点单独再算一遍左右高度，同一子树会被重复访问，最坏 $O(n^2)$； $n ≤ 5000$ 偏紧。 平衡性可以由高度顺便判定：自底向上返回高度，若某棵子树已不平衡则向上传递失败标记。一次后序遍历即可同时得到高度与是否平衡。 定义函数 $height(root)$ 计算二叉树的高度，处理逻辑如下： - 如果二叉树 $root$ 为空，返回 $0$。 - 否则，递归计算左右子树的高度，分别为 $l$ 和 $r$。如果 $l$ 或 $r$ 为 $-1$，或者 $l$ 和 $r$ 的差的绝对值大于 $1$，则返回 $-1$，否则返回 $max(l, r) + 1$。 那么，如果函数 $height(root)$ 返回的是 $-1$，则说明二叉树 $root$ 不是平衡二叉树，否则是平衡二叉树。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0110.Balanced%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        def height(root):
            # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            l, r = height(root.left), height(root.right)
            if l == -1 or r == -1 or abs(l - r) > 1:
                return -1
            return 1 + max(l, r)

        return height(root) >= 0

# 解法 2 · 深度优先搜索
# 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The brute-force solution wastes time by repeatedly recomputing subtree heights. We fix this by doing one DFS that returns two things at once for every node: 1. Is the subtree balanced? (`True`/`False`) 2. What is its height? This way, each subtree is processed only once. If at any node the height difference > 1, we mark it as unbalanced and stop worrying about deeper levels.
# 时间: O(n) 空间: O(h)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/balanced-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV2:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        def dfs(root):
            if not root:
                return [True, 0]

            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            left, right = dfs(root.left), dfs(root.right)
            balanced = left[0] and right[0] and abs(left[1] - right[1]) <= 1
            return [balanced, 1 + max(left[1], right[1])]

        return dfs(root)[0]

# 解法 3 · 迭代 DFS
# The recursive DFS solution computes height and balance in one postorder traversal. This iterative version does the same thing, but simulates recursion using a stack. The idea: - We must visit each node after its children (postorder). - Once both children of a node are processed, we already know their heights. - Then we: 1. Check if the height difference ≤ `1` 2. Save the node's height (`1 + max(left, right)`) If any node is…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/balanced-binary-tree.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV3:
    def isBalanced(self, root):
        stack = []
        node = root
        last = None
        depths = {}

        while stack or node:
            if node:
                stack.append(node)
                node = node.left
            else:
                node = stack[-1]
                if not node.right or last == node.right:
                    stack.pop()
                    left = depths.get(node.left, 0)
                    right = depths.get(node.right, 0)

                    if abs(left - right) > 1:
                        return False

                    depths[node] = 1 + max(left, right)
                    last = node
                    node = None
                else:
                    node = node.right

        return True

Solution = SolutionV1
