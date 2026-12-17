# LeetCode 988 · 从叶结点开始的最小字符串 / Smallest String Starting From Leaf · Medium
# 配套笔记  ../LT_0988_二叉树与多叉树_从叶结点开始的最小字符串.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3,4,3,4]] → "dba"
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1128
# https://leetcode.cn/problems/smallest-string-starting-from-leaf/
# 题解实现、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0988.Smallest%20String%20Starting%20From%20Leaf/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/smallest-string-starting-from-leaf.md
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
# 从叶到根的路径看成字母串，求字典序最小者。结点至多 $8500$，可枚举所有根到叶路径。DFS 沿途把字母压栈，到达叶子时反转与当前答案比较，回溯弹栈。
# 树高 h、节点 n。路径或子树字符串复制时保守时间 O(nh)，中间字符串空间保守上界 O(nh)，另计结果。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0988.Smallest%20String%20Starting%20From%20Leaf/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def smallestFromLeaf(self, root: TreeNode) -> str:
        ans = chr(ord('z') + 1)

        def dfs(root, path):
            nonlocal ans
            if root:
                # 1. 样例 1 中的一步  root.val=0, root=节点(0), path=[] → path=["a"]。
                path.append(chr(ord('a') + root.val))
                if root.left is None and root.right is None:
                    # 2. ans 是滚动维护的历史最小值。新候选 ''.join(reversed(path)) 不能改进时保留原值。
                    ans = min(ans, ''.join(reversed(path)))
                dfs(root.left, path)
                # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root.right, path)
                path.pop()

        dfs(root, [])
        return ans

# 解法 2 · 广度优先搜索
# Instead of recursion, we can use a queue to traverse the tree level by level. Each queue entry stores a node along with the string built from the root down to that node. When we encounter a leaf, we compare its complete string with the current minimum. BFS naturally explores all paths, and we simply track the smallest leaf-to-root string found.
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/smallest-string-starting-from-leaf.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def smallestFromLeaf(self, root: Optional[TreeNode]) -> str:
        q = deque([(root, "")])
        res = None

        while q:
            node, cur = q.popleft()
            cur = chr(ord('a') + node.val) + cur

            if not node.left and not node.right:
                res = min(res, cur) if res else cur

            if node.left:
                q.append((node.left, cur))
            if node.right:
                q.append((node.right, cur))

        return res

Solution = SolutionV1



# 解法 3 · 迭代 深度优先搜索
# This approach mirrors the recursive DFS but uses an explicit stack instead of the call stack. We push nodes along with their accumulated strings onto the stack. By processing nodes in LIFO order, we achieve depth-first traversal. The logic for building strings and comparing at leaves remains the same as the recursive version.
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/smallest-string-starting-from-leaf.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def smallestFromLeaf(self, root: Optional[TreeNode]) -> str:
        stack = [(root, "")]
        res = None

        while stack:
            node, cur = stack.pop()
            cur = chr(ord('a') + node.val) + cur

            if not node.left and not node.right:
                res = min(res, cur) if res else cur

            if node.right:
                stack.append((node.right, cur))
            if node.left:
                stack.append((node.left, cur))

        return res
