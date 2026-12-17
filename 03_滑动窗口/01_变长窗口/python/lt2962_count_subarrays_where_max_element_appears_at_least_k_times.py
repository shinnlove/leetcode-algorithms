# LeetCode 2962 · 统计最大元素出现至少 K 次的子数组 / Count Subarrays Where Max Element Appears at Least K Times · Medium
# 配套笔记  ../LT_2962_滑动窗口_统计最大元素出现至少_K_次的子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,3,3],2] → 6
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #892
# https://leetcode.cn/problems/count-subarrays-where-max-element-appears-at-least-k-times/
# 双指针、Variable Size 滑动窗口、Variable Size 滑动窗口 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2962.Count%20Subarrays%20Where%20Max%20Element%20Appears%20at%20Least%20K%20Times/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subarrays-where-max-element-appears-at-least-k-times.md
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

# 解法 1 · 双指针
# 子数组须包含全局最大值至少 $k$ 次。 $n ≤ 10^5$，不能枚举。固定左端后，使窗口内 $mx$ 出现次数达到 $k$ 的最小右端单调，其后所有右端都合法。 双指针维护 $cnt$，左端每进一步就尽可能右移 $j$，把 $n-j+1$ 加入答案，再扣掉离开窗口的 $mx$。 不妨记数组中的最大值为 $mx$。 我们用两个指针 $i$ 和 $j$ 维护一个滑动窗口，使得 $[i, j)$ 之间的子数组中，有 $k$ 个元素等于 $mx$。如果我们固定左端点 $i$，那么所有大于等于 $j-1$ 的右端点都满足条件，一共有 $n - (j - 1)$ 个。 因此，我们枚举左端点 $i$，用指针 $j$ 维护右端点，用一个变量 $cnt$ 记录当前窗口中等于 $mx$ 的元素个数，当 $cnt$ 大于等于 $k$ 时，我们就找到了满足条件的子数组，将答案增加 $n - (j - 1)$。然后我们更新 $cnt$，继续枚举下一个左端点。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2962.Count%20Subarrays%20Where%20Max%20Element%20Appears%20at%20Least%20K%20Times/README.md
class SolutionV1:
    def countSubarrays(self, nums: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  nums=[1,3,2,3,3] → mx=3。
        mx = max(nums)
        n = len(nums)
        ans = cnt = j = 0
        for x in nums:
            while j < n and cnt < k:
                cnt += nums[j] == mx
                j += 1
            if cnt < k:
                break
            # 2. 本轮对 ans 的贡献是 n - j + 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += n - j + 1
            cnt -= x == mx
        return ans

# 解法 2 · Variable Size 滑动窗口
# Instead of checking all subarrays, we can use a sliding window. For each right endpoint, we find the smallest left endpoint such that the window contains exactly `k` occurrences of the max element with the max element at position `l`. All positions from `0` to `l` can serve as left endpoints for valid subarrays ending at `r`.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subarrays-where-max-element-appears-at-least-k-times.md
class SolutionV2:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_n, max_cnt = max(nums), 0
        l = 0
        res = 0

        for r in range(len(nums)):
            if nums[r] == max_n:
                max_cnt += 1

            # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while max_cnt > k or (l <= r and max_cnt == k and nums[l] != max_n):
                if nums[l] == max_n:
                    max_cnt -= 1
                l += 1

            if max_cnt == k:
                # 2. 本轮对 res 的贡献是 l + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += l + 1

        return res

# 解法 3 · Variable Size 滑动窗口 (优化)
# We can simplify the sliding window by counting subarrays with fewer than `k` occurrences and subtracting from total, or equivalently, counting invalid prefixes. For each right endpoint, we maintain a window that has exactly `k` occurrences of the max element, then shrink it until we have fewer than `k`. The left pointer position tells us how many valid subarrays end at this right position.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subarrays-where-max-element-appears-at-least-k-times.md
class SolutionV3:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_n, max_cnt = max(nums), 0
        l = res = 0

        for r in range(len(nums)):
            if nums[r] == max_n:
                max_cnt += 1
            # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while max_cnt == k:
                if nums[l] == max_n:
                    max_cnt -= 1
                l += 1
            # 2. 本轮对 res 的贡献是 l。手推时保留累加前后的两个值，检查是否多算了一次。
            res += l

        return res

Solution = SolutionV1
