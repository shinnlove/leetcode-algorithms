# LeetCode 230 · 二叉搜索树中第 K 小的元素 / Kth Smallest Element in a BST · Medium
# 配套笔记  ../LT_0230_二叉树与多叉树_二叉搜索树中第_K_小的元素.md
# 利用中序第 K 个访问位置。
# 手算样例 1（参数列表 → 参考结果）  [[3,1,4,null,2],1] → 1
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #102
# https://leetcode.cn/problems/kth-smallest-element-in-a-bst/
# 中序遍历、预处理结点数、Inorder Traversal
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-integer-in-bst.md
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

# 解法 1 · 中序遍历
# BST 的中序遍历即为升序。只需走到第 $k$ 个被访问的结点，不必列出整棵树。 用栈模拟一路向左，弹出时将 $k$ 减一，减到 $0$ 即答案。 由于二叉搜索树的性质，中序遍历一定能得到升序序列，因此可以采用中序遍历找出第 k 小的元素。
# 时间 O(h+k)，最坏 O(n)，空间 O(h)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        stk = []
        while root or stk:
            if root:
                # 样例 1 中的一步  root=节点(3), stk=[] → stk=[节点(3)]。
                stk.append(root)
                root = root.left
            else:
                root = stk.pop()
                k -= 1
                if k == 0:
                    return root.val
                root = root.right

# 解法 2 · 预处理结点数
# 单次中序已够，但若反复查询而树不变，每次 $O(h+k)$ 仍重复走左链。预处理每棵子树的结点数后，可比较左子树规模与 $k$ 决定向左或向右。 一次查询变为沿根下行，适合静态树上的多次询问。 预处理每个结点作为根节点的子树的节点数。 这种算法可以用来优化频繁查找第 k 个树、而二叉搜索树本身不被修改的情况。
# 预处理 O(n)，单次查询 O(h)，总 O(n+h)，空间 O(n)；本封装每次调用都会重建计数，重复查询需复用 BST 对象。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class BSTV2:
    def __init__(self, root):
        self.cnt = Counter()
        self.root = root
        self.count(root)

    def kthSmallest(self, k):
        node = self.root
        while node:
            if self.cnt[node.left] == k - 1:
                return node.val
            if self.cnt[node.left] < k - 1:
                k -= self.cnt[node.left] + 1
                node = node.right
            else:
                node = node.left
        return 0

    def count(self, root):
        # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return 0
        n = 1 + self.count(root.left) + self.count(root.right)
        self.cnt[root] = n
        return n


class SolutionV2:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        bst = BSTV2(root)
        return bst.kthSmallest(k)

# 解法 3 · Inorder Traversal
# A Binary Search Tree (BST) has an important property: Inorder Traversal (Left → Node → Right) always gives values in sorted order. So instead of collecting all values and sorting them manually, we can: 1. Do an inorder traversal. 2. This automatically produces values in ascending order. 3. The k-th element in this inorder list is the answer. This makes the solution more efficient and uses the BST’s inherent structure.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-integer-in-bst.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class SolutionV3:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        arr = []

        def dfs(node):
            if not node:
                return

            # 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left)
            arr.append(node.val)
            # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.right)

        dfs(root)
        return arr[k - 1]

Solution = SolutionV1
