# LeetCode 2272 · 最大波动的子字符串 / Substring With Largest Variance · Hard
# 配套笔记  ../LT_2272_动态规划_最大波动的子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["aababbb"] → 3
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1616
# https://leetcode.cn/problems/substring-with-largest-variance/
# 枚举 + 动态规划、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2272.Substring%20With%20Largest%20Variance/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2272.%20Substring%20With%20Largest%20Variance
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

# 解法 1 · 枚举 + 动态规划
# 子串的方差是出现最多与最少的字母次数之差。 $n ≤ 10^4$，枚举全部子串再统计是平方级偏紧。字母只有 $26$ 个，方差只由一对字母决定，可枚举 $(a,b)$ 后在串上做「 $a$ 为 $+1$、 $b$ 为 $-1$」的最大子段和，且子段必须同时含 $a$ 和 $b$。 $f[0]$ 是以当前为尾、只含 $a$ 的连续段长度； $f[1]$ 是已同时出现过 $a$、 $b$ 的最大差值。遇 $a$ 两者加一，遇 $b$ 则 $f[1]$ 取 $max(f[1],f[0])-1$ 并清空 $f[0]$。 $f[1]$ 初值为负无穷，保证尚未见到 $b$ 时不更新答案。
# 时间复杂度 O(n／\Sigma／^2)，空间复杂度 O(1)。其中 n 是字符串长度，而 ／\Sigma／ 是字符集大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2272.Substring%20With%20Largest%20Variance/README.md
class SolutionV1:
    def largestVariance(self, s: str) -> int:
        ans = 0
        for a, b in permutations(ascii_lowercase, 2):
            if a == b:
                continue
            f = [0, -inf]
            for c in s:
                if c == a:
                    f[0], f[1] = f[0] + 1, f[1] + 1
                elif c == b:
                    # 1. 写入 f[1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[1] = max(f[1] - 1, f[0] - 1)
                    f[0] = 0
                if ans < f[1]:
                    # 2. 样例 1 中的一步  f[1]=1 → ans=1。
                    ans = f[1]
        return ans

# 解法 2 · 状态递推
# 时间 O(26^2n) = O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2272.%20Substring%20With%20Largest%20Variance
class SolutionV2:
  def largestVariance(self, s: str) -> int:
    # a := the letter with the higher frequency
    # b := the letter with the lower frequency
    def kadane(a: str, b: str) -> int:
      ans = 0
      countA = 0
      countB = 0
      canExtendPrevB = False

      for c in s:
        if c != a and c != b:
          continue
        if c == a:
          countA += 1
        else:
          countB += 1
        # 边界自测  令 countB 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if countB > 0:
          # An interval should contain at least one b.
          ans = max(ans, countA - countB)
        elif countB == 0 and canExtendPrevB:
          # edge case: consider the previous b.
          ans = max(ans, countA - 1)
        # Reset if the number of b > the number of a.
        if countB > countA:
          countA = 0
          countB = 0
          canExtendPrevB = True

      return ans

    return max(kadane(a, b)
               for a in string.ascii_lowercase
               for b in string.ascii_lowercase
               if a != b)

Solution = SolutionV1



# 解法 3 · kadane's algorithm
# 时间 O(a^2 * n), a is the size of alphabets，空间 O(a)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/substring-with-largest-variance.cpp
# Time:  O(a^2 * n), a is the size of alphabets
# Space: O(a)

import itertools


# kadane's algorithm
class SolutionV3(object):
    def largestVariance(self, s):
        """
        :type s: str
        :rtype: int
        """
        def modified_kadane(a, x, y):
            result = curr = 0
            lookup = [0]*2
            remain = [a.count(x), a.count(y)]
            for c in a:
                if c not in (x, y):
                    continue
                lookup[c != x] = 1
                remain[c != x] -= 1
                curr += 1 if c == x else -1
                if curr < 0 and remain[0] and remain[1]:
                    curr = lookup[0] = lookup[1] = 0  # reset states if the remain has both x, y
                if lookup[0] and lookup[1]:
                    result = max(result, curr)  # update result if x, y both exist
            return result

        alphabets = set(s)
        return max(modified_kadane(s, x, y) for x, y in itertools.permutations(alphabets, 2)) if len(alphabets) >= 2 else 0
