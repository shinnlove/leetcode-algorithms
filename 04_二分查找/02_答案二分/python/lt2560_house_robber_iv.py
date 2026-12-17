# LeetCode 2560 · 打家劫舍 IV / House Robber IV · Medium
# 配套笔记  ../LT_2560_二分查找_打家劫舍_IV.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,5,9],2] → 5
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #570
# https://leetcode.cn/problems/house-robber-iv/
# 二分查找 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2560.House%20Robber%20IV/README.md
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

# 解法 1 · 二分查找 + 贪心
# 能力定义为所偷房屋金额的最大值，房屋不能相邻，要偷至少 $k$ 间并最小化该能力。枚举子集在 $n≤ 10^5$ 下不可行。 能力 $x$ 越大越容易凑满 $k$ 间，故对 $x$ 二分。检验时从左到右贪心：金额不超过 $x$ 且与上一间不相邻就偷，能偷满 $k$ 则 $x$ 可行。 $bisect\_left$ 给出最小可行能力。 题目求的是窃贼的最小窃取能力，我们可以二分枚举窃贼的窃取能力，对于枚举的能力 $x$，我们可以通过贪心的方式判断窃贼是否能够窃取至少 $k$ 间房屋，具体地，我们从左到右遍历数组，对于当前遍历到的房屋 $i$，如果 $nums[i] ≤ x$ 且 $i$ 与上一个窃取的房屋的下标之差大于 $1$，则窃贼可以窃取房屋 $i$，否则窃贼不能窃取房屋 $i$。
# 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums 的长度和数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2560.House%20Robber%20IV/README.md
class SolutionV1:
    def minCapability(self, nums: list[int], k: int) -> int:
        def f(x):
            cnt, j = 0, -2
            for i, v in enumerate(nums):
                if v > x or i == j + 1:
                    continue
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                j = i
            return cnt >= k

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(max(nums) + 1), True, key=f)

Solution = SolutionV1
