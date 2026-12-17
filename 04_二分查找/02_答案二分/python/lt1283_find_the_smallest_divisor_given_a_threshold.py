# LeetCode 1283 · 使结果不超过阈值的最小除数 / Find the Smallest Divisor Given a Threshold · Medium
# 配套笔记  ../LT_1283_二分查找_使结果不超过阈值的最小除数.md
# 除数越大向上取整的总和越小。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,5,9],6] → 5
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #390
# https://leetcode.cn/problems/find-the-smallest-divisor-given-a-threshold/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1283.Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold/README.md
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

# 解法 1 · 二分查找
# 除数越大，向上取整之和越小，存在单调性。 $n ≤ 5× 10^4$，枚举除数不可行。在 $[1,max nums]$ 上二分最小 $v$，使 $\sum ⌈ nums_i/v ⌉ ≤ threshold$。判定一遍线性扫描。 我们注意到，对于一个数字 $v$，如果将 $nums$ 中的每个数字都除以 $v$ 的结果之和小于等于 $threshold$，那么所有大于 $v$ 的值都满足条件。这存在着单调性，因此我们可以使用二分查找的方法找到最小的满足条件的 $v$。 我们定义二分查找的左边界 $l=1$, $r=max(nums)$，每次取 $mid=(l+r)/2$，计算 $nums$ 中每个数字除以 $mid$ 的结果之和 $s$，如果 $s$ 小于等于 $threshold$，那么说明 $mid$ 满足条件，我们将 $r$ 更新为 $mid$，否则将 $l$ 更新为 $mid+1$。 最后返回 $l$ 即可。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1283.Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold/README.md
class SolutionV1:
    def smallestDivisor(self, nums: list[int], threshold: int) -> int:
        def f(v: int) -> bool:
            # 样例 1 中的一步  v=4 → v=5。
            v += 1
            return sum((x + v - 1) // v for x in nums) <= threshold

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(max(nums)), True, key=f) + 1

Solution = SolutionV1
