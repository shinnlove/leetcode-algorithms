# LeetCode 1993 · 树上的操作 / Operations on Tree · Medium
# 配套笔记  ../LT_1993_数据结构设计_树上的操作.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1292
# https://leetcode.cn/problems/operations-on-tree/
# DFS、显式栈、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1993.Operations%20on%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/operations-on-tree.md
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
# 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 加锁、解锁是单点更新；升级要求自身与祖先均未锁、且子孙中至少一把锁，成功后解开全部子孙并锁住自身。 $n≤ 2000$，沿父链与 DFS 子孙均可接受。 数组记下锁的用户，邻接表存孩子。升级先爬父指针拒绝已锁祖先，再 DFS 解锁子孙并记录是否找到锁。
# 时间复杂度方面，初始化和 upgrade 函数的时间复杂度均为 O(n)，而 lock 和 unlock 函数的时间复杂度均为 O(1)。空间复杂度 O(n)。其中 n 是节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1993.Operations%20on%20Tree/README.md
class LockingTreeV1:
    def __init__(self, parent: list[int]):
        n = len(parent)
        self.locked = [-1] * n
        self.parent = parent
        self.children = [[] for _ in range(n)]
        for son, fa in enumerate(parent[1:], 1):
            self.children[fa].append(son)

    def lock(self, num: int, user: int) -> bool:
        if self.locked[num] == -1:
            self.locked[num] = user
            return True
        return False

    def unlock(self, num: int, user: int) -> bool:
        if self.locked[num] == user:
            self.locked[num] = -1
            return True
        return False

    def upgrade(self, num: int, user: int) -> bool:
        def dfs(x: int):
            nonlocal find
            for y in self.children[x]:
                if self.locked[y] != -1:
                    self.locked[y] = -1
                    find = True
                dfs(y)

        x = num
        while x != -1:
            if self.locked[x] != -1:
                return False
            x = self.parent[x]

        find = False
        dfs(num)
        if not find:
            return False
        self.locked[num] = user
        return True


# Your LockingTreeV1 object will be instantiated and called as such:
# obj = LockingTreeV1(parent)
# param_1 = obj.lock(num,user)
# param_2 = obj.unlock(num,user)
# param_3 = obj.upgrade(num,user)

# 解法 2 · 显式栈
# 加锁、解锁是单点更新。升级要求自身与祖先都没锁，并且子孙里至少有一把锁，成功后解开全部子孙再锁住自身。 $n≤ 2000$，祖先可以沿父亲指针向上走；若对子孙递归，链长达到 $1000$ 就会超出 Python 的递归上限。子孙是否上锁与顺序无关，只要每个孩子都被看过。因此升级在确认祖先未锁之后，用栈从当前节点的孩子开始展开：弹出节点时若它被锁就解开并记下找到过锁，再把它的孩子压入栈。至少解开过一把锁，才把当前节点锁给该用户。
# 时间复杂度方面，初始化和 upgrade 函数的时间复杂度均为 O(n)，而 lock 和 unlock 函数的时间复杂度均为 O(1)。空间复杂度 O(n)。其中 n 是节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1993.Operations%20on%20Tree/README.md
class LockingTreeV2:
    def __init__(self, parent: list[int]):
        n = len(parent)
        self.locked = [-1] * n
        self.parent = parent
        self.children = [[] for _ in range(n)]
        for son, fa in enumerate(parent[1:], 1):
            self.children[fa].append(son)

    def lock(self, num: int, user: int) -> bool:
        if self.locked[num] == -1:
            self.locked[num] = user
            return True
        return False

    def unlock(self, num: int, user: int) -> bool:
        if self.locked[num] == user:
            self.locked[num] = -1
            return True
        return False

    def upgrade(self, num: int, user: int) -> bool:
        x = num
        while x != -1:
            if self.locked[x] != -1:
                return False
            x = self.parent[x]

        find = False
        stk = list(self.children[num])
        while stk:
            x = stk.pop()
            if self.locked[x] != -1:
                self.locked[x] = -1
                find = True
            for y in self.children[x]:
                stk.append(y)
        if not find:
            return False
        self.locked[num] = user
        return True


# Your LockingTreeV2 object will be instantiated and called as such:
# obj = LockingTreeV2(parent)
# param_1 = obj.lock(num,user)
# param_2 = obj.unlock(num,user)
# param_3 = obj.upgrade(num,user)

# 解法 3 · 广度优先搜索
# This solution replaces the recursive `dfs` for the descendant traversal with an iterative BFS using a queue. The logic remains identical: `lock` and `unlock` are O(1) operations, while `upgrade` requires ancestor and descendant checks. BFS processes nodes level by level, which can be more cache-friendly in some cases and avoids potential stack overflow issues with very deep trees.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/operations-on-tree.md
class LockingTreeV3:

    def __init__(self, parent: List[int]):
        self.parent = parent
        self.child = [[] for _ in range(len(parent))]
        self.locked = [0] * len(parent)
        for node in range(1, len(parent)):
            self.child[parent[node]].append(node)

    def lock(self, num: int, user: int) -> bool:
        if self.locked[num]:
            return False
        self.locked[num] = user
        return True

    def unlock(self, num: int, user: int) -> bool:
        if self.locked[num] != user:
            return False
        self.locked[num] = 0
        return True

    def upgrade(self, num: int, user: int) -> bool:
        node = num
        while node != -1:
            if self.locked[node]:
                return False
            node = self.parent[node]

        lockedCount, q = 0, deque([num])
        while q:
            node = q.popleft()
            if self.locked[node]:
                self.locked[node] = 0
                lockedCount += 1
            q.extend(self.child[node])

        if lockedCount:
            self.locked[num] = user
            return True
        return False

LockingTree = LockingTreeV1
