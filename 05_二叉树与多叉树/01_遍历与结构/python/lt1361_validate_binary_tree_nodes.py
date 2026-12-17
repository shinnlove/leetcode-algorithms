# LeetCode 1361 · 验证二叉树 / Validate Binary Tree Nodes · Medium
# 配套笔记  ../LT_1361_二叉树与多叉树_验证二叉树.md
# 手算样例 1（参数列表 → 参考结果）  [4,[1,-1,3,-1],[2,-1,-1,-1]] → true
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1224
# https://leetcode.cn/problems/validate-binary-tree-nodes/
# 并查集、入度统计 + BFS、深度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-binary-tree-nodes.md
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

# 解法 1 · 并查集
# 左右孩子数组描述 $n$ 个节点，判断是否恰为一棵二叉树。非法情形是多父、成环或不止一个连通块。并查集在连边时检测：孩子已有父、或两端已连通（成环）则失败；成功则合并并减少分量。最后分量必须为 $1$。
# 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为节点个数，而 α(n) 为阿克曼函数的反函数，即反阿克曼函数，其值小于 5。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
class SolutionV1:
    def validateBinaryTreeNodes(
        self, n: int, leftChild: list[int], rightChild: list[int]
    ) -> bool:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        p = list(range(n))
        # 2. 样例 1 中的一步  n=4 → vis=[False,False,False,False]。
        vis = [False] * n
        for i, (a, b) in enumerate(zip(leftChild, rightChild)):
            for j in (a, b):
                if j != -1:
                    if vis[j] or find(i) == find(j):
                        return False
                    p[find(i)] = find(j)
                    # 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[j] = True
                    n -= 1
        return n == 1

# 解法 2 · 入度统计 + BFS
# 并查集要维护父标记与分量。改为先数入度：没有入度 $0$ 则无根；有则从该根 BFS，遇已访问孩子说明多父或环，最后访问数须等于 $n$。无需并查数组。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
class SolutionV2:
    def validateBinaryTreeNodes(
        self, n: int, leftChild: list[int], rightChild: list[int]
    ) -> bool:
        indeg = [0] * n
        for c in chain(leftChild, rightChild):
            if c != -1:
                indeg[c] += 1
        root = next((i for i, x in enumerate(indeg) if x == 0), -1)
        if root == -1:
            return False
        q = deque([root])
        vis = {root}
        while q:
            i = q.popleft()
            for j in (leftChild[i], rightChild[i]):
                if j != -1:
                    if j in vis:
                        return False
                    vis.add(j)
                    q.append(j)
        return len(vis) == n

# 解法 3 · 深度优先搜索
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# A valid binary tree must have exactly one root (a node with no parent), every other node must have exactly one parent, and all nodes must be reachable from the root without cycles. The key insight is that we can identify the root as the only node that never appears as a child, then use DFS to verify that we can reach all n nodes without revisiting any node.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-binary-tree-nodes.md
class SolutionV3:
    def validateBinaryTreeNodes(self, n: int, leftChild: List[int], rightChild: List[int]) -> bool:
        hasParent = set(leftChild + rightChild)
        hasParent.discard(-1)
        if len(hasParent) == n:
            return False

        root = -1
        for i in range(n):
            if i not in hasParent:
                root = i
                break

        visit = set()
        def dfs(i):
            if i == -1:
                return True
            if i in visit:
                return False
            visit.add(i)
            return dfs(leftChild[i]) and dfs(rightChild[i])

        return dfs(root) and len(visit) == n

Solution = SolutionV1
