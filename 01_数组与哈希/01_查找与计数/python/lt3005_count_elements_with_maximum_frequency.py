# LeetCode 3005 · 最大频率元素计数 / Count Elements With Maximum Frequency · Easy
# 配套笔记  ../LT_3005_数组与哈希_最大频率元素计数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,1,4]] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #841
# https://leetcode.cn/problems/count-elements-with-maximum-frequency/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3005.Count%20Elements%20With%20Maximum%20Frequency/README.md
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

# 解法 1 · 计数
# $n ≤ 100$，统计频次后按定义求和即可。需要的是「达到最高频次的那些元素的频次之和」，而非这样的元素种类数。 先得到每个值的出现次数，再取最大值 $mx$，最后把所有等于 $mx$ 的次数相加。 一次计数、一次扫描最大值即可，哈希表或数组均可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3005.Count%20Elements%20With%20Maximum%20Frequency/README.md
class SolutionV1:
    def maxFrequencyElements(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[1,2,2,3,1,4] → cnt={1:2,2:2,3:1,4:1}。
        cnt = Counter(nums)
        mx = max(cnt.values())
        return sum(x for x in cnt.values() if x == mx)

Solution = SolutionV1
