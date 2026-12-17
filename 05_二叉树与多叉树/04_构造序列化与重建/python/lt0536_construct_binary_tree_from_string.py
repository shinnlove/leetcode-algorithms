# LeetCode 536 · 从字符串生成二叉树 / Construct Binary Tree from String · Medium
# 配套笔记  ../LT_0536_二叉树与多叉树_从字符串生成二叉树.md
# 括号计数划分子树：先解析根值，之后用括号深度定位左右子树字符串边界，递归构造。负数和多位数字作为整体解析，空字符串对应空节点。
# 手算样例 1（参数列表 → 参考结果）  ["4(2(3)(1))(6(5))"] → [4,2,6,3,1,5]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #981
# https://leetcode.cn/problems/construct-binary-tree-from-string/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0536.Construct%20Binary%20Tree%20from%20String/README.md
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

# 解法 1 · 递归解析带括号的子树
# 串由「整数值 + 可选的左子树括号 + 可选的右子树括号」递归构成。线性扫描要同时切出数值和配对的括号段。 找不到 `'('` 则整段是叶子。否则数值在首个括号之前；再用计数匹配括号，第一次配平的是左子树，其后配平的是右子树，分别递归。括号深度保证切分与嵌套结构一致。
# n 个字符。若反复扫描括号或切片，偏斜树的保守时间上界 O(n²)，含子串时空间最多 O(n²)；共享指针版扫描 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0536.Construct%20Binary%20Tree%20from%20String/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def str2tree(self, s: str) -> TreeNode:
        def dfs(s):
            if not s:
                return None
            p = s.find('(')
            if p == -1:
                return TreeNode(int(s))
            # 1. 样例 1 中的一步  s="4(2(3)(1))(6(5))", p=1 → root=节点(4)。
            root = TreeNode(int(s[:p]))
            start = p
            cnt = 0
            for i in range(p, len(s)):
                if s[i] == '(':
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                elif s[i] == ')':
                    cnt -= 1
                if cnt == 0:
                    if start == p:
                        # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                        root.left = dfs(s[start + 1 : i])
                        start = i + 1
                    else:
                        # 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                        root.right = dfs(s[start + 1 : i])
            return root

        return dfs(s)

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-binary-tree-from-string.cpp
# Time:  O(n)
# Space: O(h)

class TreeNodeV2(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None

class SolutionV2(object):
    def str2tree(self, s):
        """
        :type s: str
        :rtype: TreeNodeV2
        """
        def str2treeHelper(s, i):
            start = i
            if s[i] == '-': i += 1
            while i < len(s) and s[i].isdigit(): i += 1
            node = TreeNodeV2(int(s[start:i]))
            if i < len(s) and s[i] == '(':
                i += 1
                node.left, i = str2treeHelper(s, i)
                i += 1
            if i < len(s) and s[i] == '(':
                i += 1
                node.right, i = str2treeHelper(s, i)
                i += 1
            return node, i

        return str2treeHelper(s, 0)[0] if s else None

