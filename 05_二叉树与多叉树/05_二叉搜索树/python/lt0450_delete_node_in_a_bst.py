# LeetCode 450 · 删除二叉搜索树中的节点 / Delete Node in a BST · Medium
# 配套笔记  ../LT_0450_二叉树与多叉树_删除二叉搜索树中的节点.md
# 删除双子节点时用前驱或后继替代。
# 手算样例 1（参数列表 → 参考结果）  [[5,3,6,2,4,null,7],3] → [5,4,6,2,null,null,7]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #165
# https://leetcode.cn/problems/delete-node-in-a-bst/
# 递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0450.Delete%20Node%20in%20a%20BST/README.md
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
# BST 删除要保持中序有序。找到目标后，若只有一侧孩子则提升该孩子；两侧都在时，需选一个后继或前驱顶替。 按大小关系递归进入左或右。命中后：无左返右、无右返左；否则把整棵左子树挂到右子树最左结点的左侧，再返回右子树。 右子树的最左结点是中序后继，其左孩子为空，挂上原左子树后中序仍然有序，且只需一次下行。 二叉搜索树有以下性质： 1. 若任意节点的左子树不空，则左子树上所有节点的值均小于它的根节点的值； 1. 若任意节点的右子树不空，则右子树上所有节点的值均大于它的根节点的值； 1. 任意节点的左、右子树也分别为二叉搜索树。
# 时间复杂度 O(H)。其中 H 是树的高度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0450.Delete%20Node%20in%20a%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return None
        if root.val > key:
            root.left = self.deleteNode(root.left, key)
            return root
        if root.val < key:
            root.right = self.deleteNode(root.right, key)
            return root
        if root.left is None:
            return root.right
        if root.right is None:
            return root.left
        # 2. 样例 1 中的一步  root.right=节点(4), root=节点(3) → node=节点(4)。
        node = root.right
        while node.left:
            node = node.left
        node.left = root.left
        root = root.right
        return root

Solution = SolutionV1
