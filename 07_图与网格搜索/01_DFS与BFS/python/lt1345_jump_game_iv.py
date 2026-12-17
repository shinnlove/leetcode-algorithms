# LeetCode 1345 · 跳跃游戏 IV / Jump Game IV · Hard
# 配套笔记  ../LT_1345_图与网格搜索_跳跃游戏_IV.md
# 手算样例 1（参数列表 → 参考结果）  [[100,-23,-23,404,100,23,23,23,3,404]] → 3
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #508
# https://leetcode.cn/problems/jump-game-iv/
# 题解实现、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1345.Jump%20Game%20IV/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/19/d/1345.md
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

# 解法 1 · 合并同值下标的跳转
# 每步可到相邻下标或任一等值下标，求到末尾的最少步数。 $n ≤ 5 × 10^4$，同一值的下标列表若反复遍历会退化。按层 BFS，出队时把 $i\pm 1$ 以及同值下标入队，并用 $pop$ 清空该值的列表，保证每条同值边只用一次。
# 每个下标与每组相同值的跳转表只扩展一次。均摊时间 O(n)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1345.Jump%20Game%20IV/README.md
class SolutionV1:
    def minJumps(self, arr: list[int]) -> int:
        g = defaultdict(list)
        for i, x in enumerate(arr):
            # 1. 样例 1 中的一步  i=0, g={}, x=100 → g[100]=[0]。
            g[x].append(i)
        q = deque([0])
        vis = {0}
        ans = 0
        while 1:
            for _ in range(len(q)):
                i = q.popleft()
                if i == len(arr) - 1:
                    return ans
                for j in (i + 1, i - 1, *g.pop(arr[i], [])):
                    if 0 <= j < len(arr) and j not in vis:
                        q.append(j)
                        vis.add(j)
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1

# 解法 2 · 哈希计数
# 用图论术语描述，问题等价于： - 给你一个 $n$ 个节点的无向图，节点编号从 $0$ 到 $n-1$，点权为 $arr$。图中的边为 $i≤ftrightarrow i+1$。此外，所有点权相同的点之间都有边。 - 计算从 $0$ 到 $n-1$ 的最短路长度（边权均为 $1$）。 求边权均为 $1$ 的最短路，用 BFS 实现。 如何实现「所有点权相同的点之间都有边」？用哈希表记录相同点权对应的所有节点。哈希表的 key 是 $arr[i]$，value 是所有值为 $arr[i]$ 的元素的下标组成的列表。 由于所有点权相同的点之间都有边，最坏情况下有 $O(n^2)$ 条边。遍历所有边太慢了，怎么办？ 对于 BFS 算法，访问过的点不能重复入队，所以对于元素 $x$，我们可以在把所有与元素 $x$ 相同的点（下标）入队后，删除哈希表中的 $x$。这样可以保证哈希表中的每个下标至多访问一次，从而做到 $O(n)$ 时间。
# 时间复杂度：O(n)，其中 n 是 arr 的长度。每个下标至多入队出队各一次，哈希表中的每个下标至多访问一次。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/19/d/1345.md
class SolutionV2:
    def minJumps(self, arr: list[int]) -> int:
        pos = defaultdict(list)  # 元素值 -> [下标]
        for i, x in enumerate(arr):
            pos[x].append(i)

        n = len(arr)
        vis = [False] * n
        # 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0] = True
        q = [0]  # 起点

        for ans in count(0):
            tmp = q
            q = []
            for i in tmp:
                if i == n - 1:  # 到达终点
                    return ans

                # 往右
                if not vis[i + 1]:
                    # 2. 记录已访问的位置 i + 1。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i + 1] = True
                    q.append(i + 1)

                # 往左
                if i > 0 and not vis[i - 1]:
                    # 3. 记录已访问的位置 i - 1。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i - 1] = True
                    q.append(i - 1)

                # 访问所有元素值为 arr[i] 的点（下标）
                x = arr[i]
                if x not in pos:  # 之前访问过
                    continue
                for j in pos[x]:
                    if not vis[j]:
                        vis[j] = True
                        q.append(j)
                del pos[x]  # 避免重复访问

Solution = SolutionV1



# 解法 3 · 广度优先搜索、哈希计数、哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-iv.cpp
# Time:  O(n)
# Space: O(n)

import collections


class SolutionV3(object):
    def minJumps(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        groups = collections.defaultdict(list)
        for i, x in enumerate(arr):
            groups[x].append(i)
        q = collections.deque([(0, 0)])
        lookup = set([0])
        while q:
            pos, step = q.popleft()
            if pos == len(arr)-1:
                break
            neighbors = set(groups[arr[pos]] + [pos-1, pos+1])
            groups[arr[pos]] = []
            for p in neighbors:
                if p in lookup or not 0 <= p < len(arr):
                    continue
                lookup.add(p)
                q.append((p, step+1)) 
        return step
