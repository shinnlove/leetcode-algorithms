# LeetCode 962 · 最大宽度坡 / Maximum Width Ramp · Medium
# 配套笔记  ../LT_0962_栈与队列_最大宽度坡.md
# 手算样例 1（参数列表 → 参考结果）  [[6,0,8,2,1,5]] → 4
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #649
# https://leetcode.cn/problems/maximum-width-ramp/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0962.Maximum%20Width%20Ramp/README.md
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

# 解法 1 · 单调栈
# 求最宽的 $i<j$ 且 $nums[i]≤ nums[j]$。枚举所有对为平方级。可作为左端的下标必须构成从左开始的严格递减序列，否则更左且更小的值更优。单调栈记下这些候选，再从右往左用 $j$ 弹出能构成坡的栈顶，宽度取最大。 根据题意，我们可以发现，所有可能的 $nums[i]$ 所构成的子序列一定是单调递减的。为什么呢？我们不妨用反证法证明一下。 假设存在 $i_1<i_2$，并且 $nums[i_1]≤nums[i_2]$，那么实际上 $nums[i_2]$ 一定不可能是一个候选值，因为 $nums[i_1]$ 更靠左，会是一个更优的值。因此 $nums[i]$ 所构成的子序列一定单调递减，并且 $i$ 一定是从 0 开始。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0962.Maximum%20Width%20Ramp/README.md
class SolutionV1:
    def maxWidthRamp(self, nums: list[int]) -> int:
        stk = []
        for i, v in enumerate(nums):
            if not stk or nums[stk[-1]] > v:
                # 1. 样例 1 中的一步  i=0, stk=[] → stk=[0]。
                stk.append(i)
        ans = 0
        for i in range(len(nums) - 1, -1, -1):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and nums[stk[-1]] <= nums[i]:
                ans = max(ans, i - stk.pop())
            if not stk:
                break
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/python/962_Maximum_Width_Ramp.py
class SolutionV2(object):
    # def maxWidthRamp(self, A):
    #     """
    #     :type A: List[int]
    #     :rtype: int
    #     """
    #     if not A or len(A) == 0:
    #         return 0
    #     for ans in range(len(A) - 1, 0, -1):
    #         for i in range(len(A)):
    #             if i + ans > len(A) - 1:
    #                 break
    #             if (A[i + ans] >= A[i]):
    #                 return ans
    #     return 0

    def maxWidthRamp(self, A):
        ans = 0
        m = float('inf')
        # Sort index based on value
        for i in sorted(range(len(A)), key=A.__getitem__):
            # ans 是滚动维护的历史最大值。新候选 i - m 不能改进时保留原值。
            ans = max(ans, i - m)
            m = min(m, i)
        return ans


    # def maxWidthRamp(self, A):
    #     N = len(A)
    #     ans = 0
    #     candidates = [(A[N - 1], N - 1)]
    #     for i in range(N - 2, -1, -1):
    #         jx = bisect.bisect(candidates, (A[i],))
    #         if jx < len(candidates):
    #             ans = max(ans, candidates[jx][1] - i)
    #         else:
    #             candidates.append((A[i], i))
    #     return ans
