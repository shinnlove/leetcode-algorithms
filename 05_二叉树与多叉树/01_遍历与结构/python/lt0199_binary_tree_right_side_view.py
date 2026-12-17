# LeetCode 199 · 二叉树的右视图 / Binary Tree Right Side View · Medium
# 配套笔记  ../LT_0199_二叉树与多叉树_二叉树的右视图.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,5,null,4]] → [1,3,4]
# 自测  右视图按深度选最右节点。即使根有右孩子，更深一层的最右节点仍可能位于左子树。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #25
# https://leetcode.cn/problems/binary-tree-right-side-view/
# BFS、DFS、自底向上合并左右子树视图
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0199.Binary%20Tree%20Right%20Side%20View/README.md
# 本版依据题面条件独立编写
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
# 从右侧看，每层只看到最右边的节点。 $n≤ 100$。层序时先把右孩子入队，则队头就是该层最右节点，记下后即可扫完本层。不必事后再取每层末尾。 我们可以使用广度优先搜索，定义一个队列 $q$，将根节点放入队列中。每次从队列中取出当前层的所有节点，对于当前节点，我们先判断右子树是否存在，若存在则将右子树放入队列中；再判断左子树是否存在，若存在则将左子树放入队列中。这样每次取出队列中的第一个节点即为该层的右视图节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0199.Binary%20Tree%20Right%20Side%20View/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def rightSideView(self, root: Optional[TreeNode]) -> list[int]:
        ans = []
        # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if root is None:
            return ans
        # 2. 样例 1 中的一步  root=节点(1) → q=[节点(1)]。
        q = deque([root])
        while q:
            ans.append(q[0].val)
            # 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                if node.right:
                    q.append(node.right)
                if node.left:
                    q.append(node.left)
        return ans

# 解法 2 · DFS
# 方法一用队列。先递归右子树再左子树，并带上深度：某深度第一次到达时记下的就是该层最右节点，空间随高度而不是宽度。 使用 DFS 深度优先遍历二叉树，每次先遍历右子树，再遍历左子树，这样每层第一个遍历到的节点即为该层的右视图节点。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0199.Binary%20Tree%20Right%20Side%20View/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def rightSideView(self, root: Optional[TreeNode]) -> list[int]:
        def dfs(root: Optional[TreeNode], depth: int) -> None:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            if len(ans) == depth:
                ans.append(root.val)
            # 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right, depth + 1)
            dfs(root.left, depth + 1)

        ans = []
        dfs(root, 0)
        return ans

# 解法 3 · 自底向上合并左右子树视图
# 每个子树返回一份按相对深度排列的视图。右视图已覆盖的深度全部取右侧，只有左子树超出右子树高度的部分才要追加。
# 最坏时间 O(nh)，所有活动视图合计 O(n)，另有 O(h) 递归栈。
# 本版依据题面条件独立编写
class SolutionV3:
    def rightSideView(self, root):
        if not root: return []
        left = self.rightSideView(root.left)
        right = self.rightSideView(root.right)
        return [root.val] + right + left[len(right):]

Solution = SolutionV1
