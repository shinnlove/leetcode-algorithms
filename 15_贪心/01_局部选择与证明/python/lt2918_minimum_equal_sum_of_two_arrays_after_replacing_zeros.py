# LeetCode 2918 · 数组的最小相等和 / Minimum Equal Sum of Two Arrays After Replacing Zeros · Medium
# 配套笔记  ../LT_2918_贪心_数组的最小相等和.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,0,1,0],[6,5,0]] → 12
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1409
# https://leetcode.cn/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/
# 分情况讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2918.Minimum%20Equal%20Sum%20of%20Two%20Arrays%20After%20Replacing%20Zeros/README.md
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

# 解法 1 · 分情况讨论
# 每个 $0$ 至少换成 $1$，故两数组可达和的下界分别是把 $0$ 都看成 $1$ 后的 $s_1,s_2$。若无 $0$，和便固定，无法再抬升。 不妨设 $s_1 ≤ s_2$。相等则答案即该值；若 $s_1 < s_2$，则较小一侧必须仍有 $0$ 才能补齐到 $s_2$，否则无解。把零个数与求和一并扫描即可判定。
# 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2918.Minimum%20Equal%20Sum%20of%20Two%20Arrays%20After%20Replacing%20Zeros/README.md
class SolutionV1:
    def minSum(self, nums1: list[int], nums2: list[int]) -> int:
        # 1. 样例 1 中的一步  nums1=[3,2,0,1,0] → s1=8。
        s1 = sum(nums1) + nums1.count(0)
        s2 = sum(nums2) + nums2.count(0)
        # 2. 边界自测  令 s1 恰好等于 s2，不会进入这一分支。若改变比较符号，最小反例是什么？
        if s1 > s2:
            return self.minSum(nums2, nums1)
        if s1 == s2:
            return s1
        return -1 if nums1.count(0) == 0 else s2

Solution = SolutionV1
