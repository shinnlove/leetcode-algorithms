# LeetCode 3634 · 使数组平衡的最少移除数目 / Minimum Removals to Balance Array · Medium
# 配套笔记  ../LT_3634_滑动窗口_使数组平衡的最少移除数目.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,5],2] → 1
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #804
# https://leetcode.cn/problems/minimum-removals-to-balance-array/
# 排序 + 二分查找、排序 + 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3634.Minimum%20Removals%20to%20Balance%20Array/README.md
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
# 剩余数组平衡当且仅当最大值不超过最小值的 $k$ 倍。删除等价于保留一段在排序后连续的子数组。 $n≤ 10^5$，枚举保留集合不可行。 排序后，枚举左端 $i$ 作为最小值，则右端不能超过 $k· nums[i]$。二分找出第一个越界位置 $j$，窗口 $[i,j)$ 即可保留。 记录最长窗口，答案为 $n$ 减该长度。排序保证窗口内最值就是两端。 我们首先对数组进行排序，然后我们从小到大枚举每个元素 $nums[i]$ 作为平衡数组的最小值，那么平衡数组的最大值 $max$ 必须满足 $max ≤ nums[i] × k$。因此，我们可以使用二分查找来找到第一个大于 $nums[i] × k$ 的元素的下标 $j$，那么此时平衡数组的长度为 $j - i$，我们记录下最大的长度 $cnt$，最后的答案就是数组长度减去 $cnt$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3634.Minimum%20Removals%20to%20Balance%20Array/README.md
class SolutionV1:
    def minRemoval(self, nums: list[int], k: int) -> int:
        # 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()
        cnt = 0
        for i, x in enumerate(nums):
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            j = bisect_right(nums, k * x)
            # 2. cnt 是滚动维护的历史最大值。新候选 j - i 不能改进时保留原值。
            cnt = max(cnt, j - i)
        return len(nums) - cnt

# 解法 2 · 排序 + 双指针
# 上一方法对每个左端二分，多出 $log n$ 的常数。右端随左端右移而单调不减，可用双指针一次扫完。 维护 $r$ 使得 $nums[r]≤ nums[l]· k$，左端每进一步只把 $r$ 往右推。答案取 $n-(r-l)$ 的最小值。 排序代价仍在，但扫描变为线性，实现上也避免了乘法溢出时对二分上界的处理。 我们首先对数组进行排序，然后我们使用双指针来维护一个滑动窗口，左指针 $l$ 从左到右枚举每个元素 $nums[l]$ 作为平衡数组的最小值，右指针 $r$ 不断向右移动，直到 $nums[r]$ 大于 $nums[l] × k$，此时平衡数组的长度为 $r - l$，需要移除的元素数量为 $n - (r - l)$，我们记录下最小的移除数量作为答案。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3634.Minimum%20Removals%20to%20Balance%20Array/README.md
class SolutionV2:
    def minRemoval(self, nums: list[int], k: int) -> int:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        ans = n = len(nums)
        r = 0
        for l in range(n):
            while r < n and nums[r] <= nums[l] * k:
                r += 1
            # 2. ans 是滚动维护的历史最小值。新候选 n - (r - l) 不能改进时保留原值。
            ans = min(ans, n - (r - l))
        return ans

Solution = SolutionV1
