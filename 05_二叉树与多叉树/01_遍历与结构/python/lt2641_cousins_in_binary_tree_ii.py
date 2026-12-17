# LeetCode 2641 · 二叉树的堂兄弟节点 II / Cousins in Binary Tree II · Medium
# 配套笔记  ../LT_2641_二叉树与多叉树_二叉树的堂兄弟节点_II.md
# 手算样例 1（参数列表 → 参考结果）  [[5,4,9,1,10,null,7]] → [0,0,0,7,7,null,11]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1166
# https://leetcode.cn/problems/cousins-in-binary-tree-ii/
# 两次 DFS、BFS、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2641.Cousins%20in%20Binary%20Tree%20II/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/102/c/README.md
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

# 解法 1 · 两次 DFS
# 每个节点要改成「同层节点值和减去自己与兄弟的和」。若对每个节点再扫一层， $n ≤ 10^5$ 会重复求和。同层总和只依赖深度，可先一次性求出。 第一次 DFS 累加各层和 $s[depth]$；第二次在父节点处用子层总和减去两兄弟的值写回。根没有堂兄弟，置 $0$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2641.Cousins%20in%20Binary%20Tree%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def replaceValueInTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def dfs1(root: Optional[TreeNode], depth: int):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if len(s) <= depth:
                # 2. 样例 1 中的一步  s=[] → s=[0]。
                s.append(0)
            s[depth] += root.val
            dfs1(root.left, depth + 1)
            dfs1(root.right, depth + 1)

        def dfs2(root: Optional[TreeNode], depth: int):
            sub = (root.left.val if root.left else 0) + (
                root.right.val if root.right else 0
            )
            depth += 1
            if root.left:
                root.left.val = s[depth] - sub
                dfs2(root.left, depth)
            if root.right:
                root.right.val = s[depth] - sub
                dfs2(root.right, depth)

        s = []
        dfs1(root, 0)
        root.val = 0
        dfs2(root, 0)
        return root

# 解法 2 · BFS
# 方法一用两次递归并保存全部层和。按层 BFS 时，当前层已在队列中，可先累加下一层节点值，再按父节点扣掉兄弟和写回，省去显式层和数组与第二遍 DFS。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2641.Cousins%20in%20Binary%20Tree%20II/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def replaceValueInTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        root.val = 0
        q = [root]
        while q:
            t = []
            s = 0
            for node in q:
                if node.left:
                    t.append(node.left)
                    # 1. 本轮对 s 的贡献是 node.left.val。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += node.left.val
                if node.right:
                    t.append(node.right)
                    # 2. 本轮对 s 的贡献是 node.right.val。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += node.right.val
            for node in q:
                sub = (node.left.val if node.left else 0) + (
                    node.right.val if node.right else 0
                )
                if node.left:
                    node.left.val = s - sub
                if node.right:
                    node.right.val = s - sub
            q = t
        return root

# 解法 3 · 逐项维护状态
# 下面代码用双数组实现 BFS，原理请看【基础算法精讲 13】。 请看【双周赛 102】 第三题。 下文将具有相同父节点的节点互称为兄弟节点。 对于一个节点 $x$ 来说，它的所有堂兄弟节点值的和，等于 $x$ 这一层的所有节点值之和减去 $x$ 及其兄弟节点的值之和。 比如示例 1： - $4$ 的左右儿子的节点值，都被更新成了 $7$，也就是左右儿子这一层的节点值之和 $1+10+7=18$，减去 $4$ 的左右儿子的节点值之和 $1+10=11$，得到 $7$。 - $9$ 的右儿子的节点值，被更新成了 $11$，也就是右儿子这一层的节点值之和 $1+10+7=18$，减去 $9$ 的右儿子的节点值 $7$，得到 $11$。 怎么实现呢？ 用 BFS 遍历二叉树，对于每一层： - 首先，遍历当前层的每个节点，通过节点的左右儿子，计算下一层的节点值之和 $nextLevelSum$。
# 时间复杂度：O(n)，其中 n 为二叉树的节点个数。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/102/c/README.md
class SolutionV3:
    def replaceValueInTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        root.val = 0
        q = [root]
        while q:
            tmp = q
            q = []

            # 计算下一层的节点值之和
            next_level_sum = 0
            for node in tmp:
                if node.left:
                    q.append(node.left)
                    next_level_sum += node.left.val
                if node.right:
                    q.append(node.right)
                    next_level_sum += node.right.val

            # 再次遍历，更新下一层的节点值
            for node in tmp:
                children_sum = (node.left.val if node.left else 0) + \
                               (node.right.val if node.right else 0)
                if node.left: node.left.val = next_level_sum - children_sum
                if node.right: node.right.val = next_level_sum - children_sum
        return root

Solution = SolutionV1
