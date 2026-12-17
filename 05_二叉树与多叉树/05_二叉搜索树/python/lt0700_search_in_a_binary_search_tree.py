# LeetCode 700 · 二叉搜索树中的搜索 / Search in a Binary Search Tree · Easy
# 配套笔记  ../LT_0700_二叉树与多叉树_二叉搜索树中的搜索.md
# 用大小关系只走一侧。
# 手算样例 1（参数列表 → 参考结果）  [[4,2,7,1,3],2] → [2,1,3]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #210
# https://leetcode.cn/problems/search-in-a-binary-search-tree/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0700.Search%20in%20a%20Binary%20Search%20Tree/README.md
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
# 题目要求返回值为 $val$ 的节点及其整棵子树。节点数不超过 $5000$，整树扫描在时间上可以接受，但会丢掉二叉搜索树「左小右大」这一结构。 若当前节点值已经等于目标，答案就是它本身；若更大，目标只可能在左子树，反之只可能在右子树。因此每次比较后只需进入一侧，不必同时展开两棵子树。 递归自然对应这一过程：空节点或命中则返回当前节点，否则按大小关系进入左或右。最坏仍可能走到一条链，时间与栈空间均为 $O(n)$。 我们判断当前节点是否为空或者当前节点的值是否等于目标值，如果是则返回当前节点。 否则，如果当前节点的值大于目标值，则递归搜索左子树，否则递归搜索右子树。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0700.Search%20in%20a%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def searchBST(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        # 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None or root.val == val:
            return root
        return (
            self.searchBST(root.left, val)
            if root.val > val
            else self.searchBST(root.right, val)
        )

Solution = SolutionV1
