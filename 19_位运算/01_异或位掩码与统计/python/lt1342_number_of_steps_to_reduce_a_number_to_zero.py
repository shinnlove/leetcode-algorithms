# LeetCode 1342 · 将数字变成 0 的操作次数 / Number of Steps to Reduce a Number to Zero · Easy
# 配套笔记  ../LT_1342_位运算_将数字变成_0_的操作次数.md
# 手算样例 1（参数列表 → 参考结果）  [14] → 6
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #744
# https://leetcode.cn/problems/number-of-steps-to-reduce-a-number-to-zero/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1342.Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero/README.md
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

# 解法 1 · 偶数移位、奇数减一
# 偶数除以 $2$，奇数减 $1$，问到 $0$ 的步数。 $num ≤ 10^6$，直接模拟即可：奇数则减一，否则右移，计数直到变为 $0$。
# 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1342.Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero/README.md
class SolutionV1:
    def numberOfSteps(self, num: int) -> int:
        ans = 0
        while num:
            if num & 1:
                # 1. 样例 1 中的一步  num=7 → num=6。
                num -= 1
            else:
                num >>= 1
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return ans

Solution = SolutionV1



# 解法 2 · 位运算
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1342.%20Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero
class SolutionV2:
  def numberOfSteps(self, num: int) -> int:
    if num == 0:
      return 0
    subtractSteps = num.bit_count()
    divideSteps = num.bit_length() - 1
    return subtractSteps + divideSteps
