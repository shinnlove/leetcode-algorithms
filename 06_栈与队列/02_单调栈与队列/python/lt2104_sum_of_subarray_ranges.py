# LeetCode 2104 · 子数组范围和 / Sum of Subarray Ranges · Medium
# 配套笔记  ../LT_2104_栈与队列_子数组范围和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 4
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #567
# https://leetcode.cn/problems/sum-of-subarray-ranges/
# 暴力枚举、单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2104.Sum%20of%20Subarray%20Ranges/README.md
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

# 解法 1 · 暴力枚举
# 子数组极差之和等于每个子数组最大值减最小值之和。 $n≤ 1000$，枚举左右端点并在扩展时维护当前区间的最大、最小值，时间为 $O(n^2)$，足以通过。 无需对每个区间重新扫描：固定左端 $i$ 后向右推进 $j$，只需用新元素更新 $mi$、 $mx$ 并累加差值。 因此双重循环即可得到全部极差之和。 循环遍历 $i$，作为子数组的起始位置。对于每个 $i$，遍历每个 $j$ 作为子数组的终止位置，此过程中不断求解子数组的最大值、最小值，然后累加差值到结果 `ans` 中。 最后返回 `ans` 即可。
# 时间复杂度 O(n^2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2104.Sum%20of%20Subarray%20Ranges/README.md
class SolutionV1:
    def subArrayRanges(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        for i in range(n - 1):
            mi = mx = nums[i]
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                mi = min(mi, nums[j])
                # 2. mx 是滚动维护的历史最大值。新候选 nums[j] 不能改进时保留原值。
                mx = max(mx, nums[j])
                ans += mx - mi
        return ans

# 解法 2 · 单调栈
# 方法一在 $n$ 更大时会偏慢。每个元素作为区间最大（或最小）值时，贡献等于它覆盖的子数组个数乘以自身，因而极差之和可改写为「最大贡献减去最小贡献」。 对每个位置，用单调栈求左侧第一个不小于它的位置与右侧第一个更大的位置，即可在线性时间内统计它作为最大值的次数；将数组取相反数再做一次即得最小值贡献。 为此我们实现函数 $f$，分别对原数组与取反数组求和，二者之差即为答案。 枚举每个元素 `nums[i]` 作为最大值出现在了多少个子数组中，以及作为最小值出现在多少个子数组中。 其中 `nums[i]` 作为最大值的贡献为正，作为最小值的贡献为负。 我们以 `nums[i]` 作为最大值为例。找出左侧第一个比 `nums[i]` 大的位置 `left[i]`，右侧第一个大于等于 `nums[i]` 的位置 `right[i]`。
# 时间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2104.Sum%20of%20Subarray%20Ranges/README.md
class SolutionV2:
    def subArrayRanges(self, nums: list[int]) -> int:
        def f(nums):
            stk = []
            n = len(nums)
            left = [-1] * n
            right = [n] * n
            for i, v in enumerate(nums):
                # 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while stk and nums[stk[-1]] <= v:
                    stk.pop()
                if stk:
                    left[i] = stk[-1]
                stk.append(i)
            stk = []
            for i in range(n - 1, -1, -1):
                while stk and nums[stk[-1]] < nums[i]:
                    stk.pop()
                if stk:
                    right[i] = stk[-1]
                stk.append(i)
            return sum((i - left[i]) * (right[i] - i) * v for i, v in enumerate(nums))

        mx = f(nums)
        mi = f([-v for v in nums])
        return mx + mi

Solution = SolutionV1



# 解法 3 · 栈
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-subarray-ranges.cpp
# Time:  O(n)
# Space: O(n)

class SolutionV3(object):
    def subArrayRanges(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        result = 0
        stk = []
        for i in range(len(nums)+1):
            x = nums[i] if i < len(nums) else float("inf")
            while stk and nums[stk[-1]] <= x:
                j = stk.pop()
                k = stk[-1] if stk else -1
                result += nums[j]*(j-k)*(i-j)
            stk.append(i)
        stk = []
        for i in range(len(nums)+1):
            x = nums[i] if i < len(nums) else float("-inf")
            while stk and nums[stk[-1]] >= x:
                j = stk.pop()
                k = stk[-1] if stk else -1
                result -= nums[j]*(j-k)*(i-j)
            stk.append(i)
        return result
