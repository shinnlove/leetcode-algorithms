# LeetCode 2516 · 每种字符至少取 K 个 / Take K of Each Character From Left and Right · Medium
# 配套笔记  ../LT_2516_滑动窗口_每种字符至少取_K_个.md
# 手算样例 1（参数列表 → 参考结果）  ["aabaaaacaabc",2] → 8
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1291
# https://leetcode.cn/problems/take-k-of-each-character-from-left-and-right/
# 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2516.Take%20K%20of%20Each%20Character%20From%20Left%20and%20Right/README.md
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

# 解法 1 · 滑动窗口
# 每次只能从当前串的左端或右端取走一个字符，要使 $a,b,c$ 各至少取到 $k$ 个，并最小化取走次数。枚举左右各取多少在 $n≤ 10^5$ 下为平方级。 取走的是一段前缀加一段后缀，留下的是中间一个窗口。等价于在剩余字符中每种仍不少于 $k$ 的前提下最大化窗口。先统计全串频次，不足则无解；再滑动窗口扩大右端、在某种字符不足 $k$ 时收缩左端，最长合法窗口对应最少取走长度。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2516.Take%20K%20of%20Each%20Character%20From%20Left%20and%20Right/README.md
class SolutionV1:
    def takeCharacters(self, s: str, k: int) -> int:
        # 1. 样例 1 中的一步  s="aabaaaacaabc" → cnt={"a":8,"b":2,"c":2}。
        cnt = Counter(s)
        if any(cnt[c] < k for c in "abc"):
            return -1
        mx = j = 0
        for i, c in enumerate(s):
            # 2. cnt 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[c] -= 1
            while cnt[c] < k:
                # 3. cnt 以 s[j] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[s[j]] += 1
                j += 1
            # 4. mx 是滚动维护的历史最大值。新候选 i - j + 1 不能改进时保留原值。
            mx = max(mx, i - j + 1)
        return len(s) - mx

Solution = SolutionV1



# 解法 2 · 滑动窗口, 双指针
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/take-k-of-each-character-from-left-and-right.cpp
# Time:  O(n)
# Space: O(1)

# sliding window, two pointers
class SolutionV2(object):
    def takeCharacters(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        cnt = [0]*3
        for c in s:
            # 1. cnt 以 ord(c)-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ord(c)-ord('a')] += 1
        if min(cnt) < k:
            return -1
        result = left = 0
        for right in range(len(s)):
            # 2. cnt 以 ord(s[right])-ord('a') 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[ord(s[right])-ord('a')] -= 1
            while cnt[ord(s[right])-ord('a')] < k:
                # 3. cnt 以 ord(s[left])-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[ord(s[left])-ord('a')] += 1
                left += 1
            result = max(result, right-left+1)
        return len(s)-result
