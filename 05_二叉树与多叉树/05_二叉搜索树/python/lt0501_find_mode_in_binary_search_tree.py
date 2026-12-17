# LeetCode 501 · 二叉搜索树中的众数 / Find Mode in Binary Search Tree · Easy
# 配套笔记  ../LT_0501_二叉树与多叉树_二叉搜索树中的众数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,null,2,2]] → [2]
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #582
# https://leetcode.cn/problems/find-mode-in-binary-search-tree/
# 题解实现、显式栈中序遍历、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0501.Find%20Mode%20in%20Binary%20Search%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/501.%20Find%20Mode%20in%20Binary%20Search%20Tree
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

# 解法 1 · 中序统计相同值的连续段
# 众数即出现次数最多的值。若先遍历整棵树再哈希计数，时间和空间均为 $O(n)$，在 $n ≤ 10^4$ 时可以接受，但没有用到二叉搜索树的有序性。 中序遍历得到的是非降序列，相同值必然相邻。因此只需在中序过程中维护前驱、当前连续次数与历史最大次数：次数更大则重置答案，次数持平则追加。一遍中序即可在 $O(h)$ 额外空间内收集全部众数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0501.Find%20Mode%20in%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def findMode(self, root: TreeNode) -> list[int]:
        def dfs(root):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            nonlocal mx, prev, ans, cnt
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left)
            cnt = cnt + 1 if prev == root.val else 1
            if cnt > mx:
                # 3. 样例 1 中的一步  root.val=1, root=节点(1) → ans=[1]。
                ans = [root.val]
                mx = cnt
            elif cnt == mx:
                ans.append(root.val)
            prev = root.val
            # 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.right)

        prev = None
        mx = cnt = 0
        ans = []
        dfs(root)
        return ans

# 解法 2 · 显式栈中序遍历
# 众数是出现次数最多的值。先遍历整棵树再哈希计数，在 $n ≤ 10^4$ 时时间够用，但没有用到二叉搜索树的有序性。 中序会先走进左孩子。一条长度为 $10^4$ 的链按结点个数递归，调用栈会溢出。 中序得到的是非降序列，相同值必然相邻。因此只需要前一个值、当前连续次数和历史最大次数，不必等子树返回。 用显式栈做中序遍历。进入结点时压入退出标记和左孩子；退出时按连续次数更新答案，再压入右孩子。次数更大就重置答案，次数持平就追加。 二叉搜索树的中序遍历是非降序列，相同的值必然相邻。我们用显式栈完成这次中序遍历，并维护前一个值、当前连续次数和历史最大次数。进入结点时压入退出标记和左孩子；退出时，若当前值与前一个值相同则连续次数加一，否则置为 $1$。连续次数超过历史最大次数时重置答案，相等时把当前值追加进答案，然后压入右孩子。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0501.Find%20Mode%20in%20Binary%20Search%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def findMode(self, root: TreeNode) -> list[int]:
        prev = None
        mx = cnt = 0
        ans = []
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            # 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            if state == 0:
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            cnt = cnt + 1 if prev == node.val else 1
            if cnt > mx:
                ans = [node.val]
                mx = cnt
            elif cnt == mx:
                ans.append(node.val)
            prev = node.val
            stk.append((node.right, 0))
        return ans

# 解法 3 · 逐项维护状态
# 时间 O(n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/501.%20Find%20Mode%20in%20Binary%20Search%20Tree
class SolutionV3:
  def findMode(self, root: TreeNode | None) -> list[int]:
    self.ans = []
    self.pred = None
    self.count = 0
    self.maxCount = 0

    def updateCount(root: TreeNode | None) -> None:
      if self.pred and self.pred.val == root.val:
        self.count += 1
      else:
        self.count = 1

      if self.count > self.maxCount:
        self.maxCount = self.count
        self.ans = [root.val]
      elif self.count == self.maxCount:
        self.ans.append(root.val)

      self.pred = root

    def inorder(root: TreeNode | None) -> None:
      if not root:
        return

      inorder(root.left)
      updateCount(root)
      inorder(root.right)

    inorder(root)
    return self.ans

Solution = SolutionV1
