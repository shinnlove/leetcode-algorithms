# LeetCode 2574 · 左右元素和的差值 / Left and Right Sum Differences · Easy
# 配套笔记  ../LT_2574_前后缀与差分_左右元素和的差值.md
# 手算样例 1（参数列表 → 参考结果）  [[10,4,8,3]] → [15,1,11,22]
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #600
# https://leetcode.cn/problems/left-and-right-sum-differences/
# 前缀和、$O(1)$ extra space
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2574.Left%20and%20Right%20Sum%20Differences/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2574.%20Left%20and%20Right%20Sum%20Differences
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

# 解法 1 · 前缀和
# 每位输出左侧和与右侧和之差的绝对值。预存左右前缀数组可行，但一次扫描即可：先把总和放在右侧，经过 $x$ 时先从右侧减去再记 $|l-r|$，最后把 $x$ 并入左侧。 我们定义变量 $l$ 表示数组 $nums$ 中下标 $i$ 左侧元素之和，变量 $r$ 表示数组 $nums$ 中下标 $i$ 右侧元素之和。初始时 $l = 0$, $r = \sum_{i = 0}^{n - 1} nums[i]$。 遍历数组 $nums$，对于当前遍历到的数字 $x$，我们更新 $r = r - x$，此时 $l$ 和 $r$ 分别表示数组 $nums$ 中下标 $i$ 左侧元素之和和右侧元素之和。我们将 $l$ 和 $r$ 的差的绝对值加入答案数组 $ans$ 中，然后更新 $l = l + x$。 遍历结束，返回答案数组 $ans$ 即可。 相似题目： - 0724. 寻找数组的中心下标 - 1991. 找到数组的中间位置
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2574.Left%20and%20Right%20Sum%20Differences/README.md
class SolutionV1:
    def leftRightDifference(self, nums: list[int]) -> list[int]:
        l, r = 0, sum(nums)
        ans = []
        for x in nums:
            # 样例 1 中的一步  r=25, x=10 → r=15。
            r -= x
            ans.append(abs(l - r))
            l += x
        return ans

# 解法 2 · $O(1)$ extra space
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2574.%20Left%20and%20Right%20Sum%20Differences
class SolutionV2:
  def leftRightDifference(self, nums: list[int]) -> list[int]:
    n = len(nums)
    leftSum = [0] * n
    rightSum = [0] * n
    prefix = 0
    suffix = 0

    for i in range(n):
      # 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if i > 0:
        prefix += nums[i - 1]
      leftSum[i] = prefix

    for i in range(n - 1, -1, -1):
      if i + 1 < n:
        suffix += nums[i + 1]
      rightSum[i] = suffix

    return [abs(l - r) for l, r in zip(leftSum, rightSum)]

Solution = SolutionV1
