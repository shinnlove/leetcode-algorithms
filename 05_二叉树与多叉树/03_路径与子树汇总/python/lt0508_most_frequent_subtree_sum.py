# LeetCode 508 · 出现次数最多的子树元素和 / Most Frequent Subtree Sum · Medium
# 配套笔记  ../LT_0508_二叉树与多叉树_出现次数最多的子树元素和.md
# 手算样例 1（参数列表 → 参考结果）  [[5,2,-3]] → [2,-3,4]
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1580
# https://leetcode.cn/problems/most-frequent-subtree-sum/
# 哈希表 + DFS、哈希表 + 显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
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

# 解法 1 · 哈希表 + DFS
# 子树和 = 左子树和 + 右子树和 + 根值，必须先得到两棵子树的和。若对每个节点再扫一遍子树，会重复累加。 后序 DFS 在回溯时算出当前子树和，并用哈希表统计每个和出现的次数。全部节点处理完后，取出现次数最大的那些和。一次遍历同时完成求和与计数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> list[int]:
        def dfs(root: Optional[TreeNode]) -> int:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return 0
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            l, r = dfs(root.left), dfs(root.right)
            s = l + r + root.val
            # 3. 样例 1 中的一步  s=-3 → cnt[-3]=1。
            cnt[s] += 1
            return s

        cnt = Counter()
        dfs(root)
        mx = max(cnt.values())
        return [k for k, v in cnt.items() if v == mx]

# 解法 2 · 哈希表 + 显式栈
# 子树和等于左子树和、右子树和与根值之和，必须先得到两棵子树的和。若对每个结点再扫一遍子树，会重复累加。后序递归在回溯时计算当前和，在较短的树上是对的。 结点个数可达 $10^4$。左链使这次后序按结点个数递归，调用栈会溢出。 每个结点的和只由左右子树的和决定，所以必须先处理孩子，再处理父亲。出现次数可以边走边记在哈希表里。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子；退出时用左右子树和算出当前和，写入哈希表。全部结点处理完后，取出出现次数最大的那些和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> list[int]:
        cnt = Counter()
        sub = {}
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            # 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            if state == 0:
                stk.append((node, 1))
                stk.append((node.right, 0))
                stk.append((node.left, 0))
                continue
            l = sub[id(node.left)] if node.left is not None else 0
            r = sub[id(node.right)] if node.right is not None else 0
            s = l + r + node.val
            cnt[s] += 1
            sub[id(node)] = s
        if not cnt:
            return []
        mx = max(cnt.values())
        return [k for k, v in cnt.items() if v == mx]

Solution = SolutionV1
