# LeetCode 1868 · 两个行程编码数组的积 / Product of Two Run-Length Encoded Arrays · Medium
# 配套笔记  ../LT_1868_双指针_两个行程编码数组的积.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,3]],[[6,3],[3,3]]] → [[6,6]]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1823
# https://leetcode.cn/problems/product-of-two-run-length-encoded-arrays/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1868.Product%20of%20Two%20Run-Length%20Encoded%20Arrays/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1868.%20Product%20of%20Two%20Run-Length%20Encoded%20Arrays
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

# 解法 1 · 双指针
# 两段行程编码表示等长数组，求对应位置乘积后再压缩。若先展开再相乘，长度可达 $10^9$，无法物化。 双指针对齐两段：每次取剩余频次的较小值 $f$，产生一段乘积 $v$，能与答案末段合并则合并。同时扣减两侧频次，耗尽则推进指针。全程只扫描编码本身。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1868.Product%20of%20Two%20Run-Length%20Encoded%20Arrays/README.md
class SolutionV1:
    def findRLEArray(
        self, encoded1: list[list[int]], encoded2: list[list[int]]
    ) -> list[list[int]]:
        ans = []
        j = 0
        for vi, fi in encoded1:
            while fi:
                # 样例 1 中的一步  fi=3, encoded2[0][1]=3, j=0 → f=3。
                f = min(fi, encoded2[j][1])
                v = vi * encoded2[j][0]
                if ans and ans[-1][0] == v:
                    ans[-1][1] += f
                else:
                    ans.append([v, f])
                fi -= f
                encoded2[j][1] -= f
                if encoded2[j][1] == 0:
                    j += 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(／encoded1／ + ／encoded2／)，空间 O(／encoded1／ + ／encoded2／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1868.%20Product%20of%20Two%20Run-Length%20Encoded%20Arrays
class SolutionV2:
  def findRLEArray(self, encoded1: list[list[int]],
                   encoded2: list[list[int]]) -> list[list[int]]:
    ans = []
    i = 0  # encoded1's index
    j = 0  # encoded2's index

    while i < len(encoded1) and j < len(encoded2):
      mult = encoded1[i][0] * encoded2[j][0]
      minFreq = min(encoded1[i][1], encoded2[j][1])
      if ans and mult == ans[-1][0]:
        ans[-1][1] += minFreq
      else:
        ans.append([mult, minFreq])
      encoded1[i][1] -= minFreq
      encoded2[j][1] -= minFreq
      if encoded1[i][1] == 0:
        i += 1
      if encoded2[j][1] == 0:
        j += 1

    return ans

Solution = SolutionV1
