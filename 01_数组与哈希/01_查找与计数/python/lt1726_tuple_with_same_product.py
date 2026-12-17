# LeetCode 1726 · 同积元组 / Tuple with Same Product · Medium
# 配套笔记  ../LT_1726_数组与哈希_同积元组.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,4,6]] → 8
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #878
# https://leetcode.cn/problems/tuple-with-same-product/
# 组合数 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1726.Tuple%20with%20Same%20Product/README.md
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

# 解法 1 · 组合数 + 哈希表
# 满足 $a· b=c· d$ 的互异四元组，每个乘积若对应 $v$ 对，则可组成 $\binom{v}{2}$ 组，每组对应 $8$ 个有序元组。 $n≤ 1000$，枚举所有无序对可行。 用哈希表统计每个乘积出现的对数，再把 $v(v-1)/2$ 左移三位累加。 假设存在 $n$ 组数，对于其中任意两组数 $a, b$ 和 $c, d$，均满足 $a × b = c × d$ 的条件，则这样的组合一共有 $C_n^2 = \frac{n × (n-1)}{2}$ 个。 根据题意每一组满足上述条件的组合可以构成 $8$ 个满足题意的元组，故将各个相同乘积的组合数乘以 $8$ 相加（等价于：左移 $3$ 位）即可得到结果。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1726.Tuple%20with%20Same%20Product/README.md
class SolutionV1:
    def tupleSameProduct(self, nums: list[int]) -> int:
        cnt = defaultdict(int)
        for i in range(1, len(nums)):
            for j in range(i):
                x = nums[i] * nums[j]
                # cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[x] += 1
        return sum(v * (v - 1) // 2 for v in cnt.values()) << 3

Solution = SolutionV1
