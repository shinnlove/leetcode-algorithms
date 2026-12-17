# LeetCode 945 · 使数组唯一的最小增量 / Minimum Increment to Make Array Unique · Medium
# 配套笔记  ../LT_0945_贪心_使数组唯一的最小增量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2]] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1693
# https://leetcode.cn/problems/minimum-increment-to-make-array-unique/
# 排序 + 贪心、计数 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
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

# 解法 1 · 排序 + 贪心
# 每次只能把某个数加一，使最终互不相同，求最少次数。排序后应让每个数不小于“当前已占用的下一个空位” $y$。令 $y≤ftarrowmax(y+1,x)$，增量 $y-x$ 累加即为代价。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
class SolutionV1:
    def minIncrementForUnique(self, nums: list[int]) -> int:
        # 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        nums.sort()
        ans, y = 0, -1
        for x in nums:
            y = max(y + 1, x)
            # 2. 本轮对 ans 的贡献是 y - x。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += y - x
        return ans

# 解法 2 · 计数 + 贪心
# 排序需要 $O(n log n)$。值域加上长度后上界为 $m$，可用计数：从低到高，多余的 $cnt[i]-1$ 个 $i$ 全部挪到 $i+1$，线性扫完值域。
# 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是数组 nums 的长度加上数组的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
class SolutionV2:
    def minIncrementForUnique(self, nums: list[int]) -> int:
        m = max(nums) + len(nums)
        cnt = Counter(nums)
        ans = 0
        for i in range(m - 1):
            if (diff := cnt[i] - 1) > 0:
                cnt[i + 1] += diff
                # 本轮对 ans 的贡献是 diff。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += diff
        return ans

Solution = SolutionV1



# 解法 3 · 哈希集合、排序
# 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/python/945_Minimum_Increment_to_Make_Array_Unique.py
class SolutionV3(object):
    def minIncrementForUnique(self, A):
        """
        :type A: List[int]
        :rtype: int
        """
        if A is None or len(A) == 0:
            return 0
        res = 0
        num_set = set()
        duplicate = []
        # 1. 直接重排 A 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        A.sort()
        left, right = A[0], A[-1]
        holes = right - left + 1
        for v in A:
            if v in num_set:
                duplicate.append(v)
            else:
                num_set.add(v)
        holes = holes - len(num_set)
        # find a hole for these numbers
        for hole in range(left + 1, right):
            if holes == 0 or len(duplicate) == 0:
                break
            if hole not in num_set and hole > duplicate[0]:
                # 2. 本轮对 res 的贡献是 hole - duplicate.pop(0)。手推时保留累加前后的两个值，检查是否多算了一次。
                res += hole - duplicate.pop(0)
                holes -= 1
        while len(duplicate) != 0:
            right += 1
            # 3. 本轮对 res 的贡献是 right - duplicate.pop(0)。手推时保留累加前后的两个值，检查是否多算了一次。
            res += right - duplicate.pop(0)
        return res
