# LeetCode 2606 · 找到最大开销的子字符串 / Find the Substring With Maximum Cost · Medium
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1668
# https://leetcode.cn/problems/find-the-substring-with-maximum-cost/
# 前缀和 + 维护前缀和的最小值、转化为最大子数组和问题、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2606.Find%20the%20Substring%20With%20Maximum%20Cost/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/101/b/README.md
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

# 解法 1 · 前缀和 + 维护前缀和的最小值
# 子串开销是区间价值和，空串开销为 $0$。若枚举左右端点再求和， $n ≤ 10^5$ 不可行。 固定右端后，最大开销等于当前前缀和减去历史上的最小前缀和（含空前缀 $0$）。因此扫一遍维护前缀和 $tot$ 及其最小值 $mi$，用 $tot-mi$ 更新答案。 字符价值先放入哈希表，未出现的字母取默认序号。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度；而 C 为字符集的大小，本题中 C=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2606.Find%20the%20Substring%20With%20Maximum%20Cost/README.md
class SolutionV1:
    def maximumCostSubstring(self, s: str, chars: str, vals: list[int]) -> int:
        d = {c: v for c, v in zip(chars, vals)}
        ans = tot = mi = 0
        for c in s:
            v = d.get(c, ord(c) - ord('a') + 1)
            tot += v
            ans = max(ans, tot - mi)
            mi = min(mi, tot)
        return ans

# 解法 2 · 转化为最大子数组和问题
# 方法一显式维护全局最小前缀。同一问题等价于最大子数组和：若当前累计为负，则丢弃前缀再从下一个字符开始。 Kadane 形式 $f=max(f,0)+v$ 省去前缀数组，答案同样覆盖空串（初值 $0$）。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度；而 C 为字符集的大小，本题中 C=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2606.Find%20the%20Substring%20With%20Maximum%20Cost/README.md
class SolutionV2:
    def maximumCostSubstring(self, s: str, chars: str, vals: list[int]) -> int:
        d = {c: v for c, v in zip(chars, vals)}
        ans = f = 0
        for c in s:
            v = d.get(c, ord(c) - ord('a') + 1)
            f = max(f, 0) + v
            ans = max(ans, f)
        return ans

# 解法 3 · 哈希计数
# 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间复杂度：O(n+／\Sigma／)，其中 n 为 nums 的长度，／\Sigma／ 为字符集合的大小，本题中字符均为小写字母，所以 ／\Sigma／=26。 空间复杂度：O(／\Sigma／)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/101/b/README.md
class SolutionV3:
    def maximumCostSubstring(self, s: str, chars: str, vals: List[int]) -> int:
        mapping = dict(zip(ascii_lowercase, range(1, 27))) | dict(zip(chars, vals))
        ans = f = 0
        for c in s:
            f = max(f, 0) + mapping[c]
            ans = max(ans, f)
        return ans

Solution = SolutionV1
