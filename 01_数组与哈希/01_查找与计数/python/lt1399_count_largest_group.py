# LeetCode 1399 · 统计最大组的数目 / Count Largest Group · Easy
# 配套笔记  ../LT_1399_数组与哈希_统计最大组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [13] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #838
# https://leetcode.cn/problems/count-largest-group/
# 哈希表或数组、逐项迭代、暴力枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1399.Count%20Largest%20Group/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1399.%20Count%20Largest%20Group
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/23/a/1399.md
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

# 解法 1 · 哈希表或数组
# $1$ 到 $n$ 按数位和分组，问最大组的组数。 $n ≤ 10^4$，数位和不超过 $36$。枚举每个数累加数位和，用计数表维护各组大小，同步更新当前最大组大小及其出现次数。 我们注意到数字范围不超过 $10^4$，因此数位和的范围也不超过 $9 × 4 = 36$，因此我们可以用哈希表或者一个长度为 $40$ 的数组 $cnt$ 来统计每个数位和的个数，用一个变量 $mx$ 表示最大的数位和个数。 我们在 $[1,..n]$ 中枚举每个数，计算其数位和 $s$，然后将 $cnt[s]$ 加 $1$，如果 $mx \lt cnt[s]$，则更新 $mx = cnt[s]$，并将 $ans$ 置为 $1$，如果 $mx = cnt[s]$，则将 $ans$ 加 $1$。 最后返回 $ans$ 即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为给定的数字。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1399.Count%20Largest%20Group/README.md
class SolutionV1:
    def countLargestGroup(self, n: int) -> int:
        cnt = Counter()
        ans = mx = 0
        for i in range(1, n + 1):
            s = 0
            while i:
                # 1. 样例 1 中的一步  s=0, i=1 → s=1。
                s += i % 10
                i //= 10
            # 2. cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s] += 1
            if mx < cnt[s]:
                mx = cnt[s]
                ans = 1
            elif mx == cnt[s]:
                # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1399.%20Count%20Largest%20Group
class SolutionV2:
  def countLargestGroup(self, n: int) -> int:
    count = [0] * (9 * 4 + 1)
    for i in range(1, n + 1):
      # count 以 self._getDigitSum(i) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      count[self._getDigitSum(i)] += 1
    return count.count(max(count))

  def _getDigitSum(self, num: int) -> int:
    return sum(int(digit) for digit in str(num))

# 解法 3 · 暴力枚举
# 时间复杂度：O(nlog n)。每个数字需要 O(log n) 的时间计算数位和。 空间复杂度：O(Dlog n)，其中 D=9。有 O(Dlog n) 个不同的数位和。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/23/a/1399.md
class SolutionV3:
    def countLargestGroup(self, n: int) -> int:
        m = len(str(n))
        cnt = [0] * (m * 9 + 1)  # 数位和 <= 9m
        max_cnt = ans = 0
        for i in range(1, n + 1):
            ds = sum(map(int, str(i)))
            # 1. cnt 以 ds 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ds] += 1
            # 维护 max_cnt 以及 max_cnt 的出现次数
            if cnt[ds] > max_cnt:
                max_cnt = cnt[ds]
                ans = 1
            elif cnt[ds] == max_cnt:
                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

Solution = SolutionV1
