# LeetCode 129 · 求根节点到叶节点数字之和 / Sum Root to Leaf Numbers · Medium
# 配套笔记  ../LT_0129_二叉树与多叉树_求根节点到叶节点数字之和.md
# 传递十进制路径值，叶子结算。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 25
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #182
# https://leetcode.cn/problems/sum-root-to-leaf-numbers/
# DFS、广度优先搜索、Morris Traversal
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0129.Sum%20Root%20to%20Leaf%20Numbers/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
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
# 进入节点前，s 表示到父节点的数字。追加当前位后，只有叶子才返回一个完整数字。
# 时间 O(n)，递归栈 O(h)，h 为树高。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0129.Sum%20Root%20to%20Leaf%20Numbers/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def sumNumbers(self, root: Optional[TreeNode]) -> int:
        def dfs(root, s):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            # 2. 样例 1 中的一步  s=0, root.val=1, root=节点(1) → s=1。
            s = s * 10 + root.val
            if root.left is None and root.right is None:
                return s
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root.left, s) + dfs(root.right, s)

        return dfs(root, 0)

# 解法 2 · 广度优先搜索
# Instead of going deep first, we can process the tree level by level using a queue. Each entry in the queue stores both a node and the number accumulated along the path to reach that node. When we dequeue a leaf node, we add its accumulated number to the total. BFS ensures we visit all nodes while tracking each path's value independently.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def sumNumbers(self, root: TreeNode) -> int:
        res = 0
        q = deque([(root, 0)])
        while q:
            cur, num = q.popleft()
            num = num * 10 + cur.val
            if not cur.left and not cur.right:
                # 本轮对 res 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                res += num
                continue

            if cur.left:
                q.append((cur.left, num))
            if cur.right:
                q.append((cur.right, num))

        return res

# 解法 3 · Morris Traversal
# Morris traversal allows us to traverse the tree without using extra space for a stack or recursion. It temporarily modifies the tree by creating links from predecessors back to their successors. The challenge here is tracking the accumulated number: when we return to a node via a temporary link, we need to "undo" the digits we added while going down the left subtree. We track the number of steps taken to reach the predecess…
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-root-to-leaf-numbers.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def sumNumbers(self, root: Optional[TreeNode]) -> int:
        res = 0
        cur = root
        num = 0
        power = [1] * 10
        for i in range(1, 10):
            power[i] *= power[i - 1] * 10

        while cur:
            if not cur.left:
                num = num * 10 + cur.val
                if not cur.right:
                    # 本轮对 res 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += num
                cur = cur.right
            else:
                prev = cur.left
                steps = 1
                while prev.right and prev.right != cur:
                    prev = prev.right
                    steps += 1

                if not prev.right:
                    prev.right = cur
                    num = num * 10 + cur.val
                    cur = cur.left
                else:
                    prev.right = None
                    if not prev.left:
                        res += num
                    num //= power[steps]
                    cur = cur.right

        return res

Solution = SolutionV1


# Follow-up · 节点 ID 唯一，更新累积生效，树形固定。
class DigitNode:
    def __init__(self, nodeId: int, digit: int):
        self.nodeId = nodeId
        self.digit = digit
        self.left = self.right = None


def sumAfterUpdates(root: Optional[DigitNode], updates: list[list[int]]) -> list[int]:
    treeNodeMap = {}
    weightMap = {}
    total = 0

    def build(node):
        nonlocal total
        if node is None:
            return 0
        leaf = node.left is None and node.right is None
        w = 1 if leaf else 10 * (build(node.left) + build(node.right))
        treeNodeMap[node.nodeId] = node
        weightMap[node.nodeId] = w
        total += node.digit * w
        return w

    build(root)
    result = []
    for node_id, new_digit in updates:
        node = treeNodeMap[node_id]
        total += (new_digit - node.digit) * weightMap[node_id]
        node.digit = new_digit
        result.append(total)
    return result
