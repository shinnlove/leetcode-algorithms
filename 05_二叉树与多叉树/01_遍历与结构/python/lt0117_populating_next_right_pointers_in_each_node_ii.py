# LeetCode 117 · 填充每个节点的下一个右侧节点指针 II / Populating Next Right Pointers in Each Node II · Medium
# 配套笔记  ../LT_0117_二叉树与多叉树_填充每个节点的下一个右侧节点指针_II.md
# 一般二叉树需用下一层链表串联。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,null,7]] → {"unparsed":"[1,#,2,3,#,4,5,7,#]"}
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #248
# https://leetcode.cn/problems/populating-next-right-pointers-in-each-node-ii/
# BFS、空间优化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0117.Populating%20Next%20Right%20Pointers%20in%20Each%20Node%20II/README.md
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

# 解法 1 · BFS
# 与上一题不同，树不必是完美的，一层里孩子可能缺失，不能默认「左孩子 next 指向右孩子」。层序仍然正确：按层出队，把相邻节点依次接上。 $n ≤ 6000$。 我们使用队列 $q$ 进行层序遍历，每次遍历一层时，将当前层的节点按顺序连接起来。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0117.Populating%20Next%20Right%20Pointers%20in%20Each%20Node%20II/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val: int = 0, left: 'Node' = None, right: 'Node' = None, next: 'Node' = None):
        self.val = val
        self.left = left
        self.right = right
        self.next = next
"""


class SolutionV1:
    def connect(self, root: "Node") -> "Node":
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return root
        # 2. 样例 1 中的一步  root=节点(1) → q=[节点(1)]。
        q = deque([root])
        while q:
            p = None
            # 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                if p:
                    p.next = node
                p = node
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
        return root

# 解法 2 · 空间优化
# 方法一的队列与一层宽度同阶，进阶要 $O(1)$ 空间。当前层的 $next$ 已是一条链表，遍历它时可以把下一层的非空孩子按出现顺序串起来，并记下下一层的头。一层结束后改走这一条新链，不再使用队列。 定义两个指针 $prev$ 和 $next$，分别指向下一层的前一个节点和第一个节点。遍历当前层的节点时，把下一层的节点串起来，同时找到下一层的第一个节点。当前层遍历完后，把下一层的第一个节点 $next$ 赋值给 $node$，继续遍历。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0117.Populating%20Next%20Right%20Pointers%20in%20Each%20Node%20II/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val: int = 0, left: 'Node' = None, right: 'Node' = None, next: 'Node' = None):
        self.val = val
        self.left = left
        self.right = right
        self.next = next
"""


class SolutionV2:
    def connect(self, root: 'Node') -> 'Node':
        def modify(curr):
            nonlocal prev, next
            # 处理 curr 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if curr is None:
                return
            next = next or curr
            if prev:
                prev.next = curr
            prev = curr

        node = root
        while node:
            prev = next = None
            while node:
                modify(node.left)
                modify(node.right)
                node = node.next
            node = next
        return root

Solution = SolutionV1
