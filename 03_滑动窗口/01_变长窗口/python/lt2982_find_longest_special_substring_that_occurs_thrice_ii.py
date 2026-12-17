# LeetCode 2982 · 找出出现至少三次的最长特殊子字符串 II / Find Longest Special Substring That Occurs Thrice II · Medium
# 03_滑动窗口 / 01_变长窗口 · 全局 #1744
# https://leetcode.cn/problems/find-longest-special-substring-that-occurs-thrice-ii/
# 二分查找 + 滑动窗口计数、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2982.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2982.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II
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

# 解法 1 · 二分查找 + 滑动窗口计数
# 题意与 I 相同，但 $n ≤ 5 × 10^5$，不能对每个长度暴力建表。可行性对长度仍单调，二分 $x$ 后对每段 run 用 $max(0, L-x+1)$ 计数，总检查 $O(n log n)$。 实现与 I 的方法一相同，仅数据范围要求必须采用对数轮而非把所有子串放入哈希表。
# 时间复杂度 O((n + ／\Sigma／) log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 表示字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2982.Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II/README.md
class SolutionV1:
    def maximumLength(self, s: str) -> int:
        def check(x: int) -> bool:
            cnt = defaultdict(int)
            i = 0
            while i < n:
                j = i + 1
                while j < n and s[j] == s[i]:
                    j += 1
                cnt[s[i]] += max(0, j - i - x + 1)
                i = j
            return max(cnt.values()) >= 3

        n = len(s)
        l, r = 0, n
        while l < r:
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return -1 if l == 0 else l

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return max(getMaxFreq(count) for count in counts)` 给出了这一版最终取值的位置。
# 时间 O(26n) = O(n)，空间 O(26n) = O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2982.%20Find%20Longest%20Special%20Substring%20That%20Occurs%20Thrice%20II
class SolutionV2:
  def maximumLength(self, s: str) -> int:
    n = len(s)
    runningLen = 0
    prevLetter = '@'
    # counts[i][j] := the frequency of ('a' + i) repeating j times
    counts = [[0] * (n + 1) for _ in range(26)]

    for c in s:
      if c == prevLetter:
        runningLen += 1
        counts[ord(c) - ord('a')][runningLen] += 1
      else:
        runningLen = 1
        counts[ord(c) - ord('a')][runningLen] += 1
        prevLetter = c

    def getMaxFreq(count: list[int]) -> int:
      """Returns the maximum frequency that occurs more than three times."""
      times = 0
      for freq in range(n, 0, -1):
        times += count[freq]
        if times >= 3:
          return freq
      return -1

    return max(getMaxFreq(count) for count in counts)

Solution = SolutionV1



# 解法 3 · string, 哈希表
# 代码使用二维状态表、字符编码表。与首解相比，省去二分定位、散列表、递归调用。 完整实现位于本题的 Python 文件。返回处 `return result if result else -1` 给出了这一版最终取值的位置。
# 时间 O(26 * 3 + n * 3)，空间 O(26 * 3)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-longest-special-substring-that-occurs-thrice-ii.cpp
# Time:  O(26 * 3 + n * 3)
# Space: O(26 * 3)

# string, hash table
class SolutionV3(object):
    def maximumLength(self, s):
        """
        :type s: str
        :rtype: int
        """
        lookup = [[0]*3 for _ in range(26)]
        result = cnt = 0
        for i, c in enumerate(s):
            cnt += 1
            if i+1 != len(s) and s[i+1] == s[i]:
                continue
            curr = lookup[ord(c)-ord('a')]
            for j in range(len(curr)):
                if curr[j] < cnt:
                    cnt, curr[j] = curr[j], cnt
            cnt = 0
            result = max(result, max(curr[0]-2, min(curr[0]-1, curr[1]), curr[2]))
        return result if result else -1
