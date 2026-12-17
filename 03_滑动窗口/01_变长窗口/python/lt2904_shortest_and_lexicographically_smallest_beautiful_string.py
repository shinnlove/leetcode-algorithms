# LeetCode 2904 · 最短且字典序最小的美丽子字符串 / Shortest and Lexicographically Smallest Beautiful String · Medium
# 配套笔记  ../LT_2904_滑动窗口_最短且字典序最小的美丽子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["100011001",3] → "11001"
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1532
# https://leetcode.cn/problems/shortest-and-lexicographically-smallest-beautiful-string/
# 枚举、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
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

# 解法 1 · 枚举
# 美丽子串含恰好 $k$ 个 $1$。 $n ≤ 100$，枚举全部 $O(n^2)$ 个子串并统计 $1$ 的个数可行。对每个合法子串，按「更短优先，长度相同则字典序更小」更新答案即可。 实现中左端点 $i$ 固定后，右端点从 $i+k$ 起扫，因至少需要 $k$ 个字符才能放下 $k$ 个 $1$。
# 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
class SolutionV1:
    def shortestBeautifulSubstring(self, s: str, k: int) -> str:
        n = len(s)
        ans = ""
        for i in range(n):
            for j in range(i + k, n + 1):
                # 样例 1 中的一步  s="100011001", i=0, j=3 → t="100"。
                t = s[i:j]
                if t.count("1") == k and (
                    not ans or j - i < len(ans) or (j - i == len(ans) and t < ans)
                ):
                    ans = t
        return ans

# 解法 2 · 双指针
# 枚举在 $n=100$ 时尚可，但对每个子串调用 $count$ 会重复扫描同一区间。美丽子串对应窗口内 $1$ 的个数恰为 $k$，且去掉前导 $0$ 不会减少 $1$ 的个数，因而最短候选必无前导零。 用双指针维护窗口：右端纳入字符，当 $1$ 的个数超过 $k$ 或左端为 $0$ 时收缩左端。每当个数恰为 $k$，再与当前最优串比较长度与字典序。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
class SolutionV2:
    def shortestBeautifulSubstring(self, s: str, k: int) -> str:
        i = j = cnt = 0
        n = len(s)
        ans = ""
        # 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while j < n:
            cnt += s[j] == "1"
            while cnt > k or (i < j and s[i] == "0"):
                cnt -= s[i] == "1"
                i += 1
            j += 1
            if cnt == k and (
                not ans or j - i < len(ans) or (j - i == len(ans) and s[i:j] < ans)
            ):
                ans = s[i:j]
        return ans

Solution = SolutionV1



# 解法 3 · 双指针, 滑动窗口
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-and-lexicographically-smallest-beautiful-string.cpp
# Time:  O(n^2)
# Space: O(1)

# two pointers, sliding window
class SolutionV3(object):
    def shortestBeautifulSubstring(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: str
        """
        def check(r1, r2):
            if r1[1]-r1[0]+1 > r2[1]-r2[0]+1:
                return False
            if r1[1]-r1[0]+1 < r2[1]-r2[0]+1:
                return True
            for i, j in zip(range(r1[0], r1[1]+1), range(r2[0], r2[1]+1)):
                if s[i] != s[j]:
                    return s[i] < s[j]
            return False
    
        result = []
        left = curr = 0
        for right in range(len(s)):
            curr += s[right] == '1'
            # 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while curr == k+1:
                curr -= s[left] == '1'
                left += 1
            while left < len(s) and s[left] == '0':
                left += 1
            if curr == k:
                if not result or check([left, right], result):
                    result = [left, right]
        return s[result[0]:result[1]+1] if result else ""
