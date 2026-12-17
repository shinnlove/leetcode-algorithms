# LeetCode 1637 · 两点之间不包含任何点的最宽垂直区域 / Widest Vertical Area Between Two Points Containing No Points · Easy
# 配套笔记  ../LT_1637_排序与分治_两点之间不包含任何点的最宽垂直区域.md
# 手算样例 1（参数列表 → 参考结果）  [[[8,7],[9,9],[7,4],[9,7]]] → 1
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1575
# https://leetcode.cn/problems/widest-vertical-area-between-two-points-containing-no-points/
# 排序、桶排序、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/widest-vertical-area-between-two-points-containing-no-points.md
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
# 竖直区域的宽度只取决于相邻点的横坐标之差， $n$ 达 $10^5$，按 $x$ 排序后扫一遍相邻差即可。 纵坐标不影响宽度，排序后取 $max(x_{i+1}-x_i)$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
class SolutionV1:
    def maxWidthOfVerticalArea(self, points: list[list[int]]) -> int:
        # 直接重排 points 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        points.sort()
        return max(b[0] - a[0] for a, b in pairwise(points))

# 解法 2 · 桶排序
# 方法一排序是 $O(n log n)$。最大间隙至少为 $(max-min)/(n-1)$，用该值作桶宽时，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。 桶内维护最小、最大横坐标，线性扫桶即可，期望 $O(n)$。
# 方法一中排序的时间复杂度为 O(n log n)，其实我们可以利用桶排序的思想，将时间复杂度降低到 O(n)。 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
class SolutionV2:
    def maxWidthOfVerticalArea(self, points: list[list[int]]) -> int:
        nums = [x for x, _ in points]
        n = len(nums)
        mi, mx = min(nums), max(nums)
        bucket_size = max(1, (mx - mi) // (n - 1))
        bucket_count = (mx - mi) // bucket_size + 1
        buckets = [[inf, -inf] for _ in range(bucket_count)]
        for x in nums:
            i = (x - mi) // bucket_size
            buckets[i][0] = min(buckets[i][0], x)
            buckets[i][1] = max(buckets[i][1], x)
        ans = 0
        prev = inf
        for curmin, curmax in buckets:
            if curmin > curmax:
                continue
            # ans 是滚动维护的历史最大值。新候选 curmin - prev 不能改进时保留原值。
            ans = max(ans, curmin - prev)
            prev = curmax
        return ans

# 解法 3 · 枚举所有候选
# The most straightforward approach is to check every pair of points and determine if the vertical area between them contains any other points. For each pair, we compute the horizontal distance and verify that no other point lies strictly between them in the x-coordinate. This gives us the correct answer but is inefficient for large inputs.
# 时间: O(n ^ 3) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/widest-vertical-area-between-two-points-containing-no-points.md
class SolutionV3:
    def maxWidthOfVerticalArea(self, points: List[List[int]]) -> int:
        n = len(points)
        res = 0

        for i in range(1, n):
            x1 = points[i][0]
            for j in range(i):
                x2 = points[j][0]
                hasPoints = False
                for k in range(n):
                    if k == i or k == j:
                        continue

                    x3 = points[k][0]
                    if x3 > min(x1, x2) and x3 < max(x1, x2):
                        hasPoints = True
                        break

                if not hasPoints:
                    # res 是滚动维护的历史最大值。新候选 abs(x1 - x2) 不能改进时保留原值。
                    res = max(res, abs(x1 - x2))

        return res

Solution = SolutionV1
