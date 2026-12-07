# LeetCode 1788 · 最大化花园的美观度 / Maximize the Beauty of the Garden · Hard
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1960
# https://leetcode.cn/problems/maximize-the-beauty-of-the-garden/
# 哈希表 + 前缀和、哈希计数、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1788.Maximize%20the%20Beauty%20of%20the%20Garden/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1788.%20Maximize%20the%20Beauty%20of%20the%20Garden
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

# 解法 1 · 哈希表 + 前缀和
# 有效花园两端花色相同，中间可删负值花。枚举左右同色端点，中间正数应全部保留。 哈希表记下每种美观度首次出现的位置，前缀和只累加正数。再次遇到 $v$ 时，用「两端各计一次 $v$、中间取正前缀和」更新答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为花朵的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1788.Maximize%20the%20Beauty%20of%20the%20Garden/README.md
class SolutionV1:
    def maximumBeauty(self, flowers: list[int]) -> int:
        s = [0] * (len(flowers) + 1)
        d = {}
        ans = -inf
        for i, v in enumerate(flowers):
            if v in d:
                ans = max(ans, s[i] - s[d[v] + 1] + v * 2)
            else:
                d[v] = i
            s[i + 1] = s[i] + max(v, 0)
        return ans

# 解法 2 · 哈希计数、前缀和
# 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1788.%20Maximize%20the%20Beauty%20of%20the%20Garden
class SolutionV2:
  def maximumBeauty(self, flowers: list[int]) -> int:
    ans = -math.inf
    prefix = 0
    flowerToPrefix = collections.defaultdict(int)

    for flower in flowers:
      if flower in flowerToPrefix:
        ans = max(ans, prefix - flowerToPrefix[flower] + flower * 2)
      prefix += max(0, flower)
      flowerToPrefix.setdefault(flower, prefix)

    return ans

Solution = SolutionV1
