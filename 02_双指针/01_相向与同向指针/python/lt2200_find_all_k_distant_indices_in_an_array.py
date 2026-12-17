# LeetCode 2200 · 找出数组中的所有 K 近邻下标 / Find All K-Distant Indices in an Array · Easy
# 配套笔记  ../LT_2200_双指针_找出数组中的所有_K_近邻下标.md
# 手算样例 1（参数列表 → 参考结果）  [[3,4,9,1,3,9,5],9,1] → [1,2,3,4,5,6]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #845
# https://leetcode.cn/problems/find-all-k-distant-indices-in-an-array/
# 枚举、预处理 + 二分查找、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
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
# 题目要求所有与某个 $key$ 下标距离不超过 $k$ 的位置。若对每个 $i$ 都向左右各看 $k$ 格，或对每个 $i$ 再扫一遍全数组判断是否存在合格的 $j$，时间均为 $O(n^2)$。 $n ≤ 10^3$，该复杂度可以通过。 真正需要判断的只是「区间 $[i-k, i+k]$ 内是否出现过 $key$」，不必列出全部配对。因此固定 $i$ 后枚举 $j$，一旦发现 $|i-j| ≤ k$ 且 $nums[j] = key$ 即可收入 $i$ 并结束内层循环。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
class SolutionV1:
    def findKDistantIndices(self, nums: list[int], key: int, k: int) -> list[int]:
        ans = []
        n = len(nums)
        for i in range(n):
            if any(abs(i - j) <= k and nums[j] == key for j in range(n)):
                # 样例 1 中的一步  i=1, ans=[] → ans=[1]。
                ans.append(i)
        return ans

# 解法 2 · 预处理 + 二分查找
# 方法一对每个 $i$ 都重新扫描，没有利用 $key$ 的出现位置可以预先收集这一事实。 $n$ 虽小，仍可将「区间内是否存在 $key$」从线性查询降为对数查询。 先扫一遍数组，把所有等于 $key$ 的下标按升序记入 $idx$。对每个 $i$，在有序的 $idx$ 上二分查找是否存在落在 $[i-k, i+k]$ 内的下标：左端用 $bisect\_left$，右端用 $bisect\_right$。若左右指针仍满足 $l ≤ r$，则 $i$ 合法。时间降为 $O(n log n)$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
class SolutionV2:
    def findKDistantIndices(self, nums: list[int], key: int, k: int) -> list[int]:
        idx = [i for i, x in enumerate(nums) if x == key]
        ans = []
        for i in range(len(nums)):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            l = bisect_left(idx, i - k)
            # 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
            r = bisect_right(idx, i + k) - 1
            if l <= r:
                ans.append(i)
        return ans

# 解法 3 · 双指针
# 方法二已经避免重复扫描 $key$，但仍要维护下标数组，并对每个 $i$ 做两次二分。注意到 $i$ 从左到右递增时，满足 $j ≥ i-k$ 且 $nums[j] = key$ 的最左下标也只会右移。 为此用指针 $j$ 单调前进：当 $j < i-k$，或当前格不是 $key$ 时将 $j$ 加一。若前进后仍有 $j ≤ i+k$，则 $i$ 是 K 近邻下标。一遍扫描即可，额外空间 $O(1)$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
class SolutionV3:
    def findKDistantIndices(self, nums: list[int], key: int, k: int) -> list[int]:
        ans = []
        j, n = 0, len(nums)
        for i in range(n):
            while j < i - k or (j < n and nums[j] != key):
                j += 1
            if j < n and j <= (i + k):
                ans.append(i)
        return ans

Solution = SolutionV1
