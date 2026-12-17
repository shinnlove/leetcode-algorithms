# LeetCode 1442 · 形成两个异或相等数组的三元组数目 / Count Triplets That Can Form Two Arrays of Equal XOR · Medium
# 配套笔记  ../LT_1442_前后缀与差分_形成两个异或相等数组的三元组数目.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,1,6,7]] → 4
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1439
# https://leetcode.cn/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/
# 枚举、数学 + Bitwise XOR (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1442.Count%20Triplets%20That%20Can%20Form%20Two%20Arrays%20of%20Equal%20XOR/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-that-can-form-two-arrays-of-equal-xor.md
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
# $a=b$ 等价于区间 $[i,k]$ 的异或为 $0$，此时 $j$ 可在 $(i,k]$ 中任取，共 $k-i$ 种。 $n≤ 300$，枚举左端 $i$ 与右端 $k$ 并维护异或前缀即可。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1442.Count%20Triplets%20That%20Can%20Form%20Two%20Arrays%20of%20Equal%20XOR/README.md
class SolutionV1:
    def countTriplets(self, arr: list[int]) -> int:
        ans, n = 0, len(arr)
        for i, x in enumerate(arr):
            s = x
            for k in range(i + 1, n):
                # 1. 样例 1 中的一步  s=2, arr[1]=3, k=1 → s=1。
                s ^= arr[k]
                if s == 0:
                    # 2. 本轮对 ans 的贡献是 k - i。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += k - i
        return ans

# 解法 2 · 数学 + Bitwise XOR (优化)
# We can use prefix XOR to find subarrays with XOR equal to `0` in linear time. If `prefix[i] == prefix[k+1]`, then the XOR from index `i` to `k` is `0`. For each prefix value, we track how many times we have seen it and the sum of indices where it occurred. When we see the same prefix again at index `k`, the contribution to the result is `k * count - sum_of_indices`, where `count` is how many times this prefix appeared befor…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-that-can-form-two-arrays-of-equal-xor.md
class SolutionV2:
    def countTriplets(self, arr: List[int]) -> int:
        N = len(arr)
        res = prefix = 0
        count = defaultdict(int)  # number of prefixes
        index_sum = defaultdict(int)  # sum of indices with that prefix
        count[0] = 1

        for i in range(N):
            prefix ^= arr[i]
            if prefix in count:
                res += i * count[prefix] - index_sum[prefix]
            # count 以 prefix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[prefix] += 1
            index_sum[prefix] += i + 1

        return res

Solution = SolutionV1
