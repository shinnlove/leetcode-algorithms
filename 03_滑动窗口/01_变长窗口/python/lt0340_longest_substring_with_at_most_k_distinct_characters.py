# LeetCode 340 · 至多包含 K 个不同字符的最长子串 / Longest Substring with At Most K Distinct Characters · Medium
# 配套笔记  ../LT_0340_滑动窗口_至多包含_K_个不同字符的最长子串.md
# 把种类上限推广到 K。
# 手算样例 1（参数列表 → 参考结果）  ["eceba",2] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #471
# https://leetcode.cn/problems/longest-substring-with-at-most-k-distinct-characters/
# 滑动窗口 + 哈希表、二分查找 + Fixed Size 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0340.Longest%20Substring%20with%20At%20Most%20K%20Distinct%20Characters/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-k-distinct-characters.md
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

# 解法 1 · 滑动窗口 + 哈希表
# 枚举每个起点并向右扩展统计不同字符的个数需要 $O(n^2)$ 时间，在 $n ≤ 5 × 10^4$ 下会超时。由于区间扩展时不同字符数单调不减，可以用哈希表 $cnt$ 维护滑动窗口内的字符计数，用 $l$ 记录窗口左边界。 题目只求最长合法子串的长度，窗口长度只需单调不减：右端纳入字符后，若不同字符数超过 $k$，本次窗口长度无法增长，只需将左边界 $l$ 右移一位以保持原长度，而不必循环收缩至合法状态。遍历结束后，窗口长度 $n - l$ 即为答案。 我们可以使用滑动窗口的思想，用一个哈希表 $cnt$ 记录窗口中每个字符的出现次数，用 $l$ 记录窗口的左边界。 遍历字符串 $s$，每次将右边界的字符加入哈希表 $cnt$，如果哈希表中不同字符的个数超过了 $k$，则将左边界的字符从哈希表中移除，并将左边界 $l$ 右移一位。 注意，在上述过程中，我们不需要循环将窗口的左边界 $l$ 右移，而是直接将其右移一位。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0340.Longest%20Substring%20with%20At%20Most%20K%20Distinct%20Characters/README.md
class SolutionV1:
    def lengthOfLongestSubstringKDistinct(self, s: str, k: int) -> int:
        l = 0
        cnt = Counter()
        for c in s:
            # 1. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[c] += 1
            if len(cnt) > k:
                # 2. cnt 以 s[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[s[l]] -= 1
                if cnt[s[l]] == 0:
                    del cnt[s[l]]
                # 3. 样例 1 中的一步  l=0 → l=1。
                l += 1
        return len(s) - l

# 解法 2 · 二分查找 + Fixed Size 滑动窗口
# The answer has a monotonic property: if we can find a valid substring of length `L`, then there must also exist valid substrings of all lengths less than `L`. This makes binary search applicable. We binary search on the answer length and for each candidate length, use a fixed-size sliding window to check if any window of that size has at most `k` distinct characters.
# 时间: O(n · log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-substring-with-at-most-k-distinct-characters.md
class SolutionV2:
    def lengthOfLongestSubstringKDistinct(self, s: str, k: int) -> int:
        n = len(s)
        if k >= n:
            return n
        left, right = k, n

        def isValid(size):
            counter = collections.Counter(s[:size])
            if len(counter) <= k:
                return True
            for i in range(size, n):
                # 1. counter 以 s[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                counter[s[i]] += 1
                counter[s[i - size]] -= 1
                if counter[s[i - size]] == 0:
                    del counter[s[i - size]]
                if len(counter) <= k:
                    return True
            return False

        # 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
        while left < right:
            mid = (left + right + 1) // 2

            if isValid(mid):
                left = mid
            else:
                right = mid - 1

        return left

Solution = SolutionV1
