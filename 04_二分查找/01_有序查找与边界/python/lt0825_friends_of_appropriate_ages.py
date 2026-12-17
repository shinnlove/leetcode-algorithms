# LeetCode 825 · 适龄的朋友 / Friends Of Appropriate Ages · Medium
# 配套笔记  ../LT_0825_二分查找_适龄的朋友.md
# 手算样例 1（参数列表 → 参考结果）  [[16,16]] → 2
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1138
# https://leetcode.cn/problems/friends-of-appropriate-ages/
# 计数 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0825.Friends%20Of%20Appropriate%20Ages/README.md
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

# 解法 1 · 计数 + 枚举
# 好友请求的条件只依赖两个年龄，且年龄范围仅 $1\ldots 120$，而 $n$ 可达 $2· 10^4$。两两枚举人会重复计算相同年龄对。 先计数每个年龄的人数，再枚举年龄对 $(x,y)$ 判断是否满足三个不等式。同一年龄内部要去掉自己给自己发请求，贡献为 $x·(y-[x=y])$。
# 时间复杂度 O(n + m^2)。其中 n 是数组 ages 的长度，而 m 是年龄的最大值，本题中 m = 121。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0825.Friends%20Of%20Appropriate%20Ages/README.md
class SolutionV1:
    def numFriendRequests(self, ages: list[int]) -> int:
        cnt = [0] * 121
        for x in ages:
            # 样例 1 中的一步  cnt[16]=0, x=16 → cnt[16]=1。
            cnt[x] += 1
        ans = 0
        for ax, x in enumerate(cnt):
            for ay, y in enumerate(cnt):
                if not (ay <= 0.5 * ax + 7 or ay > ax or (ay > 100 and ax < 100)):
                    ans += x * (y - int(ax == ay))
        return ans

Solution = SolutionV1



# 解法 2 · 排序与哈希计数
# 把上面的约束条件理解清楚之后就很简单了。首先我们需要统计个数，然后肯定需要进行排序，然后遍历标记为A，查找满足他的申请条件的B有多少。 对于A,B他们之间有多少对申请？如果A!=B，那么A要向每个B进行申请；如果A==B，那么A要向和他年龄一样大的其他人申请。
# 时间复杂度是O(120 * N)，空间复杂度是O(120).
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/825.%20Friends%20Of%20Appropriate%20Ages%20%E9%80%82%E9%BE%84%E7%9A%84%E6%9C%8B%E5%8F%8B.md
class SolutionV2(object):
    def numFriendRequests(self, ages):
        """
        :type ages: List[int]
        :rtype: int
        """
        count = collections.Counter(ages)
        ages = sorted(count.keys())
        N = len(ages)
        res = 0
        for A in ages:
            for B in range(int(0.5 * A) + 7 + 1, A + 1):
                res += count[A] * (count[B] - int(A == B))
        return res



# 解法 3 · 哈希计数
# 时间 O(a^2 + n), a is the number of ages,，空间 O(a)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/friends-of-appropriate-ages.cpp
# Time:  O(a^2 + n), a is the number of ages,
#                    n is the number of people
# Space: O(a)

import collections


class SolutionV3(object):
    def numFriendRequests(self, ages):
        """
        :type ages: List[int]
        :rtype: int
        """
        def request(a, b):
            return 0.5*a+7 < b <= a

        c = collections.Counter(ages)
        return sum(int(request(a, b)) * c[a]*(c[b]-int(a == b))
                   for a in c
                   for b in c)

