# LeetCode 1054 · 距离相等的条形码 / Distant Barcodes · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #1146
# https://leetcode.cn/problems/distant-barcodes/
# 计数 + 排序、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1054.Distant%20Barcodes/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1054.%20Distant%20Barcodes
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

# 解法 1 · 计数 + 排序
# 相邻不能相同，出现次数最多的值不超过 $⌈ n/2⌉$ 时一定有解。把高频值尽量隔开放，先铺偶数下标再铺奇数下标即可错开。 按频次降序、值升序排列，使相同数相邻且高频在前，再把前一半写入偶数位、后一半写入奇数位。 这样最频繁的值优先占据相隔的偶数槽，不会与自己相邻。
# 时间复杂度 O(n log n)，空间复杂度 O(M)。其中 n 和 M 分别是数组 barcodes 的长度以及数组 barcodes 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1054.Distant%20Barcodes/README.md
class SolutionV1:
    def rearrangeBarcodes(self, barcodes: list[int]) -> list[int]:
        cnt = Counter(barcodes)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        barcodes.sort(key=lambda x: (-cnt[x], x))
        n = len(barcodes)
        ans = [0] * len(barcodes)
        ans[::2] = barcodes[: (n + 1) // 2]
        ans[1::2] = barcodes[(n + 1) // 2 :]
        return ans

# 解法 2 · 哈希计数
# 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1054.%20Distant%20Barcodes
class SolutionV2:
  def rearrangeBarcodes(self, barcodes: list[int]) -> list[int]:
    ans = [0] * len(barcodes)
    count = collections.Counter(barcodes)
    i = 0  # ans' index
    maxNum = max(count, key=count.get)

    def fillAns(num: int) -> None:
      nonlocal i
      while count[num]:
        ans[i] = num
        i = i + 2 if i + 2 < len(barcodes) else 1
        count[num] -= 1

    fillAns(maxNum)
    for num in count.keys():
      fillAns(num)

    return ans

Solution = SolutionV1
