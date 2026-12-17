# LeetCode 454 · 四数相加 II / 4Sum II · Medium
# 配套笔记  ../LT_0454_数组与哈希_四数相加_II.md
# 四个数组拆成两组，对两两和做频数匹配。
# 手算样例 1（参数列表 → 参考结果）  [[1,2],[-2,-1],[-1,2],[0,2]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #920
# https://leetcode.cn/problems/4sum-ii/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0454.4Sum%20II/README.md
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

# 解法 1 · 哈希表
# 四重循环是 $O(n^4)$， $n≤ 200$ 不可行。和为 $0$ 可拆成两对： $(a+b)+(c+d)=0$。 哈希表统计 $nums1,nums2$ 所有两两和的次数，再枚举 $c,d$ 累加 $cnt[-(c+d)]$。 两两枚举是 $O(n^2)$，把四元组查找变成哈希查询。 我们可以将数组 $nums1$ 和 $nums2$ 中的元素 $a$ 和 $b$ 相加，将所有可能的和存储在哈希表 $cnt$ 中，其中键为两数之和，值为两数之和出现的次数。 然后我们遍历数组 $nums3$ 和 $nums4$ 中的元素 $c$ 和 $d$，令 $c+d$ 为目标值，那么答案即为 $cnt[-(c+d)]$ 的累加和。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0454.4Sum%20II/README.md
class SolutionV1:
    def fourSumCount(
        self, nums1: list[int], nums2: list[int], nums3: list[int], nums4: list[int]
    ) -> int:
        cnt = Counter(a + b for a in nums1 for b in nums2)
        return sum(cnt[-(c + d)] for c in nums3 for d in nums4)

Solution = SolutionV1
