# LeetCode 3134 · 找出唯一性数组的中位数 / Find the Median of the Uniqueness Array · Hard
# 配套笔记  ../LT_3134_二分查找_找出唯一性数组的中位数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1908
# https://leetcode.cn/problems/find-the-median-of-the-uniqueness-array/
# 二分查找 + 双指针、提示 1：二分答案
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3134.Find%20the%20Median%20of%20the%20Uniqueness%20Array/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/395/d/README.md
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

# 解法 1 · 二分查找 + 双指针
# 唯一性数组含全部 $O(n^2)$ 个子数组的不同元素个数，显式构造后再取中位数不可行。 子数组不同元素个数 $≤ x$ 的个数随 $x$ 单调，中位数即第一个使该个数达到一半的 $x$。滑动窗口可在线性时间内统计「不同元素 $≤ mx$」的子数组数。 因此对 $x$ 二分，窗口右端纳入新值，当种类超过 $mx$ 时左端右移，累加 $r-l+1$。个数达到 $⌈ m/2⌉$ 即合法。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3134.Find%20the%20Median%20of%20the%20Uniqueness%20Array/README.md
class SolutionV1:
    def medianOfUniquenessArray(self, nums: list[int]) -> int:
        def check(mx: int) -> bool:
            cnt = defaultdict(int)
            k = l = 0
            for r, x in enumerate(nums):
                cnt[x] += 1
                while len(cnt) > mx:
                    y = nums[l]
                    cnt[y] -= 1
                    if cnt[y] == 0:
                        cnt.pop(y)
                    l += 1
                k += r - l + 1
                if k >= (m + 1) // 2:
                    return True
            return False

        n = len(nums)
        # 样例 1 中的一步  n=3 → m=6。
        m = (1 + n) * n // 2
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(n), True, key=check)

# 解法 2 · 提示 1：二分答案
# $nums$ 的唯一性数组有多少个？也就是 $nums$ 的非空连续子数组的个数。 长为 $n$ 的子数组有 $1$ 个，长为 $n-1$ 的子数组有 $2$ 个，……，长为 $1$ 的子数组有 $n$ 个。 所有一共有 $m = 1+2+… +n = \dfrac{n(n+1)}{2}$ 个非空连续子数组。 这 $m$ 个子数组，对应着 $m$ 个 $\text{distinct}$ 值。 中位数是这 $m$ 个数中的第 $$ k = ≤ft⌈\dfrac{m}{2}\right⌉ = ≤ft⌊\dfrac{m+1}{2}\right⌋ $$ 小。例如 $m=4$ 时，中位数是其中第 $2$ 小元素。$m=5$ 时，中位数是其中第 $3$ 小元素。 考虑这 $m$ 个数中，小于等于某个定值 $upper$ 的数有多少个。
# 时间复杂度：O(nlog n)，其中 n 为 nums 的长度。二分 O(log n) 次，每次会跑一个 O(n) 的滑动窗口。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/395/d/README.md
class SolutionV2:
    def medianOfUniquenessArray(self, nums: List[int]) -> int:
        n = len(nums)
        k = (n * (n + 1) // 2 + 1) // 2

        def check(upper: int) -> bool:
            cnt = l = 0
            freq = defaultdict(int)
            for r, in_ in enumerate(nums):
                freq[in_] += 1  # 移入右端点
                while len(freq) > upper:  # 窗口内元素过多
                    out = nums[l]
                    freq[out] -= 1  # 移出左端点
                    if freq[out] == 0:
                        del freq[out]
                    l += 1
                cnt += r - l + 1  # 右端点固定为 r 时，有 r-l+1 个合法左端点
                # 边界自测  令 cnt 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if cnt >= k:
                    return True
            return False

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(len(set(nums))), True, 1, key=check)

Solution = SolutionV1



# 解法 3 · 二分查找, 双指针, 滑动窗口
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-median-of-the-uniqueness-array.cpp
# Time:  O(nlogn)
# Space: O(n)

import collections


# binary search, two pointers, sliding window
class SolutionV3(object):
    def medianOfUniquenessArray(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def binary_search(left, right, check):
            while left <= right:
                # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = left + (right-left)//2
                if check(mid):
                    right = mid-1
                else:
                    # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid+1
            return left

        def check(k):
            result = 0
            cnt = collections.Counter()
            left = 0
            for right in range(len(nums)):
                cnt[nums[right]] += 1
                while len(cnt) == k+1:
                    cnt[nums[left]] -= 1
                    if cnt[nums[left]] == 0:
                        del cnt[nums[left]]
                    left += 1
                result += right-left+1
            return result >= total-result

        total = (len(nums)+1)*len(nums)//2
        return binary_search(1, len(set(nums)), check)
