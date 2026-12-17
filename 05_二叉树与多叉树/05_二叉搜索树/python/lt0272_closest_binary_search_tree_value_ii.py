# LeetCode 272 · 最接近的二叉搜索树值 II / Closest Binary Search Tree Value II · Hard
# 配套笔记  ../LT_0272_二叉树与多叉树_最接近的二叉搜索树值_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1],0.0,1] → [1]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1383
# https://leetcode.cn/problems/closest-binary-search-tree-value-ii/
# 题解实现、排序 With Custom Comparator、Traverse With 堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0272.Closest%20Binary%20Search%20Tree%20Value%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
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

# 解法 1 · BFS与DFS
# BST 中序为有序序列，与 $target$ 最近的 $k$ 个数在该序列上构成一段窗口。维护长度为 $k$ 的队列，中序填入。 窗口已满且当前值不再更近时，右侧只会更远，可以剪枝返回。
# 中序搜索最多 n 个节点，维护 k 个候选与高 h 的调用栈，时间 O(n)，空间 O(k+h)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0272.Closest%20Binary%20Search%20Tree%20Value%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def closestKValues(self, root: TreeNode, target: float, k: int) -> list[int]:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left)
            if len(q) < k:
                q.append(root.val)
            else:
                if abs(root.val - target) >= abs(q[0] - target):
                    return
                q.popleft()
                q.append(root.val)
            # 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right)

        q = deque()
        dfs(root)
        return list(q)

# 解法 2 · 排序 With Custom Comparator
# 以 dfs(node, arr) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The simplest approach is to collect all node values from the tree and then sort them based on their distance to the target. Once sorted, the first k elements are the closest values. This works because we just need the k values closest to the target, regardless of their original position in the tree.
# 时间: O(n · log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
class SolutionV2:
    def closestKValues(self, root: TreeNode, target: float, k: int) -> List[int]:
        def dfs(node, arr):
            if not node:
                return

            arr.append(node.val)
            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left, arr)
            dfs(node.right, arr)

        arr = []
        dfs(root, arr)

        arr.sort(key = lambda x: (abs(x - target), x))
        return arr[:k]

# 解法 3 · Traverse With 堆
# 以 dfs(node, heap) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Instead of sorting all values, we can use a max-heap of size k to track the k closest values seen so far. As we traverse the tree, we compare each node's distance to the target with the farthest element in our heap. If the current node is closer, we replace the farthest element. This avoids sorting the entire array.
# 时间: O(n · log k) 空间: O(n+k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
class SolutionV3:
    def closestKValues(self, root: TreeNode, target: float, k: int) -> List[int]:
        def dfs(node, heap):
            if not node:
                return

            if len(heap) < k:
                heapq.heappush(heap, (-abs(node.val - target), node.val))
            else:
                if abs(node.val - target) <= abs(heap[0][0]):
                    heapq.heappop(heap)
                    heapq.heappush(heap, (-abs(node.val - target), node.val))

            # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left, heap)
            dfs(node.right, heap)

        heap = []
        dfs(root, heap)
        return [x[1] for x in heap]

Solution = SolutionV1
