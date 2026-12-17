# LeetCode 863 · 二叉树中所有距离为 K 的结点 / All Nodes Distance K in Binary Tree · Medium
# 配套笔记  ../LT_0863_二叉树与多叉树_二叉树中所有距离为_K_的结点.md
# 加父边后做距离 K 的图遍历。
# 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,2] → [7,4,1]
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #202
# https://leetcode.cn/problems/all-nodes-distance-k-in-binary-tree/
# DFS + 哈希表、DFS、哈希计数、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-nodes-distance-k-in-binary-tree.cpp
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

# 解法 1 · DFS + 哈希表
# 在二叉树中找与 $target$ 距离为 $k$ 的结点。只有向下的孩子指针时，无法走向父结点。结点至多 $500$ 个，可先建父指针再从 $target$ 向外走 $k$ 步。 第一次 DFS 记下每个结点的父亲，第二次从 $target$ 向左、右、父三向扩展，避开来路，深度为 $0$ 时收集结点。 我们先用 DFS 遍历整棵树，将每个节点的父节点保存到哈希表 $g$ 中。 接下来，我们再次用 DFS，从 $target$ 出发，向上向下搜索距离为 $k$ 的节点，添加到结果数组中。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class SolutionV1:
    def distanceK(self, root: TreeNode, target: TreeNode, k: int) -> list[int]:
        def dfs(root, fa):
            # 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if root is None:
                return
            g[root] = fa
            # 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root.left, root)
            dfs(root.right, root)

        def dfs2(root, fa, k):
            if root is None:
                return
            if k == 0:
                # 3. 样例 1 中的一步  root.val=7, root=节点(7), ans=[] → ans=[7]。
                ans.append(root.val)
                return
            for nxt in (root.left, root.right, g[root]):
                if nxt != fa:
                    dfs2(nxt, root, k - 1)

        g = {}
        dfs(root, None)
        ans = []
        dfs2(target, None, k)
        return ans

# 解法 2 · DFS、哈希计数、哈希集合
# 以 dfs(parent, child, neighbors) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 我们先用 DFS 遍历整棵树，将每个节点的父节点保存到哈希表 $g$ 中。 接下来，我们再次用 DFS，从 $target$ 出发，向上向下搜索距离为 $k$ 的节点，添加到结果数组中。
# ；时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-nodes-distance-k-in-binary-tree.cpp
# Time:  O(n)
# Space: O(n)

import collections


class SolutionV2(object):
    def distanceK(self, root, target, K):
        """
        :type root: TreeNode
        :type target: TreeNode
        :type K: int
        :rtype: List[int]
        """
        def dfs(parent, child, neighbors):
            if not child:
                return
            if parent:
                neighbors[parent.val].append(child.val)
                neighbors[child.val].append(parent.val)
            dfs(child, child.left, neighbors)
            dfs(child, child.right, neighbors)

        neighbors = collections.defaultdict(list)
        dfs(None, root, neighbors)
        bfs = [target.val]
        lookup = set(bfs)
        for _ in range(K):
            bfs = [nei for node in bfs
                   for nei in neighbors[node]
                   if nei not in lookup]
            lookup |= set(bfs)
        return bfs

Solution = SolutionV1
