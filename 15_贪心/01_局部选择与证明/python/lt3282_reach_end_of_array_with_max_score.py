# LeetCode 3282 · 到达数组末尾的最大得分 / Reach End of Array With Max Score · Medium
# 配套笔记  ../LT_3282_贪心_到达数组末尾的最大得分.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,1,5]] → 7
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1813
# https://leetcode.cn/problems/reach-end-of-array-with-max-score/
# 贪心、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3282.Reach%20End%20of%20Array%20With%20Max%20Score/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3282.%20Reach%20End%20of%20Array%20With%20Max%20Score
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
# 从 $i$ 跳到 $j$ 得 $(j-i)× nums[i]$，可理解为中间每走一格都加上 $nums[i]$。 $n≤ 10^5$，若某次跳到更小的 $nums[j]$ 再出发，中间那些格用 $nums[i]$ 计价更优，故不应跳到更小值。 维护从左到当前的最大值 $mx$，对除终点外的每一格累加 $mx$。等价于总是在「历史最大」上停留到必须离开。线性。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3282.Reach%20End%20of%20Array%20With%20Max%20Score/README.md
class SolutionV1:
    def findMaximumScore(self, nums: list[int]) -> int:
        ans = mx = 0
        for x in nums[:-1]:
            # mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x)
            ans += mx
        return ans

# 解法 2 · 前缀和
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3282.%20Reach%20End%20of%20Array%20With%20Max%20Score
class SolutionV2:
  # Similar to 3205. Maximum Array Hopping Score I
  def findMaximumScore(self, nums: list[int]) -> int:
    return sum(itertools.accumulate(nums[:-1], max))

Solution = SolutionV1
