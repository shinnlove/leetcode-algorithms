# LeetCode 701 · 二叉搜索树中的插入操作 / Insert into a Binary Search Tree · Medium
# 配套笔记  ../LT_0701_二叉树与多叉树_二叉搜索树中的插入操作.md
# 沿搜索路径插入。
# 手算样例 1（参数列表 → 参考结果）  [[4,2,7,1,3],5] → [4,2,7,1,3,5]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #456
# https://leetcode.cn/problems/insert-into-a-binary-search-tree/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0701.Insert%20into%20a%20Binary%20Search%20Tree/README.md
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
# 需要在二叉搜索树中插入一个尚未出现的值，并返回新的根。节点数不超过 $10^4$，任意正确的插入路径都可以通过。 插入位置由 BST 的有序性唯一确定：沿比较路径走到空位，在该处挂上新节点即可，无需旋转或重构。空树则新节点自身即为根。 因此按当前值与 $val$ 的大小递归进入左或右子树，并把返回的子树根接回当前节点。最坏沿一条链下降，时间与栈空间均为 $O(n)$。 如果根节点为空，我们直接创建一个新节点，值为 $val$，并返回。 如果根节点的值大于 $val$，我们递归地将 $val$ 插入到左子树中，并将左子树的根节点更新为返回后的根节点。 如果根节点的值小于 $val$，我们递归地将 $val$ 插入到右子树中，并将右子树的根节点更新为返回后的根节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0701.Insert%20into%20a%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def insertIntoBST(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return TreeNode(val)
        if root.val > val:
            # 2. 样例 1 中的一步  root.left=None, root=节点(7), val=5 → root.left=节点(5)。
            root.left = self.insertIntoBST(root.left, val)
        else:
            root.right = self.insertIntoBST(root.right, val)
        return root

Solution = SolutionV1
