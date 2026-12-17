# LeetCode 3090 · 每个字符最多出现两次的最长子字符串 / Maximum Length Substring With Two Occurrences · Easy
# 配套笔记  ../LT_3090_滑动窗口_每个字符最多出现两次的最长子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["bcbbbcba"] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #577
# https://leetcode.cn/problems/maximum-length-substring-with-two-occurrences/
# 双指针、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3090.Maximum%20Length%20Substring%20With%20Two%20Occurrences/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3090.%20Maximum%20Length%20Substring%20With%20Two%20Occurrences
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

# 解法 1 · 双指针
# 子串中每个字符至多出现两次。 $n ≤ 100$，枚举子串可行，但约束是典型的滑动窗口。 右端纳入字符后，若某计数超过 $2$，左端必须右移直到该计数回到 $2$。窗口合法时更新最大长度。 哈希计数配合双指针一遍扫描。 我们用两个指针 $l$ 和 $r$ 来维护一个滑动窗口，用一个数组 $cnt$ 来记录窗口中每个字符的出现次数。 每一次，我们将指针 $r$ 对应的字符 $c$ 加入窗口，然后判断 $cnt[c]$ 是否大于 $2$，如果大于 $2$，则将指针 $l$ 循环右移，直到 $cnt[c]$ 小于等于 $2$。此时，我们更新答案 $ans = max(ans, r - l + 1)$。 最终，我们返回答案 $ans$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 \Sigma 为字符集，本题中 \Sigma = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3090.Maximum%20Length%20Substring%20With%20Two%20Occurrences/README.md
class SolutionV1:
    def maximumLengthSubstring(self, s: str) -> int:
        ans = l = 0
        cnt = defaultdict(int)
        for r, c in enumerate(s):
            # 1. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[c] += 1
            while cnt[c] > 2:
                # 2. cnt 以 s[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[s[l]] -= 1
                l += 1
            # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans = max(ans, r - l + 1)
        return ans

# 解法 2 · 哈希计数
# 时间 O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3090.%20Maximum%20Length%20Substring%20With%20Two%20Occurrences
class SolutionV2:
  def maximumLengthSubstring(self, s: str) -> int:
    ans = 0
    count = collections.Counter()

    l = 0
    for r, c in enumerate(s):
      # 1. count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      count[c] += 1
      while count[c] > 2:
        # 2. count 以 s[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        count[s[l]] -= 1
        l += 1
      # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1)

    return ans

Solution = SolutionV1



# 解法 3 · 频数表, 滑动窗口, 双指针
# 时间 O(n + 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-length-substring-with-two-occurrences.cpp
# Time:  O(n + 26)
# Space: O(26)

# freq table, sliding window, two pointers
class SolutionV3(object):
    def maximumLengthSubstring(self, s):
        """
        :type s: str
        :rtype: int
        """
        COUNT = 2
        result = 0
        cnt = [0]*26
        left = invalid_cnt = 0
        for right, x in enumerate(s):
            if cnt[ord(x)-ord('a')] == COUNT:
                invalid_cnt += 1
            # 1. cnt 以 ord(x)-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ord(x)-ord('a')] += 1
            if invalid_cnt:
                # 2. cnt 以 ord(s[left])-ord('a') 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[ord(s[left])-ord('a')] -= 1
                if cnt[ord(s[left])-ord('a')] == COUNT:
                    invalid_cnt -= 1
                left += 1
        # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
        return right-left+1


