# LeetCode 2566 · 替换一个数字后的最大差值 / Maximum Difference by Remapping a Digit · Easy
# 配套笔记  ../LT_2566_贪心_替换一个数字后的最大差值.md
# 手算样例 1（参数列表 → 参考结果）  [11891] → 99009
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #941
# https://leetcode.cn/problems/maximum-difference-by-remapping-a-digit/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2566.Maximum%20Difference%20by%20Remapping%20a%20Digit/README.md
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
# 把某一种数字一律改成另一个数字，分别得到尽可能大与尽可能小的结果，求二者之差。位数很少，枚举被改数字与目标数字亦可，但最优改法是确定的。 最小数把最高位那种数字全部改成 $0$；最大数把从左起第一个非 $9$ 的数字全部改成 $9$。若已全是 $9$，最大值就是自身。 我们先将数字转为字符串 $s$。 要得到最小值，我们只需要将找到字符串 $s$ 的第一个数字 $s[0]$，然后把字符串中所有的 $s[0]$ 替换成 $0$ 即可。 要得到最大值，我们需要找到字符串 $s$ 中第一个不是 $9$ 的数字 $s[i]$，然后把字符串中所有的 $s[i]$ 替换成 $9$ 即可。 最后返回最大值和最小值的差即可。
# 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为数字 num 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2566.Maximum%20Difference%20by%20Remapping%20a%20Digit/README.md
class SolutionV1:
    def minMaxDifference(self, num: int) -> int:
        # 样例 1 中的一步  num=11891 → s="11891"。
        s = str(num)
        mi = int(s.replace(s[0], '0'))
        for c in s:
            if c != '9':
                return int(s.replace(c, '9')) - mi
        return num - mi

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2566.%20Maximum%20Difference%20by%20Remapping%20a%20Digit
class SolutionV2:
  def minMaxDifference(self, num: int) -> int:
    s = str(num)
    to9 = s[self._firstNotNineIndex(s)]
    to0 = s[0]
    return int(s.replace(to9, '9')) - int(s.replace(to0, '0'))

  def _firstNotNineIndex(self, s: str) -> int:
    for i, c in enumerate(s):
      if c != '9':
        return i
    return 0
