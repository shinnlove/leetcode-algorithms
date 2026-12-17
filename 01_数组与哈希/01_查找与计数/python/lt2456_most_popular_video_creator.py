# LeetCode 2456 · 最流行的视频创作者 / Most Popular Video Creator · Medium
# 配套笔记  ../LT_2456_数组与哈希_最流行的视频创作者.md
# 手算样例 2（参数列表 → 参考结果）  [["alice","alice","alice"],["a","b","c"],[1,2,2]] → [["alice","b"]]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1770
# https://leetcode.cn/problems/most-popular-video-creator/
# 哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2456.Most%20Popular%20Video%20Creator/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2456.%20Most%20Popular%20Video%20Creator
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

# 解法 1 · 哈希表
# 先从 d[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
# $n ≤ 10^5$，按创作者聚合总播放量，并记录其播放最高、字典序最小的视频。哈希表 $cnt$ 累加播放， $d$ 保存当前最优视频下标；再取总播放的最大值，筛出并列的创作者。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为视频数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2456.Most%20Popular%20Video%20Creator/README.md
class SolutionV1:
    def mostPopularCreator(
        self, creators: list[str], ids: list[str], views: list[int]
    ) -> list[list[str]]:
        cnt = defaultdict(int)
        d = defaultdict(int)
        for k, (c, i, v) in enumerate(zip(creators, ids, views)):
            # 样例 1 中的一步  c="alice", v=5 → cnt["alice"]=5。
            cnt[c] += v
            if c not in d or views[d[c]] < v or (views[d[c]] == v and ids[d[c]] > i):
                d[c] = k
        mx = max(cnt.values())
        return [[c, ids[d[c]]] for c, x in cnt.items() if x == mx]

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2456.%20Most%20Popular%20Video%20Creator
class CreatorV2:
  def __init__(self, popularity: int, videoId: str, maxView: int):
    self.popularity = popularity  # the popularity sum
    self.videoId = videoId        # the video id that has the maximum view
    self.maxView = maxView        # the maximum view of the creator


class SolutionV2:
  def mostPopularCreator(self, creators: list[str],
                         ids: list[str],
                         views: list[int]) -> list[list[str]]:
    ans = []
    maxPopularity = 0
    nameToCreator = {}

    for name, id, view in zip(creators, ids, views):
      if name not in nameToCreator:
        nameToCreator[name] = CreatorV2(view, id, view)
        # 1. maxPopularity 是滚动维护的历史最大值。新候选 view 不能改进时保留原值。
        maxPopularity = max(maxPopularity, view)
        continue
      creator = nameToCreator[name]
      creator.popularity += view
      # 2. maxPopularity 是滚动维护的历史最大值。新候选 creator.popularity 不能改进时保留原值。
      maxPopularity = max(maxPopularity, creator.popularity)
      if (creator.maxView < view or
              creator.maxView == view and creator.videoId > id):
        creator.videoId = id
        creator.maxView = view

    for name, creator in nameToCreator.items():
      if creator.popularity == maxPopularity:
        ans.append([name, creator.videoId])

    return ans

Solution = SolutionV1
