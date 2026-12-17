# LeetCode 401 · 二进制手表 / Binary Watch · Easy
# 配套笔记  ../LT_0401_回溯_二进制手表.md
# 手算样例 1（参数列表 → 参考结果）  [1] → ["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #713
# https://leetcode.cn/problems/binary-watch/
# 枚举组合、二进制枚举、深度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0401.Binary%20Watch/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/401.%20Binary%20Watch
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

# 解法 1 · 枚举组合
# 小时取值 $[0,12)$、分钟取值 $[0,60)$，合法时分只有 $720$ 种。题目要求点亮的灯数等于二进制中 $1$ 的个数之和，因此直接枚举每一对 $(i,j)$ 并统计 $1$ 的个数即可。 规模为常数，不必按灯位做组合再验证时分是否合法；先枚举合法读数、再对照 $turnedOn$，实现更短。 题目可以转换为求 $i \in [0, 12)$ 和 $j \in [0, 60)$ 的所有可能组合。 合法组合需要满足的条件是 $i$ 的二进制形式中 1 的个数加上 $j$ 的二进制形式中 1 的个数，结果等于 $turnedOn$。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0401.Binary%20Watch/README.md
class SolutionV1:
    def readBinaryWatch(self, turnedOn: int) -> list[str]:
        return [
            '{:d}:{:02d}'.format(i, j)
            for i in range(12)
            for j in range(60)
            if (bin(i) + bin(j)).count('1') == turnedOn
        ]

# 解法 2 · 二进制枚举
# 方法一按合法时分枚举。也可以把 $10$ 盏灯看成 $[0,2^{10})$ 的位掩码：高 $4$ 位为时、低 $6$ 位为分，再过滤 $h<12$、 $m<60$ 且 $popcount$ 等于 $turnedOn$。 一层循环即与灯位一一对应，语义更贴近「选哪些灯」，渐近复杂度不变。 我们可以利用 $10$ 个二进制位表示手表，其中前 $4$ 位代表小时，后 $6$ 位代表分钟。枚举 $[0, 2^{10})$ 中的每个数，判断其二进制表示中 1 的个数是否等于 $turnedOn$，如果是，则将其转换为时间格式加入答案中。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0401.Binary%20Watch/README.md
class SolutionV2:
    def readBinaryWatch(self, turnedOn: int) -> list[str]:
        ans = []
        for i in range(1 << 10):
            h, m = i >> 6, i & 0b111111
            if h < 12 and m < 60 and i.bit_count() == turnedOn:
                ans.append('{:d}:{:02d}'.format(h, m))
        return ans

# 解法 3 · 深度优先搜索
# 时间 O(2^{10})，空间 O(2^{10})
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/401.%20Binary%20Watch
class SolutionV3:
  def readBinaryWatch(self, turnedOn: int) -> list[str]:
    ans = []

    for h in range(12):
      for m in range(60):
        if h.bit_count() + m.bit_count() == turnedOn:
          ans.append(f'{h}:{m:02d}')

    return ans

Solution = SolutionV1
