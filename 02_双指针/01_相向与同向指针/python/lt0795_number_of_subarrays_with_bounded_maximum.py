# LeetCode 795 · 区间子数组个数 / Number of Subarrays with Bounded Maximum · Medium
# 配套笔记  ../LT_0795_双指针_区间子数组个数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,4,3],2,3] → 3
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1776
# https://leetcode.cn/problems/number-of-subarrays-with-bounded-maximum/
# 区间计数、单调栈 + 枚举元素计算贡献
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0795.Number%20of%20Subarrays%20with%20Bounded%20Maximum/README.md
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

# 解法 1 · 区间计数
# 统计最大值落在 $[left,right]$ 的子数组。 $n≤ 10^5$，枚举两端再求最大过慢。最大值 $≤ R$ 的子数组减去最大值 $≤ L-1$ 的，即所求。 $f(x)$ 扫一遍：当前值 $≤ x$ 则延长合法后缀，个数加其长度，否则清零。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0795.Number%20of%20Subarrays%20with%20Bounded%20Maximum/README.md
class SolutionV1:
    def numSubarrayBoundedMax(self, nums: list[int], left: int, right: int) -> int:
        def f(x):
            cnt = t = 0
            for v in nums:
                t = 0 if v > x else t + 1
                # 本轮对 cnt 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += t
            return cnt

        return f(right) - f(left - 1)

# 解法 2 · 单调栈 + 枚举元素计算贡献
# 差分把「落在区间」拆开。也可枚举谁当最大值：用单调栈找左严格更大、右非严格更大，贡献 $(i-l)(r-i)$，仅当该值在 $[left,right]$ 内计入。 左右边界不对等是为了每个子数组只算一个最大元（相同时取最左）。
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0795.Number%20of%20Subarrays%20with%20Bounded%20Maximum/README.md
class SolutionV2:
    def numSubarrayBoundedMax(self, nums: list[int], left: int, right: int) -> int:
        n = len(nums)
        l, r = [-1] * n, [n] * n
        stk = []
        for i, v in enumerate(nums):
            while stk and nums[stk[-1]] <= v:
                stk.pop()
            if stk:
                l[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] < nums[i]:
                stk.pop()
            if stk:
                r[i] = stk[-1]
            stk.append(i)
        return sum(
            (i - l[i]) * (r[i] - i) for i, v in enumerate(nums) if left <= v <= right
        )

Solution = SolutionV1



# 解法 3 · 动态规划
# 第一感觉是dfs，但是看了下A的长度范围发现基本只能用O(n)的算法了，因此只能使用dp去求了。 我们设定dp数组，其dp[i]的含义是以A[i]为结尾的子数组中满足题目要求的数组个数。所以我们在这个定义的基础上，能得到下面的关系式： 1. A[i] < L 这个情况，以A[i]为结尾的子数组的最大值没有改变，因此dp[i] = dp[i - 1] 2. A[i] > R 此时，以A[i]为结尾的子数组的最大值已经大于了R，所以dp[i] = 0.把这个位置设定为新的开始，记录该位置为prev. 3. L <= A[i] <= R 从prev到i之间的任意起始位置到i的子数组都满足题目条件，因此dp[i] = i - prev. 根据上面的关系式可以写出代码，最后的结果是整个dp之和。 该代码的时间复杂度是O(n)，空间复杂度也是O(n)。 代码如下：
# 该代码的时间复杂度是O(n)，空间复杂度也是O(n)。 因为dp[i]只和dp[i-1]有关，所以可以把空间复杂度将为O(1)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/795.%20Number%20of%20Subarrays%20with%20Bounded%20Maximum%20%E5%8C%BA%E9%97%B4%E5%AD%90%E6%95%B0%E7%BB%84%E4%B8%AA%E6%95%B0.md
class SolutionV3(object):
    def numSubarrayBoundedMax(self, A, L, R):
        """
        :type A: List[int]
        :type L: int
        :type R: int
        :rtype: int
        """
        if not A: return 0
        dp = [0] * len(A)
        prev = -1
        for i, a in enumerate(A):
            if a < L and i > 0:
                dp[i] = dp[i - 1]
            elif a > R:
                dp[i] = 0
                prev = i
            elif L <= a <= R:
                dp[i] = i - prev
        return sum(dp)
