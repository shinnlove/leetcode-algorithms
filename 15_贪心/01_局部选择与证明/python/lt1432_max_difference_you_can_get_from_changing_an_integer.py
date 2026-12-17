# LeetCode 1432 · 改变一个整数能得到的最大差值 / Max Difference You Can Get From Changing an Integer · Medium
# 配套笔记  ../LT_1432_贪心_改变一个整数能得到的最大差值.md
# 手算样例 1（参数列表 → 参考结果）  [555] → 888
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1054
# https://leetcode.cn/problems/max-difference-you-can-get-from-changing-an-integer/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1432.Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer/README.md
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

# 解法 1 · 贪心
# $num≤ 10^8$，数位很少。一次替换会改写所有相同数字，要让差值最大，应分别构造替换后的最大数与最小数。 最大数：从高位找到第一个不是 $9$ 的数字，把它全部换成 $9$。最小数：若首位不是 $1$，把该数字全换成 $1$；否则在后续位找一个不是 $0$ 或 $1$ 的数字换成 $0$，以免出现前导零或与首位冲突。 要想得到最大差值，那么我们应该拿到最大值与最小值，这样差值最大。 因此，我们先从高到低枚举 $nums$ 每个位置上的数，如果数字不为 `9`，就将所有该数字替换为 `9`，得到最大整数 $a$。 接下来，我们再从高到低枚举 $nums$ 每个位置上的数，首位不能为 `0`，因此如果首位不为 `1`，我们将其替换为 `1`；如果非首位，且数字不与首位相同，我们将其替换为 `0`，得到最大整数 $b$。 答案为差值 $a - b$。
# 时间复杂度 O(log num)，空间复杂度 O(log num)。其中 nums 为给定整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1432.Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer/README.md
class SolutionV1:
    def maxDiff(self, num: int) -> int:
        a, b = str(num), str(num)
        for c in a:
            if c != "9":
                a = a.replace(c, "9")
                break
        if b[0] != "1":
            b = b.replace(b[0], "1")
        else:
            for c in b[1:]:
                if c not in "01":
                    b = b.replace(c, "0")
                    break
        return int(a) - int(b)

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(lognum)，空间 O(lognum)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1432.%20Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer
class SolutionV2:
  def maxDiff(self, num: int) -> int:
    s = str(num)

    def firstNot(s: str, t: str) -> int:
      for i, c in enumerate(s):
        if all(c != d for d in t):
          return i
      return 0

    firstNot9 = firstNot(s, '9')
    firstNot01 = firstNot(s, '01')
    a = s.replace(s[firstNot9], '9')
    b = s.replace(s[firstNot01], '1' if firstNot01 == 0 else '0')
    return int(a) - int(b)
