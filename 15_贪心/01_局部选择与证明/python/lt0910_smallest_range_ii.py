# LeetCode 910 · 最小差值 II / Smallest Range II · Medium
# 配套笔记  ../LT_0910_贪心_最小差值_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1],0] → 0
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1849
# https://leetcode.cn/problems/smallest-range-ii/
# 贪心 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0910.Smallest%20Range%20II/README.md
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

# 解法 1 · 贪心 + 枚举
# 每个数只能 $+k$ 或 $-k$，枚举 $2^n$ 种分配不可行。排序后，较小的应倾向 $+k$，较大的倾向 $-k$，最优划分是某个前缀加 $k$、后缀减 $k$。 枚举分界 $i$，新的最小值为 $min(nums[0]+k,\,nums[i]-k)$，最大值为 $max(nums[i-1]+k,\,nums[-1]-k)$，取所有极差与原极差的最小值。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0910.Smallest%20Range%20II/README.md
class SolutionV1:
    def smallestRangeII(self, nums: list[int], k: int) -> int:
        # 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        nums.sort()
        ans = nums[-1] - nums[0]
        for i in range(1, len(nums)):
            # 2. 样例 3 中的一步  nums[0]=1, k=3, nums[2]=6 → mi=3。
            mi = min(nums[0] + k, nums[i] - k)
            mx = max(nums[i - 1] + k, nums[-1] - k)
            # 3. ans 是滚动维护的历史最小值。新候选 mx - mi 不能改进时保留原值。
            ans = min(ans, mx - mi)
        return ans

Solution = SolutionV1
