# LeetCode 530 · 二叉搜索树的最小绝对差 / Minimum Absolute Difference in BST · Easy
# 配套笔记  ../LT_0530_二叉树与多叉树_二叉搜索树的最小绝对差.md
# 最小差只需比较中序相邻值。
# 手算样例 1（参数列表 → 参考结果）  [[4,2,6,1,3]] → 1
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #249
# https://leetcode.cn/problems/minimum-absolute-difference-in-bst/
# 中序遍历、显式栈中序遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0530.Minimum%20Absolute%20Difference%20in%20BST/README.md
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

# 解法 1 · 中序遍历
# 任意两点差的最小值，在无序树上要比较所有点对。BST 的中序是递增序列，最小差只可能出现在相邻两项之间。 中序遍历时维护前驱，用当前值减前驱更新答案。前驱初值取负无穷，避免第一个节点参与减法。一次中序即可。 题目需要我们求任意两个节点值之间的最小差值，而二叉搜索树的中序遍历是一个递增序列，因此我们只需要求中序遍历中相邻两个节点值之间的最小差值即可。 我们可以使用递归的方法来实现中序遍历，过程中用一个变量 $pre$ 来保存前一个节点的值，这样我们就可以在遍历的过程中求出相邻两个节点值之间的最小差值。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0530.Minimum%20Absolute%20Difference%20in%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def getMinimumDifference(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left)
            nonlocal pre, ans
            # 3. ans 是滚动维护的历史最小值。新候选 root.val - pre 不能改进时保留原值。
            ans = min(ans, root.val - pre)
            pre = root.val
            dfs(root.right)

        pre = -inf
        ans = inf
        dfs(root)
        return ans

# 解法 2 · 显式栈中序遍历
# 任意两点差的最小值，在无序树上要比较所有点对。二叉搜索树的中序是递增序列，最小差只可能出现在相邻两项之间。先递归中序、用当前值减去前驱，在较短的树上是对的。 结点个数可达 $10^4$。左链使这次中序按结点个数递归，调用栈会溢出。 每个结点只需要前一个值，不需要子树的返回值，只要先走完左子树、再看自己、再走右子树。 因此用显式栈做中序遍历。进入结点时压入退出标记和左孩子；退出时用当前值减去前驱更新答案，再压入右孩子。前驱初值取负无穷，第一个结点不会成为答案。 题目要求任意两个结点值的最小差。二叉搜索树的中序遍历是递增序列，所以最小差只会出现在中序相邻的两个值之间。 我们用显式栈完成这次中序遍历，并用 $pre$ 保存前一个结点的值，初值为负无穷。进入结点时压入退出标记和左孩子；退出时用当前值减去 $pre$ 更新答案，然后把 $pre$ 改成当前值，再压入右孩子。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉搜索树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0530.Minimum%20Absolute%20Difference%20in%20BST/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def getMinimumDifference(self, root: Optional[TreeNode]) -> int:
        pre = -inf
        ans = inf
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            if state == 0:
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            # 2. ans 是滚动维护的历史最小值。新候选 node.val - pre 不能改进时保留原值。
            ans = min(ans, node.val - pre)
            pre = node.val
            stk.append((node.right, 0))
        return ans

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-absolute-difference-in-bst.cpp
# Time:  O(n)
# Space: O(h)

class SolutionV3(object):
    def getMinimumDifference(self, root):
        """
        :type root: TreeNode
        :rtype: int
        """
        def inorderTraversal(root, prev, result):
            if not root:
                return (result, prev)

            result, prev = inorderTraversal(root.left, prev, result)
            # result 是滚动维护的历史最小值。新候选 root.val - prev.val 不能改进时保留原值。
            if prev: result = min(result, root.val - prev.val)
            return inorderTraversal(root.right, root, result)

        return inorderTraversal(root, None, float("inf"))[0]

