# LeetCode 2196 · 根据描述创建二叉树 / Create Binary Tree From Descriptions · Medium
# 配套笔记  ../LT_2196_二叉树与多叉树_根据描述创建二叉树.md
# 手算样例 1（参数列表 → 参考结果）  [[[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]] → [50,20,80,15,17,19]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #628
# https://leetcode.cn/problems/create-binary-tree-from-descriptions/
# 哈希表、哈希集合、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2196.Create%20Binary%20Tree%20From%20Descriptions/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2196.%20Create%20Binary%20Tree%20From%20Descriptions
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/283/c/2196.md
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

# 解法 1 · 哈希表
# 描述给出每条父—子边及左右，需还原二叉树。结点值唯一，父结点可能尚未出现，需按需创建。根是唯一没有作为孩子出现的结点。 哈希表按值存结点，集合记录所有孩子。扫一遍描述连边，再用结点键集减去孩子集得到根。 时间和空间均为描述条数的线性。 我们可以用一个哈希表 $nodes$ 来存储所有节点，其中键为节点的值，值为节点本身，用一个集合 $children$ 来存储所有的子节点。 遍历 $descriptions$，对于每个描述 $[parent, child, isLeft]$，如果 $parent$ 不在 $nodes$ 中，我们就将 $parent$ 加入 $nodes$，并初始化一个值为 $parent$ 的节点。如果 $child$ 不在 $nodes$ 中，我们就将 $child$ 加入 $nodes$，并初始化一个值为 $child$ 的节点。然后我们将 $child$ 加入 $children$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 descriptions 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2196.Create%20Binary%20Tree%20From%20Descriptions/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def createBinaryTree(self, descriptions: list[list[int]]) -> Optional[TreeNode]:
        nodes = defaultdict(TreeNode)
        children = set()
        for parent, child, isLeft in descriptions:
            if parent not in nodes:
                # 样例 1 中的一步  parent=20 → nodes[20]=节点(20)。
                nodes[parent] = TreeNode(parent)
            if child not in nodes:
                nodes[child] = TreeNode(child)
            children.add(child)
            if isLeft:
                nodes[parent].left = nodes[child]
            else:
                nodes[parent].right = nodes[child]
        root = (set(nodes.keys()) - children).pop()
        return nodes[root]

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2196.%20Create%20Binary%20Tree%20From%20Descriptions
class SolutionV2:
  def createBinaryTree(self, descriptions: list[list[int]]) -> TreeNode | None:
    children = set()
    valToNode = {}

    for p, c, isLeft in descriptions:
      parent = valToNode.setdefault(p, TreeNode(p))
      child = valToNode.setdefault(c, TreeNode(c))
      if isLeft:
        parent.left = child
      else:
        parent.right = child
      children.add(c)

    root = (set(valToNode) - set(children)).pop()
    return valToNode[root]

# 解法 3 · 优化前
# 把树上每个值异或一遍，再把所有儿子 $child_i$ 异或一遍。由于同一个值异或两次等于 $0$，所以最终异或和恰好等于根节点的值。 这个技巧来自 136. 只出现一次的数字，请看 我的题解。
# 时间复杂度：O(n)，其中 n 是 descriptions 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/283/c/2196.md
class SolutionV3:
    def createBinaryTree(self, descriptions: List[List[int]]) -> Optional[TreeNode]:
        nodes = {}  # val -> TreeNode
        root = 0

        for x, y, is_left in descriptions:
            if x not in nodes:
                nodes[x] = TreeNode(x)
                root ^= x
            if y not in nodes:
                nodes[y] = TreeNode(y)
                root ^= y
            if is_left:
                nodes[x].left = nodes[y]
            else:
                nodes[x].right = nodes[y]
            root ^= y

        return nodes[root]

Solution = SolutionV1
