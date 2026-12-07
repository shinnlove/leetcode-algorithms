# LeetCode 3545 · 不同字符数量最多为 K 时的最少删除数 / Minimum Deletions for At Most K Distinct Characters · Easy
# 15_贪心 / 01_局部选择与证明 · 全局 #1161
# https://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters/
# 计数 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3545.Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters/README.md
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

# 解法 1 · 计数 + 贪心
# 至多保留 $k$ 种不同字符，删除次数等于丢掉的那些字符的出现次数之和。为使删除最少，应丢掉频次最小的若干种。 计数后将频次数组排序，累加除最大 $k$ 个以外的值。字符集大小为 $26$，排序可视为常数。
# 时间复杂度 O(／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3545.Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters/README.md
class SolutionV1:
    def minDeletion(self, s: str, k: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sum(sorted(Counter(s).values())[:-k])

Solution = SolutionV1



# 解法 2 · 频数表, 计数排序, 贪心
# 完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。
# 时间 O(n + 26)，空间 O(n + 26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-deletions-for-at-most-k-distinct-characters.cpp
# Time:  O(n + 26)
# Space: O(n + 26)

# freq table, counting sort, greedy
class SolutionV2(object):
    def minDeletion(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        cnt = [0]*26
        for x in s:
            cnt[ord(x)-ord('a')] += 1
        cnt2 = [0]*(max(cnt)+1)
        for x in cnt:
            cnt2[x] += 1
        result = 0
        total = 26-k
        for i, x in enumerate(cnt2):
            c = min(total, x)
            result += i*c
            total -= c
            if total == 0:
                break
        return result



# 解法 3 · 排序
# 代码使用字符编码表。与首解相比，省去散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间复杂度：O(n + ／\Sigma／log ／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/449/a/README.md
class SolutionV3:
    def minDeletion(self, s: str, k: int) -> int:
        cnt = [0] * 26
        for b in s:
            cnt[ord(b) - ord('a')] += 1

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        cnt.sort()
        return sum(cnt[:-k])
