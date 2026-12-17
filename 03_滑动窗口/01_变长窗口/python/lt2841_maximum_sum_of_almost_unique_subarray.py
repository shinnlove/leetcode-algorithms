# LeetCode 2841 · 几乎唯一子数组的最大和 / Maximum Sum of Almost Unique Subarray · Medium
# 配套笔记  ../LT_2841_滑动窗口_几乎唯一子数组的最大和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,6,7,3,1,7],3,4] → 18
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1723
# https://leetcode.cn/problems/maximum-sum-of-almost-unique-subarray/
# 滑动窗口 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2841.Maximum%20Sum%20of%20Almost%20Unique%20Subarray/README.md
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
# 长度为 $k$ 且不同元素不少于 $m$ 的子数组中，要求和最大。固定长度适合滑动窗口：用哈希表维护窗口内频次与元素和，种类数达到 $m$ 时更新答案。
# 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2841.Maximum%20Sum%20of%20Almost%20Unique%20Subarray/README.md
class SolutionV1:
    def maxSum(self, nums: list[int], m: int, k: int) -> int:
        # 1. 样例 1 中的一步  nums=[2,6,7,3,1,7], k=4 → cnt={2:1,6:1,7:1,3:1}。
        cnt = Counter(nums[:k])
        s = sum(nums[:k])
        ans = s if len(cnt) >= m else 0
        for i in range(k, len(nums)):
            # 2. cnt 以 nums[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[nums[i]] += 1
            cnt[nums[i - k]] -= 1
            # 3. 本轮对 s 的贡献是 nums[i] - nums[i - k]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i] - nums[i - k]
            if cnt[nums[i - k]] == 0:
                cnt.pop(nums[i - k])
            if len(cnt) >= m:
                # 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s)
        return ans

Solution = SolutionV1
