# LeetCode 2268 · 最少按键次数 / Minimum Number of Keypresses · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #1719
# https://leetcode.cn/problems/minimum-number-of-keypresses/
# 计数 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2268.Minimum%20Number%20of%20Keypresses/README.md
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
# 九个按键，每个最多映射三个字母，按键次数等于该字母在映射中的位置。 $|s| ≤ 10^5$，应让出现次数多的字母占用靠前的键位。 统计频率后从大到小排列：前 $9$ 个字母各按 $1$ 次，接下来 $9$ 个按 $2$ 次，以此类推。第 $i$ 个频率乘当前层数 $k$，每放满 $9$ 个就把 $k$ 加一。
# 时间复杂度 O(n + ／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符串 s 中出现的字符集合，本题中 \Sigma 是小写字母集合，因此 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2268.Minimum%20Number%20of%20Keypresses/README.md
class SolutionV1:
    def minimumKeypresses(self, s: str) -> int:
        cnt = Counter(s)
        ans, k = 0, 1
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        for i, x in enumerate(sorted(cnt.values(), reverse=True), 1):
            ans += k * x
            if i % 9 == 0:
                k += 1
        return ans

Solution = SolutionV1



# 解法 2 · 贪心, 排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-keypresses.cpp
# Time:  O(n)
# Space: O(1)

import collections


# greedy, sort
class SolutionV2(object):
    def minimumKeypresses(self, s):
        """
        :type s: str
        :rtype: int
        """
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sum(cnt*(i//9+1) for i, cnt in enumerate(sorted(collections.Counter(s).values(), reverse=True)))
