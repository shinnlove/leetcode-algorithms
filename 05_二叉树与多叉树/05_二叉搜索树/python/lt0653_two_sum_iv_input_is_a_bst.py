# LeetCode 653 · 两数之和 IV - 输入二叉搜索树 / Two Sum IV - Input is a BST · Easy
# 配套笔记  ../LT_0653_二叉树与多叉树_两数之和_IV_-_输入二叉搜索树.md
# BST 中序有序后复用两数之和。
# 手算样例 1（参数列表 → 参考结果）  [[5,3,6,2,4,null,7],9] → true
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #413
# https://leetcode.cn/problems/two-sum-iv-input-is-a-bst/
# 哈希表 + DFS、哈希表 + BFS、哈希表 + 显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0653.Two%20Sum%20IV%20-%20Input%20is%20a%20BST/README.md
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
# 在 BST 中找两数之和为 $k$。中序后双指针可以，但要先收集全部值。 遍历时用集合记下已访节点，若 $k-val$ 已出现则成功。不必利用 BST 序，一次 DFS 即可。 DFS 遍历二叉搜索树，对于每个节点，判断 `k - node.val` 是否在哈希表中，如果在，则返回 `true`，否则将 `node.val` 加入哈希表中。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0653.Two%20Sum%20IV%20-%20Input%20is%20a%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def findTarget(self, root: Optional[TreeNode], k: int) -> bool:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return False
            if k - root.val in vis:
                return True
            vis.add(root.val)
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root.left) or dfs(root.right)

        vis = set()
        return dfs(root)

# 解法 2 · 哈希表 + BFS
# 方法一递归。层序 BFS 配同一集合，判定逻辑不变，只是改成迭代。 与方法一类似，只是使用 BFS 遍历二叉搜索树。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0653.Two%20Sum%20IV%20-%20Input%20is%20a%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def findTarget(self, root: Optional[TreeNode], k: int) -> bool:
        q = deque([root])
        vis = set()
        while q:
            # 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                node = q.popleft()
                if k - node.val in vis:
                    return True
                vis.add(node.val)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
        return False

# 解法 3 · 哈希表 + 显式栈
# 在二叉搜索树里找两个结点，值之和为 $k$。先中序收集再双指针可以，但要额外存下全部值。遍历时用集合记下已经见过的值，遇到 $k$ 减去当前值就成功。较短的树上一次深度优先即可，也不必利用二叉搜索树的顺序。 结点个数可达 $10^4$。左链使这次遍历按结点个数递归，调用栈会溢出。 每个结点只依赖已经访问过的值，不需要先算完子树再返回。先看自己，再看左右孩子，判定不变。 因此用显式栈做深度优先。弹出结点时先查 $k$ 减去当前值，再把当前值放进集合，然后压入右孩子和左孩子。集合只属于这一次调用。 我们用哈希表记录已经访问的结点值，并用显式栈做深度优先遍历。弹出一个结点时，若 $k$ 减去当前值已经在表中，则返回 $true$；否则把当前值放入表中，再把非空的右孩子和左孩子压栈。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0653.Two%20Sum%20IV%20-%20Input%20is%20a%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV3:
    def findTarget(self, root: Optional[TreeNode], k: int) -> bool:
        vis = set()
        stk = []
        if root is not None:
            stk.append(root)
        while stk:
            node = stk.pop()
            if k - node.val in vis:
                return True
            vis.add(node.val)
            if node.right is not None:
                stk.append(node.right)
            if node.left is not None:
                stk.append(node.left)
        return False

Solution = SolutionV1
