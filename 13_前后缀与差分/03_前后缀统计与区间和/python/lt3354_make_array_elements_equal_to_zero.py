# LeetCode 3354 · 使数组元素等于零 / Make Array Elements Equal to Zero · Easy
# 配套笔记  ../LT_3354_前后缀与差分_使数组元素等于零.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,2,0,3]] → 2
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #926
# https://leetcode.cn/problems/make-array-elements-equal-to-zero/
# 枚举 + 前缀和、$O(n)$ space
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3354.Make%20Array%20Elements%20Equal%20to%20Zero/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3354.%20Make%20Array%20Elements%20Equal%20to%20Zero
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

# 解法 1 · 枚举 + 前缀和
# 从某个 $0$ 出发，遇到正数则减一并转向，问有多少起点与初始方向能使数组归零。 $n$ 允许线性枚举每个 $0$。 过程等价于左右两侧的总和需要匹配：左右相等则可朝任一方向；相差 $1$ 时只能先走向较大的一侧。 用前缀和 $l$ 与总和 $s$ 在一次遍历中判断每个 $0$，避免模拟每次移动。 假设我们初始向左移动，遇到了一个非零元素，那么我们就需要将这个元素减一，然后改变移动方向，继续移动。 因此，我们可以维护每个零值元素左侧的元素和 $l$，右侧元素的和 $s - l$。如果 $l = s - l$，即左侧元素和等于右侧元素和，那么我们可以选择当前零值元素，向左或向右移动，答案加 $2$；如果 $|l - (s - l)| = 1$，此时如果左侧元素和更大，那么我们可以选择当前零值元素，向左移动，答案加 $1$，如果右侧元素和更大，那么我们可以选择当前零值元素，向右移动，答案加 $1$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3354.Make%20Array%20Elements%20Equal%20to%20Zero/README.md
class SolutionV1:
    def countValidSelections(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[1,0,2,0,3] → s=6。
        s = sum(nums)
        ans = l = 0
        for x in nums:
            if x:
                l += x
            elif l * 2 == s:
                # 2. 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 2
            elif abs(l * 2 - s) == 1:
                # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

# 解法 2 · $O(n)$ space
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3354.%20Make%20Array%20Elements%20Equal%20to%20Zero
class SolutionV2:
  def countValidSelections(self, nums: list[int]) -> int:
    ans = 0
    prefix = 0
    suffix = sum(nums)

    for i, num in enumerate(nums):
      suffix -= num
      prefix += num
      # 边界自测  令 num 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if num > 0:
        continue
      if prefix == suffix:
        ans += 2  # Go to either direction.
      if abs(prefix - suffix) == 1:
        ans += 1  # Go to the direction with the larger sum.

    return ans

Solution = SolutionV1
