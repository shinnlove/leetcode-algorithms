# LeetCode 1110 · 删点成林 / Delete Nodes And Return Forest · Medium
# 配套笔记  ../LT_1110_二叉树与多叉树_删点成林.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7],[3,5]] → [[1,2,null,4],[6],[7]]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #572
# https://leetcode.cn/problems/delete-nodes-and-return-forest/
# DFS、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1110.Delete%20Nodes%20And%20Return%20Forest/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-nodes-and-return-forest.cpp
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

# 解法 1 · DFS
# 删除若干结点后，原树裂成森林；新根是「自身未删，且父结点被删（或本为原根）」的结点。后序 DFS 先处理完左右子树，再决定当前结点是否删除：若删除，则仍然存活的孩子各自成为新树的根。 待删集合放入哈希表，判断为期望常数时间。根若未被删除，最后再加入答案。 我们先用哈希表或者一个长度为 $1001$ 的数组 $s$ 记录所有需要删除的节点。 接下来，设计一个函数 $dfs(root)$，它会返回以 $root$ 为根的子树中，删除所有需要删除的节点后的树的根节点。函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，那么我们返回空； - 否则，我们递归执行 $dfs(root.left)$ 和 $dfs(root.right)$，并将返回值分别赋给 $root.left$ 和 $root.right$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1110.Delete%20Nodes%20And%20Return%20Forest/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def delNodes(
        self, root: Optional[TreeNode], to_delete: list[int]
    ) -> list[TreeNode]:
        def dfs(root: Optional[TreeNode]) -> Optional[TreeNode]:
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return None
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root.left, root.right = dfs(root.left), dfs(root.right)
            if root.val not in s:
                return root
            if root.left:
                ans.append(root.left)
            if root.right:
                ans.append(root.right)
            return None

        # 3. 样例 1 中的一步  to_delete=[3,5] → s={3,5}。
        s = set(to_delete)
        ans = []
        if dfs(root):
            ans.append(root)
        return ans

# 解法 2 · 哈希集合
# 时间 O(n)，辅助 O(h + d), d is the number of to_delete
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-nodes-and-return-forest.cpp
# Time:  O(n)
# Space: O(h + d), d is the number of to_delete

# Definition for a binary tree node.
class TreeNodeV2(object):
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None

        
class SolutionV2(object):
    def delNodes(self, root, to_delete):
        """
        :type root: TreeNodeV2
        :type to_delete: List[int]
        :rtype: List[TreeNodeV2]
        """
        def delNodesHelper(to_delete_set, root, is_root, result):
            if not root:
                return None
            is_deleted = root.val in to_delete_set
            if is_root and not is_deleted:
                result.append(root)
            root.left = delNodesHelper(to_delete_set, root.left, is_deleted, result)
            root.right = delNodesHelper(to_delete_set, root.right, is_deleted, result)
            return None if is_deleted else root
        
        result = []
        to_delete_set = set(to_delete)
        delNodesHelper(to_delete_set, root, True, result)
        return result

Solution = SolutionV1
