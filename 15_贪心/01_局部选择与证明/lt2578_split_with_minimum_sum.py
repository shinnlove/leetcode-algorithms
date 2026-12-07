# LeetCode 2578 · 最小和分割 / Split With Minimum Sum · Easy
# 15_贪心 / 01_局部选择与证明 · 全局 #1418
# https://leetcode.cn/problems/split-with-minimum-sum/
# 计数 + 贪心、排序 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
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
# 把 $num$ 的数位分成两个整数，使二者之和最小。高位应尽量小，故较小的数位应轮流放到两个数的高位。 统计 $0$– $9$ 的次数后，从小到大交替接到两个数的末尾，等价于让两个数的位数尽量接近且高位都尽量小。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为 num 的位数；而 C 为 num 中不同数字的个数，本题中 C ≤ 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
class SolutionV1:
    def splitNum(self, num: int) -> int:
        cnt = Counter()
        n = 0
        while num:
            cnt[num % 10] += 1
            num //= 10
            n += 1
        ans = [0] * 2
        j = 0
        for i in range(n):
            while cnt[j] == 0:
                j += 1
            cnt[j] -= 1
            ans[i & 1] = ans[i & 1] * 10 + j
        return sum(ans)

# 解法 2 · 排序 + 贪心
# 方法一用手写计数保证线性。位数至多十位，排序字符串后取偶数位与奇数位分别拼成两个整数，分配规则相同，实现更短。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 num 的位数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
class SolutionV2:
    def splitNum(self, num: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        s = sorted(str(num))
        return int(''.join(s[::2])) + int(''.join(s[1::2]))

Solution = SolutionV1
