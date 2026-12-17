# LeetCode 868 · 二进制间距 / Binary Gap · Easy
# 配套笔记  ../LT_0868_位运算_二进制间距.md
# 手算样例 1（参数列表 → 参考结果）  [22] → 2
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1075
# https://leetcode.cn/problems/binary-gap/
# 位运算、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0868.Binary%20Gap/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/868.%20Binary%20Gap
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

# 解法 1 · 位运算
# 求二进制中两个相邻 $1$ 的最大距离。 $n≤ 10^9$，移位扫描全部比特即可，不必转成字符串。 记下上一个 $1$ 的位次，再遇到 $1$ 时用间距更新答案。没有两个 $1$ 则间距保持为 $0$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0868.Binary%20Gap/README.md
class SolutionV1:
    def binaryGap(self, n: int) -> int:
        ans = 0
        pre, cur = inf, 0
        while n:
            if n & 1:
                # 1. ans 是滚动维护的历史最大值。新候选 cur - pre 不能改进时保留原值。
                ans = max(ans, cur - pre)
                pre = cur
            # 2. 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cur += 1
            n >>= 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(log n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/868.%20Binary%20Gap
class SolutionV2:
  def binaryGap(self, n: int) -> int:
    ans = 0
    d = -32  # the distance between any two 1s

    while n:
      if n % 2 == 1:
        # ans 是滚动维护的历史最大值。新候选 d 不能改进时保留原值。
        ans = max(ans, d)
        d = 0
      n //= 2
      d += 1

    return ans

Solution = SolutionV1
