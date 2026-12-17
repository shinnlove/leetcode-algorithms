# LeetCode 2126 · 摧毁小行星 / Destroying Asteroids · Medium
# 配套笔记  ../LT_2126_贪心_摧毁小行星.md
# 手算样例 1（参数列表 → 参考结果）  [10,[3,9,19,5,21]] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1945
# https://leetcode.cn/problems/destroying-asteroids/
# 排序 + 贪心、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2126.Destroying%20Asteroids/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/274/c/2126.md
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

# 解法 1 · 排序 + 贪心
# 行星可吸收质量不超过自身的小行星并增加质量。若先打大的，可能因当前质量不足而失败，即使较小的本可先被吸收。质量总和与顺序都影响可行性。 先吸收较小者只会让质量单调变大，不会阻碍之后对更大者的比较，因而按质量升序贪心是安全的。 $n≤ 10^5$，排序后一次扫描即可。 将 $asteroids$ 排序，若途中出现 $mass<x$ 则失败，否则把 $x$ 加入 $mass$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是小行星的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2126.Destroying%20Asteroids/README.md
class SolutionV1:
    def asteroidsDestroyed(self, mass: int, asteroids: list[int]) -> bool:
        # 1. 先确定 asteroids 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        asteroids.sort()
        for x in asteroids:
            if mass < x:
                return False
            # 2. 样例 1 中的一步  mass=10, x=3 → mass=13。
            mass += x
        return True

# 解法 2 · 优化前
# 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间复杂度：O(n + log U) 或 O(n)，其中 n 是 asteroids 的长度，U=max(asteroids)。O(n) 做法可以参考【Python3 写法二】。 空间复杂度：O(log U) 或 O(min(n,log U))。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/274/c/2126.md
class SolutionV2:
    def asteroidsDestroyed(self, mass: int, asteroids: List[int]) -> bool:
        mn = defaultdict(lambda: inf)
        sum_ = defaultdict(int)
        mask = 0

        for x in asteroids:
            i = x.bit_length() - 1
            mn[i] = min(mn[i], x)
            sum_[i] += x
            mask |= 1 << i

        while mask:
            lowbit = mask & -mask  # mask 的最低位
            i = lowbit.bit_length() - 1
            if mass < mn[i]:  # 无法摧毁这组的任意小行星
                return False
            mass += sum_[i]  # 获得这组小行星的质量
            mask ^= lowbit  # 移除 mask 的最低位
        return True

Solution = SolutionV1
