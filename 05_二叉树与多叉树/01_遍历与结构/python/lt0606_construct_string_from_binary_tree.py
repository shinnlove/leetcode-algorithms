# LeetCode 606 · 根据二叉树创建字符串 / Construct String from Binary Tree · Medium
# 配套笔记  ../LT_0606_二叉树与多叉树_根据二叉树创建字符串.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → "1(2(4))(3)"
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1133
# https://leetcode.cn/problems/construct-string-from-binary-tree/
# 题解实现、显式栈前序遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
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
# 前序遍历加括号可以还原结构，但空括号规则不对称：仅有左子树时要写一对括号，仅有右子树时左侧的空括号不能省。 因此递归按三种情形输出：叶子只写值；无右子树只包左；否则左右都包。这样省略规则与题意一致。
# 树高 h、节点 n。路径或子树字符串复制时保守时间 O(nh)，中间字符串空间保守上界 O(nh)，另计结果。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def tree2str(self, root: Optional[TreeNode]) -> str:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return ''
            if root.left is None and root.right is None:
                return str(root.val)
            if root.right is None:
                # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                return f'{root.val}({dfs(root.left)})'
            return f'{root.val}({dfs(root.left)})({dfs(root.right)})'

        return dfs(root)

# 解法 2 · 显式栈前序遍历
# 把二叉树写成带括号的前序字符串，递归按三种情形输出即可：叶子只写值，没有右孩子时只包左子树，否则左右都包。较短的树上这样是对的。 结点个数可达 $10^4$。左链使这次前序按结点个数递归，调用栈会溢出。先拼出子树字符串再接回父结点，还会把同一段字符复制多次。 写出顺序已经由前序和空括号规则决定，并不需要子树先返回一整段字符串。 因此用一个缓冲区和显式栈。进入结点时写入当前值；不是叶子就写下左括号，压入结束标记和左孩子。左子树结束后补右括号，有右孩子时再包一层。叶子只留下值，只有右孩子时左侧是一对空括号。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的结点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def tree2str(self, root: Optional[TreeNode]) -> str:
        parts = []
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if state == 0:
                # 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if node is None:
                    continue
                parts.append(str(node.val))
                if node.left is None and node.right is None:
                    continue
                parts.append('(')
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            if state == 1:
                parts.append(')')
                if node.right is not None:
                    parts.append('(')
                    stk.append((node, 2))
                    stk.append((node.right, 0))
                continue
            parts.append(')')
        return ''.join(parts)

Solution = SolutionV1
