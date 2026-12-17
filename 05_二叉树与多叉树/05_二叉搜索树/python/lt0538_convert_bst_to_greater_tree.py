# LeetCode 538 · 把二叉搜索树转换为累加树 / Convert BST to Greater Tree · Medium
# 配套笔记  ../LT_0538_二叉树与多叉树_把二叉搜索树转换为累加树.md
# 手算样例 2（参数列表 → 参考结果）  [[0,null,1]] → [1,null,1]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #693
# https://leetcode.cn/problems/convert-bst-to-greater-tree/
# 递归、Morris 遍历、显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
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
# 把每个节点改成「不小于它的所有值之和」。BST 中这些值正好是反中序（右-根-左）已经走过的节点。 反中序累加到 $s$，再写回当前节点。右子树先于左子树处理，保证用到的都是更大的键。一次遍历完成。 按照“右根左”的顺序，递归遍历二叉搜索树，累加遍历到的所有节点值到 $s$ 中，然后每次赋值给对应的 `node` 节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def convertBST(self, root: TreeNode) -> TreeNode:
        def dfs(root):
            nonlocal s
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right)
            s += root.val
            root.val = s
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left)

        s = 0
        dfs(root)
        return root

# 解法 2 · Morris 遍历
# 递归反中序需要 $O(h)$ 栈。Morris 用右子树的最左空指针暂存后继，把递归栈省掉。 向右走时穿线，回到节点时累加并写回，再拆线向左。访问顺序仍是右-根-左，语义与方法一相同，额外空间为常数。 定义 s 表示二叉搜索树节点值累加和。遍历二叉树节点： 1. 若当前节点 root 的右子树为空，将当前节点值添加至 s 中，更新当前节点值为 s，并将当前节点更新为 `root.left`。 2. 若当前节点 root 的右子树不为空，找到右子树的最左节点 next（也即是 root 节点在中序遍历下的后继节点）： - 若后继节点 next 的左子树为空，将后继节点的左子树指向当前节点 root，并将当前节点更新为 `root.right`。 - 若后继节点 next 的左子树不为空，将当前节点值添加 s 中，更新当前节点值为 s，然后将后继节点左子树指向空（即解除 next 与 root 的指向关系），并将当前节点更新为 `root.left`。
# Morris 遍历无需使用栈，时间复杂度 O(n)，空间复杂度为 O(1)。核心思想是：
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def convertBST(self, root: TreeNode) -> TreeNode:
        s = 0
        node = root
        while root:
            if root.right is None:
                # 本轮对 s 的贡献是 root.val。手推时保留累加前后的两个值，检查是否多算了一次。
                s += root.val
                root.val = s
                root = root.left
            else:
                next = root.right
                while next.left and next.left != root:
                    next = next.left
                if next.left is None:
                    next.left = root
                    root = root.right
                else:
                    s += root.val
                    root.val = s
                    next.left = None
                    root = root.left
        return node

# 解法 3 · 显式栈
# 把每个结点改成不小于它的所有值之和。二叉搜索树里这些值正好是反中序（右、根、左）已经走过的结点。先递归走右子树再写回，在较短的树上是对的。 结点个数可达 $10^4$。右链使这次遍历按结点个数递归，调用栈会溢出。 累加和只依赖已经访问过的更大的键，每个结点不需要子树的返回值，只要先处理右孩子、再改自己、再处理左孩子。 因此用显式栈做反中序。进入结点时压入退出标记和右孩子；退出时把当前值累加进 $s$ 并写回，再压入左孩子。 我们用显式栈按“右、根、左”的顺序遍历二叉搜索树。进入结点时压入退出标记和右孩子；退出时把结点值累加到 $s$，再把 $s$ 写回该结点，然后压入左孩子。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0538.Convert%20BST%20to%20Greater%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def convertBST(self, root: TreeNode) -> TreeNode:
        s = 0
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            if state == 0:
                stk.append((node, 1))
                stk.append((node.right, 0))
                continue
            # 2. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
            s += node.val
            node.val = s
            stk.append((node.left, 0))
        return root

Solution = SolutionV1
