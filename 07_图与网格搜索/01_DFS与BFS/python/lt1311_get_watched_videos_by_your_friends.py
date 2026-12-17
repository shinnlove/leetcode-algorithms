# LeetCode 1311 · 获取你好友已观看的视频 / Get Watched Videos by Your Friends · Medium
# 配套笔记  ../LT_1311_图与网格搜索_获取你好友已观看的视频.md
# 手算样例 1（参数列表 → 参考结果）  [[["A","B"],["C"],["B","C"],["D"]],[[1,2],[0,3],[0,3],[1,2]],0,1] → ["B","C"]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1492
# https://leetcode.cn/problems/get-watched-videos-by-your-friends/
# BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1311.Get%20Watched%20Videos%20by%20Your%20Friends/README.md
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
# 需要恰好 $level$ 跳的好友所看视频，并按出现次数、名称排序。沿好友关系盲目深搜难以卡在精确层数，也容易重复访问。从 $id$ 做 $level$ 轮广度优先，第 $level$ 轮结束时队列里恰为该层好友。 再用计数表统计这些人所看视频，按 $(cnt[v], v)$ 排序后输出名称。访问集合避免同一人进入多层。
# 时间复杂度 O(n + m + v log v)，空间复杂度 O(n + v)。其中 n 和 m 分别是数组 watchedVideos 和 friends 的长度，而 v 是所有好友观看的视频数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1311.Get%20Watched%20Videos%20by%20Your%20Friends/README.md
class SolutionV1:
    def watchedVideosByFriends(
        self,
        watchedVideos: list[list[str]],
        friends: list[list[int]],
        id: int,
        level: int,
    ) -> list[str]:
        # 1. 样例 1 中的一步  id=0 → q=[0]。
        q = deque([id])
        vis = {id}
        for _ in range(level):
            # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                i = q.popleft()
                for j in friends[i]:
                    if j not in vis:
                        vis.add(j)
                        q.append(j)
        cnt = Counter()
        for i in q:
            for v in watchedVideos[i]:
                cnt[v] += 1
        return sorted(cnt.keys(), key=lambda k: (cnt[k], k))

Solution = SolutionV1



# 解法 2 · 排序、哈希计数、哈希集合
# 时间 O(n + vlogv), v is the number of the level videos，空间 O(w)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/get-watched-videos-by-your-friends.cpp
# Time:  O(n + vlogv), v is the number of the level videos
# Space: O(w)

import collections


class SolutionV2(object):
    def watchedVideosByFriends(self, watchedVideos, friends, id, level):
        """
        :type watchedVideos: List[List[str]]
        :type friends: List[List[int]]
        :type id: int
        :type level: int
        :rtype: List[str]
        """
        curr_level, lookup = set([id]), set([id])
        for _ in range(level):
            curr_level = set(j for i in curr_level for j in friends[i] if j not in lookup)
            lookup |= curr_level
        count = collections.Counter([v for i in curr_level for v in watchedVideos[i]])
        return sorted(count.keys(), key=lambda x: (count[x], x))
