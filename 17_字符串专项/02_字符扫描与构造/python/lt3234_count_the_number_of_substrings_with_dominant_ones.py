# LeetCode 3234 · 统计 1 显著的字符串的数量 / Count the Number of Substrings With Dominant Ones · Medium
# 配套笔记  ../LT_3234_字符串专项_统计_1_显著的字符串的数量.md
# 手算样例 1（参数列表 → 参考结果）  ["00011"] → 5
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #832
# https://leetcode.cn/problems/count-the-number-of-substrings-with-dominant-ones/
# 预处理 + 枚举、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3234.Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3234.%20Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones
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

# 解法 1 · 预处理 + 枚举
# 子串需满足 $c_1≥ c_0^2$。 $n≤ 4× 10^4$，枚举两端再计数为平方。由不等式知 $c_0≤\sqrt{n}$，固定左端后只需跳着枚举接下来的若干个 $0$。 预处理 $nxt[i]$ 为 $i$ 起第一个 $0$ 的位置。对每个左端 $i$，沿 $0$ 的位置跳转并更新 $c_0$，在 $c_1$ 足够时把右端可滑动的长度计入。每起点至多 $O(\sqrt{n})$ 次跳跃。 根据题目描述，显著字符串满足 $cnt_1 ≥ cnt_0^2$，那么 $cnt_0$ 的最大值不超过 $\sqrt{n}$，其中 $n$ 是字符串的长度。因此我们可以枚举 $cnt_0$ 的值，然后计算满足条件的子字符串数量。 我们首先预处理字符串中每个位置开始的第一个 $0$ 的位置，存储在数组 $nxt$ 中，其中 $nxt[i]$ 表示从位置 $i$ 开始的第一个 $0$ 的位置，如果不存在则为 $n$。
# 时间复杂度 O(n √{n})，空间复杂度 O(n)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3234.Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones/README.md
class SolutionV1:
    def numberOfSubstrings(self, s: str) -> int:
        n = len(s)
        # 样例 1 中的一步  n=5 → nxt=[5,5,5,5,5,5]。
        nxt = [n] * (n + 1)
        for i in range(n - 1, -1, -1):
            nxt[i] = nxt[i + 1]
            if s[i] == "0":
                nxt[i] = i
        ans = 0
        for i in range(n):
            cnt0 = int(s[i] == "0")
            j = i
            while j < n and cnt0 * cnt0 <= n:
                cnt1 = (nxt[j + 1] - i) - cnt0
                if cnt1 >= cnt0 * cnt0:
                    ans += min(nxt[j + 1] - j, cnt1 - cnt0 * cnt0 + 1)
                j = nxt[j + 1]
                cnt0 += 1
        return ans

# 解法 2 · 双指针
# 时间 O(n√{n})，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3234.%20Count%20the%20Number%20of%20Substrings%20With%20Dominant%20Ones
class SolutionV2:
  def numberOfSubstrings(self, s: str) -> int:
    ans = 0
    #    z^2 + z = n.
    # => z^2 + z - n = 0.
    # => z = (-1 + sqrt(1 + 4n)) / 2.
    maxZero = (-1 + math.sqrt(1 + 4 * len(s))) // 2

    # Iterate through all possible number of 0s.
    for zero in range(int(maxZero) + 1):
      lastInvalidPos = -1
      count = [0, 0]
      l = 0
      for r, c in enumerate(s):
        # count 以 int(c) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[int(c)] += 1
        # Try to shrink the window to maintain the "minimum" length of the
        # valid substring.
        while l < r:
          if s[l] == '0' and count[0] > zero:
            count[0] -= 1  # Remove an extra '0'.
            lastInvalidPos = l
            l += 1
          elif s[l] == '1' and count[1] - 1 >= zero * zero:
            count[1] -= 1  # Remove an extra '1'.
            l += 1
          else:
            break  # Cannot remove more characters.
        if count[0] == zero and count[1] >= zero * zero:
          # Add valid substrings ending in s[r] to the answer. They are
          # s[lastInvalidPos + 1..r], s[lastInvalidPos + 2..r], ..., s[l..r].
          ans += l - lastInvalidPos

    return ans

Solution = SolutionV1



# 解法 3 · 双指针, 滑动窗口
# 时间 O(n * sqrt(n)) = O(n^(3/2))，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-the-number-of-substrings-with-dominant-ones.cpp

class SolutionV3(object):
    def numberOfSubstrings(self, s):
        """
        :type s: str
        :rtype: int
        """
        result = 0
        idxs = [-1]+[i for i, x in enumerate(s) if x == '0']+[len(s)]
        for c in range(int((-1+(1+4*len(s))**0.5)/2)+1):  # since c^2 <= n-c, thus c <= (-1+(1+4*n)**0.5)/2
            left = right = 1
            for i in range(len(s)):
                if idxs[right] == i:
                    right += 1
                if right-left == c+1:
                    left += 1
                if not (right-left == c and ((i-idxs[left-1])-c) >= c**2):
                    continue
                result += min(min(idxs[left], i)-idxs[left-1], ((i-idxs[left-1])-c)-c**2+1)
        return result


# Time:  O(n * sqrt(n)) = O(n^(3/2))
# Space: O(1)
# two pointers, sliding window
class Solution_TLEV3(object):
    def numberOfSubstrings(self, s):
        """
        :type s: str
        :rtype: int
        """
        result = 0
        for c in range(int((-1+(1+4*len(s))**0.5)/2)+1):  # since c^2 <= n-c, thus c <= (-1+(1+4*n)**0.5)/2
            cnt = [0]*2
            left = curr = 0
            for right in range(len(s)):
                # 1. cnt 以 s[right] == '1' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[s[right] == '1'] += 1
                while cnt[0] == c+1:
                    # 2. cnt 以 s[left] == '1' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt[s[left] == '1'] -= 1
                    left += 1
                if not (cnt[0] == c and cnt[1] >= c**2):
                    continue
                for curr in range(max(curr, left), right):
                    if s[curr] == '0':
                        break
                else:
                    curr = right
                result += min(curr-left+1, cnt[1]-c**2+1)
        return result
