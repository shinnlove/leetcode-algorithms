# LeetCode 1095 · 山脉数组中查找目标值 / Find in Mountain Array · Hard
# 配套笔记  ../LT_1095_二分查找_山脉数组中查找目标值.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,3,1],3] → 2
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #776
# https://leetcode.cn/problems/find-in-mountain-array/
# 二分查找、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1095.Find%20in%20Mountain%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-in-mountain-array.md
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

# 解法 1 · 二分查找
# 山脉数组只能通过 $get$ 访问，长度 $10^4$，必须把查询次数压到对数。先定位峰顶，再在左侧升序、右侧降序各做一次二分。 比较 $get(mid)$ 与 $get(mid+1)$ 可判断峰在哪一侧。`search` 用系数 $k=\pm 1$ 统一升序与降序上的下界查找。 先查左半，没有再查右半，保证返回最小下标。 我们先通过二分查找，找到数组中的最大值所在的下标 $l$，那么数组就可以被分成两段，前半段是递增的，后半段是递减的。 然后我们在前半段中使用二分查找，查找目标值所在的下标，如果找不到，再在后半段中使用二分查找，查找目标值所在的下标。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1095.Find%20in%20Mountain%20Array/README.md


class SolutionV1:
    def findInMountainArray(self, target: int, mountain_arr: 'MountainArray') -> int:
        def search(l: int, r: int, k: int) -> int:
            while l < r:
                # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = (l + r) >> 1
                if k * mountain_arr.get(mid) >= k * target:
                    # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                    r = mid
                else:
                    # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    l = mid + 1
            return -1 if mountain_arr.get(l) != target else l

        n = mountain_arr.length()
        l, r = 0, n - 1
        while l < r:
            mid = (l + r) >> 1
            if mountain_arr.get(mid) > mountain_arr.get(mid + 1):
                r = mid
            else:
                l = mid + 1
        # 4. 样例 1 中的一步  l=4 → ans=2。
        ans = search(0, l, 1)
        return search(l + 1, n - 1, -1) if ans == -1 else ans

# 解法 2 · 枚举所有候选
# The simplest approach is to scan through the mountain array from left to right. Since we need the minimum index, returning the first occurrence guarantees the correct answer. This works because a linear scan naturally encounters smaller indices first.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-in-mountain-array.md
#class MountainArray:
#    def get(self, index: int) -> int:
#    def length(self) -> int:

class SolutionV2:
    def findInMountainArray(self, target: int, mountainArr: 'MountainArray') -> int:
        n = mountainArr.length()

        for i in range(n):
            if mountainArr.get(i) == target:
                return i

        return -1

Solution = SolutionV1



# 解法 3 · 二分查找 + Caching
# The MountainArray API may have limited calls or expensive operations. During peak-finding, we query values at `mid - 1`, `mid`, and `mid + 1`, and some of these indices may be queried again in subsequent binary searches. By caching previously retrieved values, we avoid redundant API calls. This is particularly useful when the peak-finding phase overlaps with the search regions.
# 时间: O(log n) 空间: O(log n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-in-mountain-array.md
#class MountainArray:
#    def get(self, index: int) -> int:
#    def length(self) -> int:

class SolutionV3:
    def findInMountainArray(self, target: int, mountainArr: 'MountainArray') -> int:
        length = mountainArr.length()
        cache = {}

        def get(i):
            if i not in cache:
                cache[i] = mountainArr.get(i)
            return cache[i]

        # Find Peak
        l, r = 1, length - 2
        while l <= r:
            m = (l + r) >> 1
            left, mid, right = get(m - 1), get(m), get(m + 1)
            if left < mid < right:
                # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1
            elif left > mid > right:
                r = m - 1
            else:
                break
        peak = m

        def binary_search(l, r, ascending):
            while l <= r:
                m = (l + r) >> 1
                val = get(m)
                if val == target:
                    return m
                if ascending == (val < target):
                    l = m + 1
                else:
                    r = m - 1
            return -1

        # Search left portion
        res = binary_search(0, peak, True)
        if res != -1:
            return res

        # Search right portion
        return binary_search(peak, length - 1, False)
