# LeetCode 1586 · 二叉搜索树迭代器 II / Binary Search Tree Iterator II · Medium
# 配套笔记  ../LT_1586_数据结构设计_二叉搜索树迭代器_II.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1617
# https://leetcode.cn/problems/binary-search-tree-iterator-ii/
# 中序遍历 + 数组、显式栈中序遍历 + 数组、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1586.%20Binary%20Search%20Tree%20Iterator%20II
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

# 解法 1 · 中序遍历 + 数组
# 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 迭代器要同时支持 $next$ 与 $prev$，调用达 $10^5$ 次。只保存当前指针的栈式中序可以前进，回退却要重新找前驱。 中序遍历把 BST 展成有序数组，用下标 $i$ 表示当前位置。前进、后退都是 $i\pm 1$，判空即比较边界。初始化线性，之后每次操作常数时间。
# 时间复杂度方面，初始化迭代器需要 O(n) 的时间，其中 n 是二叉搜索树的节点数。每次调用 next() 和 prev() 都需要 O(1) 的时间。空间复杂度方面，我们需要 O(n) 的空间存储二叉搜索树的所有节点的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIteratorV1:
    def __init__(self, root: Optional[TreeNode]):
        self.nums = []

        def dfs(root):
            if root is None:
                return
            dfs(root.left)
            self.nums.append(root.val)
            dfs(root.right)

        dfs(root)
        self.i = -1

    def hasNext(self) -> bool:
        return self.i < len(self.nums) - 1

    def next(self) -> int:
        self.i += 1
        return self.nums[self.i]

    def hasPrev(self) -> bool:
        return self.i > 0

    def prev(self) -> int:
        self.i -= 1
        return self.nums[self.i]


# Your BSTIteratorV1 object will be instantiated and called as such:
# obj = BSTIteratorV1(root)
# param_1 = obj.hasNext()
# param_2 = obj.next()
# param_3 = obj.hasPrev()
# param_4 = obj.prev()

# 解法 2 · 显式栈中序遍历 + 数组
# 迭代器要同时支持 $next$ 与 $prev$，调用达 $10^5$ 次。只保存当前指针的栈式中序可以前进，回退却要重新找前驱。先把整棵树展成有序数组，再用下标移动，在较短的树上是对的。 结点个数可达 $10^5$。左链使这次中序按结点个数递归，调用栈会溢出。 二叉搜索树的中序次序就是结点值的非降序。每个结点先走完左子树，再记下自己，再走右子树，不需要返回值。 因此用显式栈做中序遍历，把结点值写入 $nums$。指针 $i$ 初值为 $-1$。 $next$ 和 $prev$ 分别把 $i$ 加一或减一后返回 $nums[i]$，是否还能移动则比较 $i$ 与数组边界。
# 时间复杂度方面，初始化迭代器需要 O(n) 的时间，其中 n 是二叉搜索树的节点数。每次调用 next() 和 prev() 都需要 O(1) 的时间。空间复杂度方面，我们需要 O(n) 的空间存储二叉搜索树的所有节点的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1586.Binary%20Search%20Tree%20Iterator%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIteratorV2:
    def __init__(self, root: Optional[TreeNode]):
        self.nums = []
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            if state == 0:
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            self.nums.append(node.val)
            stk.append((node.right, 0))
        self.i = -1

    def hasNext(self) -> bool:
        return self.i < len(self.nums) - 1

    def next(self) -> int:
        self.i += 1
        return self.nums[self.i]

    def hasPrev(self) -> bool:
        return self.i > 0

    def prev(self) -> int:
        self.i -= 1
        return self.nums[self.i]


# Your BSTIteratorV2 object will be instantiated and called as such:
# obj = BSTIteratorV2(root)
# param_1 = obj.hasNext()
# param_2 = obj.next()
# param_3 = obj.hasPrev()
# param_4 = obj.prev()

# 解法 3 · 逐项维护状态
# 时间 Constructor: O(h) hasNext(): O(1) next(): O(h) hasPrev(): O(1) prev(): O(h)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1586.%20Binary%20Search%20Tree%20Iterator%20II
class BSTIteratorV3:
  def __init__(self, root: TreeNode | None):
    self.prevsAndCurr = []
    self.nexts = []
    self._pushLeftsUntilNull(root)

  def hasNext(self) -> bool:
    return len(self.nexts) > 0

  def next(self) -> int:
    root, fromNext = self.nexts.pop()
    if fromNext:
      self._pushLeftsUntilNull(root.right)
    self.prevsAndCurr.append(root)
    return root.val

  def hasPrev(self) -> bool:
    return len(self.prevsAndCurr) > 1

  def prev(self) -> int:
    self.nexts.append((self.prevsAndCurr.pop(), False))
    return self.prevsAndCurr[-1].val

  def _pushLeftsUntilNull(self, root):
    while root:
      self.nexts.append((root, True))
      root = root.left

BSTIterator = BSTIteratorV1
