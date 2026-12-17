# LeetCode 3355 · 零数组变换 I / Zero Array Transformation I · Medium
# 配套笔记  ../LT_3355_前后缀与差分_零数组变换_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,1],[[0,2]]] → true
# 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1011
# https://leetcode.cn/problems/zero-array-transformation-i/
# 差分数组、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3355.Zero%20Array%20Transformation%20I/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/424/b/README.md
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

# 解法 1 · 差分数组
# 每个询问把 $[l,r]$ 各减一（实际是提供一次覆盖），问全部询问用完后能否把 $nums$ 盖到 $0$。 $n,m ≤ 10^5$，不能逐询问改数组。 覆盖次数是区间加，差分数组在 $l$ 加一、 $r+1$ 减一，前缀和即每位被覆盖次数。 若某位 $nums[i]$ 大于覆盖次数，则无法归零。 我们可以使用差分数组来解决这个问题。 定义一个长度为 $n + 1$ 的数组 $d$，初始值全部为 $0$。对于每个查询 $[l, r]$，我们将 $d[l]$ 加 $1$，将 $d[r + 1]$ 减 $1$。 然后我们遍历数组 $d$ 在 $[0, n - 1]$ 范围内的每个元素，累加前缀和 $s$，如果 $nums[i] > s$，说明 $nums$ 不能转换为零数组，返回 $false$。 遍历结束后，返回 $true$。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别为数组 nums 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3355.Zero%20Array%20Transformation%20I/README.md
class SolutionV1:
    def isZeroArray(self, nums: list[int], queries: list[list[int]]) -> bool:
        # 1. 样例 1 中的一步  nums=[1,0,1] → d=[0,0,0,0]。
        d = [0] * (len(nums) + 1)
        for l, r in queries:
            # 2. d 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            d[l] += 1
            d[r + 1] -= 1
        s = 0
        for x, y in zip(nums, d):
            # 3. 本轮对 s 的贡献是 y。手推时保留累加前后的两个值，检查是否多算了一次。
            s += y
            if x > s:
                return False
        return True

# 解法 2 · 前缀和
# 题意可以转换成： - 把 $[l_i,r_i]$ 中的元素都减一，最终数组中的所有元素是否都 $≤ 0$？ 如果所有元素都 $≤ 0$，那么我们可以撤销一部分元素的减一，使其调整为 $0$，从而满足原始题意的要求。 这可以用差分数组计算，详细原理讲解。 代码实现时，计算的是「区间减一」执行的次数。累加差分数组，可以得到在 $nums[i]$ 处减一的次数 $sumD$。 如果 $nums[i] > sumD$，意味着 $nums[i]$ 减少后大于 $0$，不符合要求。
# 时间复杂度：O(n+q)，其中 n 是 nums 的长度，q 是 queries 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/424/b/README.md
class SolutionV2:
    def isZeroArray(self, nums: List[int], queries: List[List[int]]) -> bool:
        diff = [0] * (len(nums) + 1)
        for l, r in queries:
            # diff 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            diff[l] += 1
            diff[r + 1] -= 1

        for x, sum_d in zip(nums, accumulate(diff)):
            # 此时 sum_d 表示 x=nums[i] 要减掉多少
            if x > sum_d:  # x 无法变成 0
                return False
        return True

Solution = SolutionV1
