# LeetCode 1995 · 统计特殊四元组 / Count Special Quadruplets · Easy
# 配套笔记  ../LT_1995_数组与哈希_统计特殊四元组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,6]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1674
# https://leetcode.cn/problems/count-special-quadruplets/
# 暴力枚举、哈希表、哈希表（枚举优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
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

# 解法 1 · 暴力枚举
# $n≤ 50$，四重循环枚举 $a<b<c<d$ 并判断和式，时间可接受。
# 若直接检查四重循环，O(n⁴) 时间、O(1) 额外空间；将差或和存入计数表后取 O(n²) 或 O(n³)，具体取决于固定的下标层数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
class SolutionV1:
    def countQuadruplets(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        for a in range(n - 3):
            for b in range(a + 1, n - 2):
                for c in range(b + 1, n - 1):
                    for d in range(c + 1, n):
                        if nums[a] + nums[b] + nums[c] == nums[d]:
                            # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += 1
        return ans

# 解法 2 · 哈希表
# 四重循环常数偏大。从右固定 $c$，哈希统计其右侧 $d$ 的值，再枚举 $a,b$ 查询 $nums[a]+nums[b]+nums[c]$ 的出现次数，降为 $O(n^3)$。
# 若直接检查四重循环，O(n⁴) 时间、O(1) 额外空间；将差或和存入计数表后取 O(n²) 或 O(n³)，具体取决于固定的下标层数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
class SolutionV2:
    def countQuadruplets(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        counter = Counter()
        for c in range(n - 2, 1, -1):
            # counter 以 nums[c + 1] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            counter[nums[c + 1]] += 1
            for a in range(c - 1):
                for b in range(a + 1, c):
                    ans += counter[nums[a] + nums[b] + nums[c]]
        return ans

# 解法 3 · 哈希表（枚举优化）
# 仍可再降一重：从右枚举 $b$，把所有 $d-c$（ $c=b+1$）计入哈希，再枚举 $a$ 查询 $nums[a]+nums[b]$，总时间 $O(n^2)$。
# 若直接检查四重循环，O(n⁴) 时间、O(1) 额外空间；将差或和存入计数表后取 O(n²) 或 O(n³)，具体取决于固定的下标层数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
class SolutionV3:
    def countQuadruplets(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        counter = Counter()
        for b in range(n - 3, 0, -1):
            c = b + 1
            for d in range(c + 1, n):
                # counter 以 nums[d] - nums[c] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                counter[nums[d] - nums[c]] += 1
            for a in range(b):
                ans += counter[nums[a] + nums[b]]
        return ans

Solution = SolutionV1
