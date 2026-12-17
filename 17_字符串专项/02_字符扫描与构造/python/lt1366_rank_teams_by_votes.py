# LeetCode 1366 · 通过投票对团队排名 / Rank Teams by Votes · Medium
# 配套笔记  ../LT_1366_字符串专项_通过投票对团队排名.md
# 手算样例 1（参数列表 → 参考结果）  [["ABC","ACB","ABC","ACB","ACB"]] → "ACB"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1385
# https://leetcode.cn/problems/rank-teams-by-votes/
# 计数 + 自定义排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1366.Rank%20Teams%20by%20Votes/README.md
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

# 解法 1 · 计数 + 自定义排序
# 多名候选人按各排名上的得票依次比较，并列再按字母。直接对每对候选人扫全部选票是 $O(m^2 n)$。先按人统计每个名次的票数向量，再对该向量与字母的相反序做一次排序，向量较大者靠前。
# 时间复杂度 O(nm + m^2 log m)，空间复杂度 O(m^2)。其中 n 是 votes 的长度，而 m 是候选人的数量，即 votes[0] 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1366.Rank%20Teams%20by%20Votes/README.md
class SolutionV1:
    def rankTeams(self, votes: list[str]) -> str:
        # 1. 样例 1 中的一步  votes[0]="ABC" → m=3。
        m = len(votes[0])
        cnt = defaultdict(lambda: [0] * m)
        for vote in votes:
            for i, c in enumerate(vote):
                # 2. cnt 以 c][i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[c][i] += 1
        return "".join(sorted(cnt, key=lambda c: (cnt[c], -ord(c)), reverse=True))

Solution = SolutionV1



# 解法 2 · 排序
# 与首解相比，省去字符排序键、散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(n)，空间 O(26^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1366.%20Rank%20Teams%20by%20Votes
from dataclasses import dataclass


@dataclass
class TeamV2:
  name: str
  rank: list[int]

  def __init__(self, name: str, teamSize: int):
    self.name = name
    self.rank = [0] * teamSize


class SolutionV2:
  def rankTeams(self, votes: list[str]) -> str:
    teamSize = len(votes[0])
    teams = [TeamV2(chr(ord('A') + i), teamSize) for i in range(26)]

    for vote in votes:
      for i in range(teamSize):
        teams[ord(vote[i]) - ord('A')].rank[i] += 1

    teams.sort(key=lambda x: (x.rank, -ord(x.name)), reverse=True)
    return ''.join(team.name for team in teams[:teamSize])
