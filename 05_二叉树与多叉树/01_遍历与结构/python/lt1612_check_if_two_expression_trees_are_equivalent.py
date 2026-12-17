# LeetCode 1612 · 检查两棵二叉表达式树是否等价 / Check If Two Expression Trees are Equivalent · Medium
# 配套笔记  ../LT_1612_二叉树与多叉树_检查两棵二叉表达式树是否等价.md
# 手算样例 1（参数列表 → 参考结果）  [["+","a","b"],["+","b","a"]] → true
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1794
# https://leetcode.cn/problems/check-if-two-expression-trees-are-equivalent/
# 递归、递归（系数向量）、morris traversal
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1612.Check%20If%20Two%20Expression%20Trees%20are%20Equivalent/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-two-expression-trees-are-equivalent.cpp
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
# 树中只有加法与字母叶结点，加法满足交换律与结合律，表达式等价当且仅当两侧字母的出现次数相同。结点可达约 $5000$，一次遍历即可统计。 对第一棵树把字母计数加一，对第二棵减一，最后所有计数为零则等价。 DFS 忽略 `+` 结点，只在叶子上更新计数器 $cnt$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉表达式树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1612.Check%20If%20Two%20Expression%20Trees%20are%20Equivalent/README.md
# Definition for a binary tree node.
# class Node(object):
#     def __init__(self, val=" ", left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def checkEquivalence(self, root1: 'Node', root2: 'Node') -> bool:
        def dfs(root, v):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if root.val != '+':
                cnt[root.val] += v
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, v)
            dfs(root.right, v)

        cnt = Counter()
        dfs(root1, 1)
        dfs(root2, -1)
        return all(x == 0 for x in cnt.values())

# 解法 2 · 递归（系数向量）
# 方法一只处理加法。进阶若出现减法，字母不再是无符号计数，而应视为整数系数。 对每棵树递归得到长度为 $26$ 的系数向量：叶子置 $1$，`+` 相加，`-` 将右子树取反后相加，两向量相等则等价。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉表达式树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1612.Check%20If%20Two%20Expression%20Trees%20are%20Equivalent/README.md
# Definition for a binary tree node.
# class Node(object):
#     def __init__(self, val=" ", left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def checkEquivalence(self, root1: 'Node', root2: 'Node') -> bool:
        def dfs(root):
            cnt = [0] * 26
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return cnt
            if root.val in '+-':
                # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                l, r = dfs(root.left), dfs(root.right)
                k = 1 if root.val == '+' else -1
                for i in range(26):
                    cnt[i] += l[i] + r[i] * k
            else:
                cnt[ord(root.val) - ord('a')] += 1
            return cnt

        return dfs(root1) == dfs(root2)

# 解法 3 · morris traversal
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-two-expression-trees-are-equivalent.cpp
# Time:  O(n)
# Space: O(1)

import collections
import functools


# Definition for a binary tree node.
class NodeV3(object):
    def __init__(self, val=" ", left=None, right=None):
        pass


# morris traversal
class SolutionV3(object):
    def checkEquivalence(self, root1, root2):
        """
        :type root1: NodeV3
        :type root2: NodeV3
        :rtype: bool
        """
        def add_counter(counter, prev, d, val):
            if val.isalpha():
                counter[ord(val)-ord('a')] += d if prev[0] == '+' else -d
            prev[0] = val
    
        def morris_inorder_traversal(root, cb):
            curr = root
            while curr:
                if curr.left is None:
                    cb(curr.val)
                    curr = curr.right
                else:
                    node = curr.left
                    while node.right and node.right != curr:
                        node = node.right
                    if node.right is None:
                        node.right = curr
                        curr = curr.left
                    else:
                        cb(curr.val)
                        node.right = None
                        curr = curr.right

        counter = collections.defaultdict(int)
        morris_inorder_traversal(root1, functools.partial(add_counter, counter, ['+'], 1))
        morris_inorder_traversal(root2, functools.partial(add_counter, counter, ['+'], -1))
        return all(v == 0 for v in counter.values())


# Time:  O(n)
# Space: O(h)
import collections
import functools

Solution = SolutionV1
