# LeetCode 1152 · 用户网站访问行为分析 / Analyze User Website Visit Pattern · Medium
# 配套笔记  ../LT_1152_数组与哈希_用户网站访问行为分析.md
# 手算样例 2（参数列表 → 参考结果）  [["ua","ua","ua","ub","ub","ub"],[1,2,3,4,5,6],["a","b","a","a","b","c"]] → ["a","b","a"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1042
# https://leetcode.cn/problems/analyze-user-website-visit-pattern/
# 哈希表 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1152.Analyze%20User%20Website%20Visit%20Pattern/README.md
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

# 解法 1 · 哈希表 + 排序
# 模式按时间顺序的三元组计，同一用户的相同三元组只贡献一次，再在用户间累加。先按时间排序并按用户收集访问序列，对每人枚举有序三下标得到去重三元组，用计数器统计后按次数降序、字典序升序取第一条。 我们先用哈希表 $d$ 记录每个用户访问的网站，然后遍历 $d$，对于每个用户，我们枚举其访问的所有三元组，统计去重三元组的出现次数，最后遍历所有三元组，返回出现次数最多的、字典序最小的三元组。
# 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 是 username 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1152.Analyze%20User%20Website%20Visit%20Pattern/README.md
class SolutionV1:
    def mostVisitedPattern(
        self, username: list[str], timestamp: list[int], website: list[str]
    ) -> list[str]:
        d = defaultdict(list)
        for user, _, site in sorted(
            zip(username, timestamp, website), key=lambda x: x[1]
        ):
            # 1. 样例 1 中的一步  site="home", d={}, user="joe" → d["joe"]=["home"]。
            d[user].append(site)

        cnt = Counter()
        for sites in d.values():
            m = len(sites)
            s = set()
            if m > 2:
                for i in range(m - 2):
                    # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for j in range(i + 1, m - 1):
                        for k in range(j + 1, m):
                            s.add((sites[i], sites[j], sites[k]))
            for t in s:
                # 3. cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[t] += 1
        return list(sorted(cnt.items(), key=lambda x: (-x[1], x[0]))[0][0])

Solution = SolutionV1



# 解法 2 · 排序、哈希计数、哈希集合
# 时间 O(n^3)，空间 O(n^3)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1152.%20Analyze%20User%20Website%20Visit%20Pattern
class SolutionV2:
  def mostVisitedPattern(
      self,
      username: list[str],
      timestamp: list[int],
      website: list[str],
  ) -> list[str]:
    userToSites = collections.defaultdict(list)

    # Sort websites of each user by timestamp.
    for user, _, site in sorted(
            zip(username, timestamp, website),
            key=lambda x: x[1]):
      userToSites[user].append(site)

    # For each of three websites, count its frequency.
    patternCount = collections.Counter()

    for user, sites in userToSites.items():
      patternCount.update(Counter(set(itertools.combinations(sites, 3))))

    return max(sorted(patternCount), key=patternCount.get)
