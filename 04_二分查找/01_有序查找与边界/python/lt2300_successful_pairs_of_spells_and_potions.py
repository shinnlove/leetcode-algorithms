# LeetCode 2300 · 咒语和药水的成功对数 / Successful Pairs of Spells and Potions · Medium
# 配套笔记  ../LT_2300_二分查找_咒语和药水的成功对数.md
# 对每个咒语找首个合格药水。
# 手算样例 1（参数列表 → 参考结果）  [[5,1,3],[1,2,3,4,5],7] → [4,0,3]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #308
# https://leetcode.cn/problems/successful-pairs-of-spells-and-potions/
# 排序 + 二分查找、排序 + 双指针、排序 + 双指针 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2300.Successful%20Pairs%20of%20Spells%20and%20Potions/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/successful-pairs-of-spells-and-potions.md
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

# 解法 1 · 排序 + 二分查找
# 若对每个咒语扫描全部药水，时间复杂度为 $O(nm)$。 $n, m ≤ 10^5$，无法通过。 固定咒语 $v$ 后，成功条件化为 $potions[j] ≥ \frac{success}{v}$，只取决于药水强度的单调分界。为此先将药水升序排列，再用二分定位第一瓶满足阈值的药水，其后整段后缀均可配对。每个咒语只需一次对数查找。 我们可以对药水数组进行排序，然后遍历咒语数组，对于每个咒语 $v$，利用二分查找找到第一个大于等于 $\frac{success}{v}$ 的药水，下标记为 $i$，那么药水的长度减去 $i$ 即为能跟该咒语成功组合的药水数目。
# 时间复杂度 O((m + n) log m)，空间复杂度 O(log n)。其中 m 和 n 分别为药水数组和咒语数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2300.Successful%20Pairs%20of%20Spells%20and%20Potions/README.md
class SolutionV1:
    def successfulPairs(
        self, spells: list[int], potions: list[int], success: int
    ) -> list[int]:
        # 先使 potions 有序，后面的二分才能根据中点判断整侧元素。
        potions.sort()
        m = len(potions)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return [m - bisect_left(potions, success / v) for v in spells]

# 解法 2 · 排序 + 双指针
# If we sort both arrays, we can use the two pointer technique. A weaker spell needs a stronger potion to succeed, and a stronger spell needs at least as weak a potion. By processing spells in ascending order and potions in descending order, we can reuse the potion pointer position. Once a potion works for a spell, it works for all stronger spells too.
# 时间: O(n log n + mlog m) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/successful-pairs-of-spells-and-potions.md
class SolutionV2:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        n, m = len(spells), len(potions)
        S = spells[:]
        count = defaultdict(int)
        # 先把 spells 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        spells.sort()
        potions.sort()

        j = m - 1
        for i in range(n):
            while j >= 0 and spells[i] * potions[j] >= success:
                j -= 1
            count[spells[i]] = m - j - 1

        res = [0] * n
        for i in range(n):
            res[i] = count[S[i]]

        return res

# 解法 3 · 排序 + 双指针 (优化)
# The previous approach uses extra space to map spell values to their counts. We can avoid this by sorting indices of spells rather than the spells themselves. This way, we can directly write results to the correct positions in the output array without needing a lookup map.
# 时间: O(n log n + mlog m) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/successful-pairs-of-spells-and-potions.md
class SolutionV3:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        n, m = len(spells), len(potions)
        sIdx = list(range(n))
        sIdx.sort(key=lambda x: spells[x])
        # 先把 potions 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        potions.sort()

        j = m - 1
        res = [0] * n
        for i in range(n):
            while j >= 0 and spells[sIdx[i]] * potions[j] >= success:
                j -= 1
            res[sIdx[i]] = m - j - 1

        return res

Solution = SolutionV1
