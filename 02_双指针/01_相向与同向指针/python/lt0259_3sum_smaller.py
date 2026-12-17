# LeetCode 259 · 较小的三数之和 / 3Sum Smaller · Medium
# 配套笔记  ../LT_0259_双指针_较小的三数之和.md
# 手算样例 1（参数列表 → 参考结果）  [[-2,0,1,3],2] → 2
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1176
# https://leetcode.cn/problems/3sum-smaller/
# 排序 + 双指针 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0259.3Sum%20Smaller/README.md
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

# 解法 1 · 排序 + 双指针 + 枚举
# 三元组顺序无关，可先排序。固定最小下标 $i$ 后，在右侧用双指针统计和小于 $target$ 的对数。 若 $nums[i]+nums[j]+nums[k]<target$，则 $j$ 与 $(j,k]$ 中每个 $k'$ 都合法，一次加上 $k-j$ 并右移 $j$；否则左移 $k$。
# 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0259.3Sum%20Smaller/README.md
class SolutionV1:
    def threeSumSmaller(self, nums: list[int], target: int) -> int:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        ans, n = 0, len(nums)
        for i in range(n - 2):
            j, k = i + 1, n - 1
            while j < k:
                # 2. 样例 1 中的一步  nums[0]=-2, i=0, nums[1]=0 → x=1。
                x = nums[i] + nums[j] + nums[k]
                if x < target:
                    # 3. 本轮对 ans 的贡献是 k - j。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += k - j
                    j += 1
                else:
                    k -= 1
        return ans

Solution = SolutionV1
