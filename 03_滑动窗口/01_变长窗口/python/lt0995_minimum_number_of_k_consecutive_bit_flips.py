# LeetCode 995 · K 连续位的最小翻转次数 / Minimum Number of K Consecutive Bit Flips · Hard
# 配套笔记  ../LT_0995_滑动窗口_K_连续位的最小翻转次数.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,0],1] → 2
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1082
# https://leetcode.cn/problems/minimum-number-of-k-consecutive-bit-flips/
# 差分数组、滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0995.Minimum%20Number%20of%20K%20Consecutive%20Bit%20Flips/README.md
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

# 解法 1 · 差分数组
# 每次翻转长度为 $k$ 的连续段，使全数组变为 $1$，次数最少。 $n≤ 10^5$，不能模拟每次翻转。从左到右贪心：当前位在此前翻转次数后仍为 $0$，则必须在此开一段。差分数组 $O(1)$ 标记 $[i,i+k)$ 的翻转。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0995.Minimum%20Number%20of%20K%20Consecutive%20Bit%20Flips/README.md
class SolutionV1:
    def minKBitFlips(self, nums: list[int], k: int) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=3 → d=[0,0,0,0]。
        d = [0] * (n + 1)
        ans = s = 0
        for i, x in enumerate(nums):
            # 2. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += d[i]
            if s % 2 == x:
                if i + k > n:
                    return -1
                # 3. d 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                d[i] += 1
                d[i + k] -= 1
                # 4. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                s += 1
                ans += 1
        return ans

# 解法 2 · 滑动窗口
# 差分数组需要线性额外空间。用变量记录当前奇偶，并把翻转起点标成 $-1$，窗口滑出时异或回去，即可在原数组上 $O(1)$ 空间完成同样贪心。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0995.Minimum%20Number%20of%20K%20Consecutive%20Bit%20Flips/README.md
class SolutionV2:
    def minKBitFlips(self, nums: list[int], k: int) -> int:
        ans = flipped = 0
        for i, x in enumerate(nums):
            if i >= k and nums[i - k] == -1:
                flipped ^= 1
            if x == flipped:
                if i + k > len(nums):
                    return -1
                flipped ^= 1
                # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                nums[i] = -1
        return ans

Solution = SolutionV1
