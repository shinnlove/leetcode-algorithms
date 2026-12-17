# LeetCode 2817 · 限制条件下元素之间的最小绝对差 / Minimum Absolute Difference Between Elements With Constraint · Medium
# 配套笔记  ../LT_2817_二分查找_限制条件下元素之间的最小绝对差.md
# 手算样例 1（参数列表 → 参考结果）  [[4,3,2,4],2] → 0
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #865
# https://leetcode.cn/problems/minimum-absolute-difference-between-elements-with-constraint/
# 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2817.Minimum%20Absolute%20Difference%20Between%20Elements%20With%20Constraint/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 有序集合
# 要求下标距离至少为 $x$ 的两数之差的最小绝对值。若对每个 $i$ 在 $[0,i-x]$ 中线性扫描，复杂度偏高。有序集合保存已经落后至少 $x$ 的元素，对 $nums[i]$ 查询前驱与后继，即可在对数时间内得到最近点。 我们创建一个有序集合，用于存储距离当前下标至少为 $x$ 的元素。 接下来，我们从下标 $i = x$ 开始枚举，每次将 $nums[i - x]$ 加入到有序集合中。然后找出有序集合中与 $nums[i]$ 最接近的两个元素，它们的差值绝对值的最小值就是答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2817.Minimum%20Absolute%20Difference%20Between%20Elements%20With%20Constraint/README.md
class SolutionV1:
    def minAbsoluteDifference(self, nums: list[int], x: int) -> int:
        sl = SortedList()
        ans = inf
        for i in range(x, len(nums)):
            # 1. 样例 1 中的一步  nums[0]=4, i=2, x=2 → sl=[4]。
            sl.add(nums[i - x])
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(sl, nums[i])
            if j < len(sl):
                # 2. ans 是滚动维护的历史最小值。新候选 sl[j] - nums[i] 不能改进时保留原值。
                ans = min(ans, sl[j] - nums[i])
            if j:
                # 3. ans 是滚动维护的历史最小值。新候选 nums[i] - sl[j - 1] 不能改进时保留原值。
                ans = min(ans, nums[i] - sl[j - 1])
        return ans

Solution = SolutionV1
