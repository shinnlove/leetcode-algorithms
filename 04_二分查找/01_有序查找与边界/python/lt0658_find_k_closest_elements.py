# LeetCode 658 · 找到 K 个最接近的元素 / Find K Closest Elements · Medium
# 配套笔记  ../LT_0658_二分查找_找到_K_个最接近的元素.md
# 寻找最优长度 K 的连续区间。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],4,3] → [1,2,3,4]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #255
# https://leetcode.cn/problems/find-k-closest-elements/
# 排序、双指针、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0658.Find%20K%20Closest%20Elements/README.md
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

# 解法 1 · 排序
# 有序数组中找与 $x$ 最接近的 $k$ 个数，结果仍要有序。按距离排序再取前 $k$ 个即可，代价是 $O(n log n)$。 以 $|v-x|$ 为键排序，截取前 $k$ 个后再按值排序。 将 $arr$ 中的所有元素按照与 $x$ 的距离从小到大进行排列。取前 $k$ 个元素排序后返回。
# 时间复杂度 O(n log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0658.Find%20K%20Closest%20Elements/README.md
class SolutionV1:
    def findClosestElements(self, arr: list[int], k: int, x: int) -> list[int]:
        # 样例 1 中的一步  arr=[1,2,3,4,5] → arr=[3,2,4,1,5]。
        arr.sort(key=lambda v: abs(v - x))
        return sorted(arr[:k])

# 解法 2 · 双指针
# 答案必是一段连续子数组。两端指针按距离把更远的一侧收进来，直到长度恰为 $k$，线性即可，且结果已有序。 直觉上，有序数组 $arr$ 最靠近 $x$ 的 $k$ 个数必然是一段连续的子数组。 我们可以声明头尾指针，记为 $l$ 和 $r$，然后根据 $x-arr[l]$ 与 $arr[r-1] - x$ 的大小比较结果缩小范围，直到 $r - l = k$。
# 时间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0658.Find%20K%20Closest%20Elements/README.md
class SolutionV2:
    def findClosestElements(self, arr: list[int], k: int, x: int) -> list[int]:
        l, r = 0, len(arr)
        while r - l > k:
            if x - arr[l] <= arr[r - 1] - x:
                r -= 1
            else:
                l += 1
        return arr[l:r]

# 解法 3 · 二分查找
# 双指针是线性。窗口左端在 $[0,n-k]$ 上单调：比较 $x-arr[mid]$ 与 $arr[mid+k]-x$ 即可二分左端，降到 $O(log n)$。 在方法二的基础上，我们更进一步，查找大小为 $k$ 的窗口的左边界。
# 时间复杂度 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0658.Find%20K%20Closest%20Elements/README.md
class SolutionV3:
    def findClosestElements(self, arr: list[int], k: int, x: int) -> list[int]:
        left, right = 0, len(arr) - k
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            if x - arr[mid] <= arr[mid + k] - x:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1
        return arr[left : left + k]

Solution = SolutionV1
