# LeetCode 3445 · 奇偶频次间的最大差值 II / Maximum Difference Between Even and Odd Frequency II · Hard
# 配套笔记  ../LT_3445_滑动窗口_奇偶频次间的最大差值_II.md
# 手算样例 1（参数列表 → 参考结果）  ["12233",4] → -1
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1108
# https://leetcode.cn/problems/maximum-difference-between-even-and-odd-frequency-ii/
# 枚举字符对 + 滑动窗口 + 前缀状态压缩、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3445.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3445.%20Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II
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

# 解法 1 · 枚举字符对 + 滑动窗口 + 前缀状态压缩
# 与 I 不同，这里要在长度至少为 $k$ 的子串上最大化「奇数频次 $a$ 减偶数频次 $b$」。字符只有五种，但子串有 $O(n^2)$ 个。 差 $f_a-f_b$ 是前缀计数之差。奇偶约束把前缀状态压成两位，滑动左端即可查询最小的 $preA-preB$。 枚举有序对 $(a,b)$，右端前进并在长度与 $b$ 的次数足够时收左端，用 $t[2][2]$ 存各奇偶的最小前缀差，再与当前 $curA-curB$ 组合。
# 时间复杂度 O(n／\Sigma／^2)，空间复杂度 O(1)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小（本题为 5）。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3445.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II/README.md
class SolutionV1:
    def maxDifference(self, S: str, k: int) -> int:
        s = list(map(int, S))
        ans = -inf
        for a in range(5):
            for b in range(5):
                if a == b:
                    continue
                curA = curB = 0
                preA = preB = 0
                t = [[inf, inf], [inf, inf]]
                l = -1
                for r, x in enumerate(s):
                    curA += x == a
                    curB += x == b
                    # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                    while r - l >= k and curB - preB >= 2:
                        t[preA & 1][preB & 1] = min(t[preA & 1][preB & 1], preA - preB)
                        # 2. 样例 1 中的一步  l=-1 → l=0。
                        l += 1
                        preA += s[l] == a
                        preB += s[l] == b
                    # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, curA - curB - t[curA & 1 ^ 1][curB & 1])
        return ans

# 解法 2 · 哈希计数
# 时间 O(20n) = O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3445.%20Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II
class SolutionV2:
  def maxDifference(self, s: str, k: int) -> int:
    ans = -math.inf
    permutations = [(a, b) for a in '01234' for b in '01234' if a != b]

    for a, b in permutations:
      # minDiff[(parityA, parityB)] := min(a - b) of all valid windows with
      # parityA and parityB
      minDiff = collections.defaultdict(lambda: math.inf)
      prefixA = [0]  # prefixA[i] := the number of 'a's in s[0..i)
      prefixB = [0]  # prefixB[i] := the number of 'b's in s[0..i)

      l = 0
      for r, c in enumerate(s):
        prefixA.append(prefixA[-1] + int(c == a))
        prefixB.append(prefixB[-1] + int(c == b))
        # 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
        while (r - l + 1 >= k and  # the window size >= k
               prefixA[l] < prefixA[-1] and  # the number of 'a's > 0
               prefixB[l] < prefixB[-1]):  # the number of 'b's > 0
          paritiesKey = (prefixA[l] % 2, prefixB[l] % 2)
          minDiff[paritiesKey] = min(minDiff[paritiesKey],
                                     prefixA[l] - prefixB[l])
          l += 1
        # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, (prefixA[-1] - prefixB[-1]) -
                  minDiff[(1 - prefixA[-1] % 2, prefixB[-1] % 2)])

    return ans

Solution = SolutionV1



# 解法 3 · 前缀和, 双指针, 滑动窗口
# 时间 O(d^2 * n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-difference-between-even-and-odd-frequency-ii.cpp
# Time:  O(d^2 * n)
# Space: O(n)

# prefix sum, two pointers, sliding window
class SolutionV3(object):
    def maxDifference(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        def diff(x, y):
            prefix1, prefix2, prefix = [0]*(len(s)+1), [0]*(len(s)+1), [0]*(len(s)+1)
            for i in range(len(s)):
                prefix1[i+1] = prefix1[i]+int(s[i] == x)
                prefix2[i+1] = prefix2[i]+int(s[i] == y)
                prefix[i+1] = prefix[i]+(int(s[i] == x)-int(s[i] == y))
            result = float("-inf")
            mn = [[float("inf")]*2 for _ in range(2)]
            left = 0
            for right in range(k-1, len(s)):
                # 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                while k <= right-left+1 and prefix1[right+1]-prefix1[left] and prefix2[right+1]-prefix2[left]:
                    i, j = prefix1[left]%2, prefix2[left]%2
                    mn[i][j] = min(mn[i][j], prefix[left])
                    left += 1
                i, j = prefix1[right+1]%2, prefix2[right+1]%2
                # 2. result 是滚动维护的历史最大值。新候选 prefix[right+1]-mn[i^1][j] 不能改进时保留原值。
                result = max(result, prefix[right+1]-mn[i^1][j])
            return result
        
        lookup = set(s)
        return max(diff(x, y) for x in lookup for y in lookup if x != y)
