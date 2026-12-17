# LeetCode 3862 · 找出最小平衡下标 / Find the Smallest Balanced Index · Medium
# 配套笔记  ../LT_3862_前后缀与差分_找出最小平衡下标.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,2]] → 1
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1498
# https://leetcode.cn/problems/find-the-smallest-balanced-index/
# 枚举、优化前、相向双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3862.Find%20the%20Smallest%20Balanced%20Index/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/492/b/README.md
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

# 解法 1 · 枚举
# 平衡下标满足左侧和等于右侧积。 $n ≤ 10^5$，元素为正，右侧积随下标左移严格增大。 下标左移时左侧和减小、右侧积增大，等式至多成立一次，故存在则唯一，不必从左扫完全部位置。 自右向左维护剩余左侧和与右侧积，相等即返回；若积已不小于剩余和，其后更不可能相等。 一次逆序遍历即可判定。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3862.Find%20the%20Smallest%20Balanced%20Index/README.md
class SolutionV1:
    def smallestBalancedIndex(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[2,1,2] → s=5。
        s = sum(nums)
        p = 1
        for i in range(len(nums) - 1, -1, -1):
            s -= nums[i]
            if s == p:
                return i
            p *= nums[i]
            # 2. 边界自测  令 p 恰好等于 s，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if p >= s:
                break
        return -1

# 解法 2 · 优化前
# 定义 $sum[i]$ 表示 $[0,i-1]$ 的元素和（前缀和）。特别地，$sum[0] = 0$。 定义 $mul[i]$ 表示 $[i+1,n-1]$ 的元素积（后缀积）。特别地，$mul[n-1] = 1$。 问题变成： - 寻找满足 $sum[i] = mul[i]$ 的最小的下标 $i$。 由于 $nums[i] > 0$，所以 $sum$ 是严格递增的，$mul$ 是（非严格）递减的。画出函数图像的话，至多有一个交点。 所以本题要么无解，要么恰好有一个解。 代码实现时，可以先把 $sum$ 算出来，然后倒着遍历 $nums$，同时计算 $mul$。这样做，$mul$ 可以简化成一个变量。 此外，当 $i=0$ 时，$sum[0] = 0$，$mul[0]>0$，所以 $sum[0] \ne mul[0]$。所以第二个循环只需循环到 $i=1$。
# 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/492/b/README.md
class SolutionV2:
    def smallestBalancedIndex(self, nums: list[int]) -> int:
        pre = list(accumulate(nums, initial=0))  # pre[i] 表示 [0,i-1] 之和
        mul = 1  # [i+1,n-1] 之积
        for i in range(len(nums) - 1, 0, -1):
            # 如果 pre[i] < mul，那么继续向左遍历，mul 越来越大（或者不变），pre 越来越小，不可能找到答案
            # 边界自测  令 pre[i] 恰好等于 mul，不会进入这一分支。若改变比较符号，最小反例是什么？
            if pre[i] < mul:
                break
            if pre[i] == mul:  # [0,i-1] 之和等于 [i+1,n-1] 之积
                return i
            mul *= nums[i]
        return -1

# 解法 3 · 相向双指针
# - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(1)$。 左指针从 $0$ 开始，右指针从 $n-1$ 开始。 比较前缀和与后缀积的大小，谁小就移动哪边的指针（排除了一个错误答案）。 注意前缀和等于后缀积的情况。由于 $nums$ 包含 $1$： - 如果把前缀和加上 $1$，移动左指针，万一剩下的数都是 $1$，这会导致前缀和始终大于后缀积，最后返回的是 $-1$，计算错误。 - 右指针是可以移动的（排除了一个错误答案）。反证法：假设右指针是答案，由于 $nums$ 中的数都是正数，前缀和加上中间剩余的数会大于后缀积，矛盾。 所以前缀和等于后缀积的情况，要移动右指针。 优化：由于 $n≤ 10^5$ 以及 $nums[i]≤ 10^9$，所以前缀和不会超过 $10^{14}$。因此，一旦发现后缀积超过 $10^{14}$，那么后续不可能出现前缀和等于后缀积的情况，可以直接返回 $-1$。
# 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/492/b/README.md
class SolutionV3:
    def smallestBalancedIndex(self, nums: list[int]) -> int:
        pre, suf = 0, 1
        l, r = 0, len(nums) - 1
        while l < r and suf <= 10 ** 14:
            # 边界自测  令 pre 恰好等于 suf，不会进入这一分支。若改变比较符号，最小反例是什么？
            if pre < suf:
                pre += nums[l]
                l += 1
            else:
                suf *= nums[r]
                r -= 1
        return l if pre == suf else -1

Solution = SolutionV1
