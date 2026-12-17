# LeetCode 374 · 猜数字大小 / Guess Number Higher or Lower · Easy
# 配套笔记  ../LT_0374_二分查找_猜数字大小.md
# 通过外部比较 API 缩小范围。
# 手算样例 1（参数列表 → 参考结果）  [10,6] → 6
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #238
# https://leetcode.cn/problems/guess-number-higher-or-lower/
# 二分查找、二分查找、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0374.Guess%20Number%20Higher%20or%20Lower/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/374.%20Guess%20Number%20Higher%20or%20Lower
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

# 解法 1 · 二分查找
# 在 $[1,n]$ 中猜数， $guess$ 告诉偏大或偏小。线性试探最坏 $n$ 次。有序区间上标准二分。 找第一个使 $guess(x)≤ 0$ 的 $x$，即所猜之数。代码把比较键写成 $-guess(x)$，用 `bisect` 一次完成。 我们在区间 $[1,..n]$ 进行二分查找，找到第一个满足 $guess(x)≤ 0$ 的数，即为答案。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为题目给定的上限。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0374.Guess%20Number%20Higher%20or%20Lower/README.md


class SolutionV1:
    def guessNumber(self, n: int) -> int:
        return bisect.bisect(range(1, n + 1), 0, key=lambda x: -guess(x))

# 解法 2 · 二分查找、双指针
# 时间 O(log n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/374.%20Guess%20Number%20Higher%20or%20Lower

class SolutionV2:
  def guessNumber(self, n: int) -> int:
    l = 1
    r = n

    # Find the first guess number that >= the target number
    while l < r:
      m = (l + r) // 2
      if guess(m) <= 0:  # -1, 0
        r = m
      else:
        # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1

    return l

Solution = SolutionV1



# 解法 3 · 线性扫描
# The simplest approach is to try every number from `1` to `n` until we find the correct one. Each guess tells us whether we hit the target. While guaranteed to work, this method is slow for large `n` since we might need to check every single number.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/guess-number-higher-or-lower.md

class SolutionV3:
    def guessNumber(self, n: int) -> int:
        for num in range(1, n + 1):
            if guess(num) == 0:
                return num
