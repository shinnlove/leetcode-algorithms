# LeetCode 2488 · 统计中位数为 K 的子数组 / Count Subarrays With Median K · Hard
# 配套笔记  ../LT_2488_前后缀与差分_统计中位数为_K_的子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,1,4,5],4] → 3
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1147
# https://leetcode.cn/problems/count-subarrays-with-median-k/
# 遍历 + 计数、写法一：哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2488.Count%20Subarrays%20With%20Median%20K/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/d/2488.md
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

# 解法 1 · 遍历 + 计数
# 数组是 $1..n$ 的排列，中位数为 $k$ 的子数组必须包含 $k$，且其中大于 $k$ 与小于 $k$ 的个数之差为 $0$（奇数长）或 $1$（偶数长）。 $n ≤ 10^5$，从 $k$ 的位置向右统计差 $x$ 的出现次数，再向左用 $-x$ 与 $-x+1$ 配对。 单独一侧差在 $\{0,1\}$ 的段也计入。哈希表存右侧差的频次。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2488.Count%20Subarrays%20With%20Median%20K/README.md
class SolutionV1:
    def countSubarrays(self, nums: list[int], k: int) -> int:
        i = nums.index(k)
        cnt = Counter()
        ans = 1
        x = 0
        for v in nums[i + 1 :]:
            # 1. 样例 1 中的一步  x=0, v=5, k=4 → x=1。
            x += 1 if v > k else -1
            ans += 0 <= x <= 1
            # 2. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x] += 1
        x = 0
        for j in range(i - 1, -1, -1):
            x += 1 if nums[j] > k else -1
            ans += 0 <= x <= 1
            # 3. 本轮对 ans 的贡献是 cnt[-x] + cnt[-x + 1]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[-x] + cnt[-x + 1]
        return ans

# 解法 2 · 写法一：哈希表
# 为避免出现负数下标，$sum$ 初始化为 $n$。
# 时间复杂度：O(n)，其中 n 为 nums 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/d/2488.md
class SolutionV2:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        s = n = len(nums)
        ans = 0
        cnt = [0] * (n * 2)
        cnt[n] = 1
        found_k = False
        for x in nums:
            if x == k:
                found_k = True
            elif x < k:
                s -= 1
            else:
                # 1. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                s += 1
            if not found_k:
                cnt[s] += 1  # 统计 k 左边的前缀和的出现次数
            else:
                # 2. 本轮对 ans 的贡献是 cnt[s] + cnt[s - 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += cnt[s] + cnt[s - 1]
        return ans

Solution = SolutionV1
