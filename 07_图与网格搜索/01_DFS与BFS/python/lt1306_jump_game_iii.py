# LeetCode 1306 · 跳跃游戏 III / Jump Game III · Medium
# 配套笔记  ../LT_1306_图与网格搜索_跳跃游戏_III.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,3,0,3,1,2],5] → true
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1330
# https://leetcode.cn/problems/jump-game-iii/
# BFS、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1306.Jump%20Game%20III/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/169/c/1306.md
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
# 从 $start$ 每次跳到 $i \pm arr[i]$，询问能否到达值为 $0$ 的下标。 $n ≤ 5 × 10^4$，若对同一位置反复搜索，会在环上空转。每个下标最多进入一次队列即可判定可达性。 将问题看作有向图上的可达：出队时若值为 $0$ 则成功；否则把该格标为已访问（写入 $-1$），再把合法且未访问的两步入队。访问标记兼作剪枝，保证 $O(n)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1306.Jump%20Game%20III/README.md
class SolutionV1:
    def canReach(self, arr: list[int], start: int) -> bool:
        # 样例 1 中的一步  start=5 → q=[5]。
        q = deque([start])
        while q:
            i = q.popleft()
            if arr[i] == 0:
                return True
            x = arr[i]
            arr[i] = -1
            for j in (i + x, i - x):
                if 0 <= j < len(arr) and arr[j] >= 0:
                    q.append(j)
        return False

# 解法 2 · DFS
# 以 dfs(i + arr[i]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 用图论术语描述，问题等价于： - 给你一个 $n$ 个节点的有向图，节点编号从 $0$ 到 $n-1$。图中的边为 $i\to i+arr[i]$ 和 $i\to i-arr[i]$（如果节点存在）。 - 判断能否从起点 $start$ 出发，到达任意一个满足 $arr[i]=0$ 的节点 $i$。 从 $start$ 开始，DFS（或者 BFS）访问这张图。找到 $arr[i]=0$ 的节点 $i$ 时，返回 $true$。
# 时间复杂度：O(n)，其中 n 是 arr 的长度。图有 O(n) 个点，O(n) 条边，DFS 需要 O(n) 的时间。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/169/c/1306.md
class SolutionV2:
    def canReach(self, arr: list[int], start: int) -> bool:
        n = len(arr)
        vis = [False] * n

        def dfs(i: int) -> bool:
            if not 0 <= i < n or vis[i]:  # 出界，或者之前访问过（没找到）
                return False
            if arr[i] == 0:  # 找到了
                return True
            vis[i] = True  # 避免重复访问
            return dfs(i + arr[i]) or dfs(i - arr[i])

        return dfs(start)

Solution = SolutionV1



# 解法 3 · 广度优先搜索、哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-iii.cpp
# Time:  O(n)
# Space: O(n)

import collections


class SolutionV3(object):
    def canReach(self, arr, start):
        """
        :type arr: List[int]
        :type start: int
        :rtype: bool
        """
        q, lookup = collections.deque([start]), set([start])
        while q:
            i = q.popleft()
            if not arr[i]:
                return True
            for j in [i-arr[i], i+arr[i]]:
                if 0 <= j < len(arr) and j not in lookup:
                    lookup.add(j)
                    q.append(j) 
        return False
