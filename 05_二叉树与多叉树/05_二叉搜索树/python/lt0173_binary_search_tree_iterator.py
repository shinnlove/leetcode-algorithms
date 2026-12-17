# LeetCode 173 · 二叉搜索树迭代器 / Binary Search Tree Iterator · Medium
# 配套笔记  ../LT_0173_二叉树与多叉树_二叉搜索树迭代器.md
# 用受控栈实现按需中序迭代。
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #194
# https://leetcode.cn/problems/binary-search-tree-iterator/
# 递归、栈迭代、Flattening the BST (DFS)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0173.Binary%20Search%20Tree%20Iterator/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search-tree-iterator.md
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
# 中序遍历 BST 得到升序。节点可达 $10^5$，调用次数同阶。构造时一次性递归中序放入数组， $next/hasNext$ 只移动下标，均摊 $O(1)$，但空间是 $O(n)$。进阶希望空间降到树高。 初始化数据时，递归中序遍历，将二叉搜索树每个结点的值保存在列表 `vals` 中。用 `cur` 指针记录外部即将遍历的位置，初始化为 0。 调用 `next()` 时，返回 `vals[cur]`，同时 `cur` 指针自增。调用 `hasNext()` 时，判断 `cur` 指针是否已经达到 `len(vals)` 个数，若是，说明已经遍历结束，返回 false，否则返回 true。
# 构造 O(n)，next/hasNext O(1)，空间 O(n)，含中序缓存。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0173.Binary%20Search%20Tree%20Iterator/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIteratorV1:
    def __init__(self, root: TreeNode):
        def inorder(root):
            if root:
                inorder(root.left)
                self.vals.append(root.val)
                inorder(root.right)

        self.cur = 0
        self.vals = []
        inorder(root)

    def next(self) -> int:
        res = self.vals[self.cur]
        self.cur += 1
        return res

    def hasNext(self) -> bool:
        return self.cur < len(self.vals)


# Your BSTIteratorV1 object will be instantiated and called as such:
# obj = BSTIteratorV1(root)
# param_1 = obj.next()
# param_2 = obj.hasNext()

# 解法 2 · 栈迭代
# 方法一把整棵树摊平。用栈模拟中序：初始化沿左链压栈， $next$ 弹出栈顶后把它的右孩子的左链压入。栈中至多 $h$ 个节点，均摊每个节点入栈出栈各一次。 初始化时，从根节点一路遍历所有左子节点，压入栈 `stack` 中。 调用 `next()`时，弹出栈顶元素 `cur`，获取 `cur` 的右子节点 `node`，若 `node` 不为空，一直循环压入左节点。最后返回 `cur.val` 即可。调用 `hasNext()` 时，判断 `stack` 是否为空，空则表示迭代结束。
# 构造 O(h)，next 最坏 O(h)、摊还 O(1)，hasNext O(1)，空间 O(h)，h 为树高。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0173.Binary%20Search%20Tree%20Iterator/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIteratorV2:
    def __init__(self, root: TreeNode):
        self.stack = []
        while root:
            self.stack.append(root)
            root = root.left

    def next(self) -> int:
        cur = self.stack.pop()
        node = cur.right
        while node:
            self.stack.append(node)
            node = node.left
        return cur.val

    def hasNext(self) -> bool:
        return len(self.stack) > 0


# Your BSTIteratorV2 object will be instantiated and called as such:
# obj = BSTIteratorV2(root)
# param_1 = obj.next()
# param_2 = obj.hasNext()

# 解法 3 · Flattening the BST (DFS)
# The simplest approach is to perform an inorder traversal of the BST upfront and store all values in an array. Since inorder traversal of a BST visits nodes in ascending order, the array will be sorted. Then, `next()` simply returns the next element from the array, and `hasNext()` checks if there are more elements remaining.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search-tree-iterator.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIteratorV3:

    def __init__(self, root: Optional[TreeNode]):
        self.arr = []
        self.itr = 0

        def dfs(node):
            if not node:
                return
            # 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left)
            self.arr.append(node.val)
            # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.right)

        dfs(root)

    def next(self) -> int:
        val = self.arr[self.itr]
        self.itr += 1
        return val

    def hasNext(self) -> bool:
        return self.itr < len(self.arr)

BSTIterator = BSTIteratorV1
