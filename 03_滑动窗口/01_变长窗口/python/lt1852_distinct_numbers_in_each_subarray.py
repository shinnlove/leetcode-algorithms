# LeetCode 1852 · 每个子数组的数字种类数 / Distinct Numbers in Each Subarray · Medium
# 配套笔记  ../LT_1852_滑动窗口_每个子数组的数字种类数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,2,1,3],3] → [3,2,2,2,3]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1716
# https://leetcode.cn/problems/distinct-numbers-in-each-subarray/
# 滑动窗口 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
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

# 解法 1 · 滑动窗口 + 哈希表
# 对每个长为 $k$ 的窗口统计不同数字个数。 $n≤ 10^5$，每个窗口单独用集合去重会超时。 维护窗口内的频次表：右端进入加一，左端离开减一至 $0$ 则删除。表的大小即当前窗口的不同个数，窗口滑动一遍即可。
# 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度，而 k 为题目给定的参数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
class SolutionV1:
    def distinctNumbers(self, nums: list[int], k: int) -> list[int]:
        # 1. 样例 1 中的一步  nums=[1,2,3,2,2,1,3], k=3 → cnt={1:1,2:1,3:1}。
        cnt = Counter(nums[:k])
        ans = [len(cnt)]
        for i in range(k, len(nums)):
            # 2. cnt 以 nums[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[nums[i]] += 1
            cnt[nums[i - k]] -= 1
            if cnt[nums[i - k]] == 0:
                cnt.pop(nums[i - k])
            ans.append(len(cnt))
        return ans

Solution = SolutionV1
