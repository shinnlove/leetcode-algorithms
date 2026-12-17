# LeetCode 719 · 找出第 K 小的数对距离 / Find K-th Smallest Pair Distance · Hard
# 配套笔记  ../LT_0719_二分查找_找出第_K_小的数对距离.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,1],1] → 0
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1167
# https://leetcode.cn/problems/find-k-th-smallest-pair-distance/
# 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0719.Find%20K-th%20Smallest%20Pair%20Distance/README.md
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
# 数对距离的第 $k$ 小。 $n≤ 10^4$，枚举全部 $O(n^2)$ 对再排序超出限制。距离取值在 $[0, max-min]$，具有单调性：不大于 $d$ 的对数随 $d$ 增大而不减。 因此可以对距离二分，判定「有多少对数对距离 $≤ d$」。数组排序后，对每个右端点 $b$，左端最小合法值是 $b-d$，用二分找到下界即可在 $O(n log n)$ 内数完。 在 $[0, nums[-1]-nums[0]]$ 上二分最小的 $d$ 使得计数 $≥ k$，即为第 $k$ 小距离。
# 时间复杂度 O(n log n log m)。其中 n 表示 nums 的长度， m 表示 nums 中两个数的最大差值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0719.Find%20K-th%20Smallest%20Pair%20Distance/README.md
class SolutionV1:
    def smallestDistancePair(self, nums: list[int], k: int) -> int:
        def count(dist):
            cnt = 0
            for i, b in enumerate(nums):
                # 1. 样例 1 中的一步  b=3, dist=1 → a=2。
                a = b - dist
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                j = bisect_left(nums, a, 0, i)
                # 2. 本轮对 cnt 的贡献是 i - j。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += i - j
            return cnt

        # 3. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()
        return bisect_left(range(nums[-1] - nums[0]), k, key=count)


Solution = SolutionV1
