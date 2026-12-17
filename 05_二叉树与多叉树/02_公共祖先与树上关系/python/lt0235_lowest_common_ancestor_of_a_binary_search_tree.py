# LeetCode 235 · 二叉搜索树的最近公共祖先 / Lowest Common Ancestor of a Binary Search Tree · Medium
# 配套笔记  ../LT_0235_二叉树与多叉树_二叉搜索树的最近公共祖先.md
# BST 可借助值域判断分叉点。
# 手算样例 1（参数列表 → 参考结果）  [[6,2,8,0,4,7,9,null,null,3,5],2,8] → 6
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #342
# https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-search-tree/
# 迭代、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0235.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Search%20Tree/README.md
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

# 解法 1 · 迭代
# BST 上 $p,q$ 的 LCA 必落在二者值之间的分岔点。从根下行：二者都小于当前结点则走左，都大于则走右，否则当前即为分岔。 迭代即可，无需递归栈。 我们从根节点开始遍历，如果当前节点的值小于 $p$ 和 $q$ 的值，说明 $p$ 和 $q$ 应该在当前节点的右子树，因此将当前节点移动到右子节点；如果当前节点的值大于 $p$ 和 $q$ 的值，说明 $p$ 和 $q$ 应该在当前节点的左子树，因此将当前节点移动到左子节点；否则说明当前节点就是 $p$ 和 $q$ 的最近公共祖先，返回当前节点即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0235.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV1:
    def lowestCommonAncestor(
        self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode'
    ) -> 'TreeNode':
        while 1:
            if root.val < min(p.val, q.val):
                root = root.right
            elif root.val > max(p.val, q.val):
                root = root.left
            else:
                return root

# 解法 2 · 递归
# 同一分岔规则也可写成递归：若 $p,q$ 都在左（或右）则递归该侧，否则返回当前根。逻辑与迭代相同，实现更短。 我们也可以使用递归的方法来解决这个问题。 我们首先判断当前节点的值是否小于 $p$ 和 $q$ 的值，如果是，则递归遍历右子树；如果当前节点的值大于 $p$ 和 $q$ 的值，如果是，则递归遍历左子树；否则说明当前节点就是 $p$ 和 $q$ 的最近公共祖先，返回当前节点即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0235.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV2:
    def lowestCommonAncestor(
        self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode'
    ) -> 'TreeNode':
        if root.val < min(p.val, q.val):
            return self.lowestCommonAncestor(root.right, p, q)
        if root.val > max(p.val, q.val):
            return self.lowestCommonAncestor(root.left, p, q)
        return root

Solution = SolutionV1



# 解法 3 · 排序
# 时间 O(h)，辅助 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lowest-common-ancestor-of-a-binary-search-tree.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV3(object):
    # @param {TreeNode} root
    # @param {TreeNode} p
    # @param {TreeNode} q
    # @return {TreeNode}
    def lowestCommonAncestor(self, root, p, q):
        s, b = sorted([p.val, q.val])
        while not s <= root.val <= b:
            # Keep searching since root is outside of [s, b].
            root = root.left if s <= root.val else root.right
        # s <= root.val <= b.
        return root

