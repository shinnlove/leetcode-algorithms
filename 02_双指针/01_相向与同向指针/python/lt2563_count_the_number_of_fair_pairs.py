# LeetCode 2563 · 统计公平数对的数目 / Count the Number of Fair Pairs · Medium
# 配套笔记  ../LT_2563_双指针_统计公平数对的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,7,4,4,5],3,6] → 6
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #598
# https://leetcode.cn/problems/count-the-number-of-fair-pairs/
# 排序 + 二分查找、两次相向双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2563.Count%20the%20Number%20of%20Fair%20Pairs/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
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
# 统计满足 $lower≤ nums[i]+nums[j]≤ upper$ 的无序对。双重循环在 $n≤ 10^5$ 时不可行。 和只与取值有关，排序不改变答案。固定 $x=nums[i]$ 后，另一侧落在 $[lower-x,upper-x]$，两次下界之差即个数，下标从 $i+1$ 起以免重复。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2563.Count%20the%20Number%20of%20Fair%20Pairs/README.md
class SolutionV1:
    def countFairPairs(self, nums: list[int], lower: int, upper: int) -> int:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        ans = 0
        for i, x in enumerate(nums):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(nums, lower - x, lo=i + 1)
            # 2. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            k = bisect_left(nums, upper - x + 1, lo=i + 1)
            ans += k - j
        return ans

# 解法 2 · 两次相向双指针
# - 时间复杂度：$O(nlog n)$，其中 $n$ 为 $nums$ 的长度。瓶颈在排序上。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 我们也可以枚举左边的 $i$，统计右边有多少个合法的 $j$。 枚举 $i$，计算满足 $j>i$ 且 $nums[j] ≤ upper - nums[i]$ 的 $j$ 的个数，记作 $\text{count}(upper)$。 枚举 $i$，计算满足 $j>i$ 且 $nums[j] < lower - nums[i]$，也就是 $nums[j] ≤ lower - 1 - nums[i]$ 的 $j$ 的个数，记作 $\text{count}(lower-1)$。 答案就是 $\text{count}(upper) - \text{count}(lower-1)$。 怎么计算 $\text{count}(upper)$？ 初始化 $j=n-1$。
# 时间复杂度：O(nlog n)，其中 n 为 nums 的长度。瓶颈在排序上。 空间复杂度：O(1)。忽略排序的栈开销。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
class SolutionV2:
    def countFairPairs(self, nums: List[int], lower: int, upper: int) -> int:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        def count(upper: int) -> int:
            res = 0
            j = len(nums) - 1
            for i, x in enumerate(nums):
                while j > i and nums[j] > upper - x:
                    j -= 1
                if j == i:
                    break
                # 2. 本轮对 res 的贡献是 j - i。手推时保留累加前后的两个值，检查是否多算了一次。
                res += j - i
            return res
        return count(upper) - count(lower - 1)

Solution = SolutionV1
