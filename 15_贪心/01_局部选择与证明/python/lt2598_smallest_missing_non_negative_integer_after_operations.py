# LeetCode 2598 · 执行操作后的最大 MEX / Smallest Missing Non-negative Integer After Operations · Medium
# 配套笔记  ../LT_2598_贪心_执行操作后的最大_MEX.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-10,7,13,6,8],5] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1874
# https://leetcode.cn/problems/smallest-missing-non-negative-integer-after-operations/
# 计数、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2598.Smallest%20Missing%20Non-negative%20Integer%20After%20Operations/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/337/d/README.md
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

# 解法 1 · 计数
# 每个数可加减任意次 $value$，即可以变成与它同余的任意整数。求操作后能达到的最小 $mex$。 同余类 $r$ 能提供 $r,r+value,r+2value,\ldots$。从 $0$ 起依次需要余数 $0,1,\ldots$，某余数用尽时该整数即为 $mex$。统计各余数个数后线性扫描即可。
# 时间复杂度 O(n)，空间复杂度 O(value)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2598.Smallest%20Missing%20Non-negative%20Integer%20After%20Operations/README.md
class SolutionV1:
    def findSmallestInteger(self, nums: list[int], value: int) -> int:
        cnt = Counter(x % value for x in nums)
        for i in range(len(nums) + 1):
            if cnt[i % value] == 0:
                return i
            # cnt 以 i % value 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[i % value] -= 1

# 解法 2 · 逐项维护状态
# - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。由于加多少个数，就只能减多少个数，所以第二个循环至多循环 $O(n)$ 次。 - 空间复杂度：$O(min(n,m))$。哈希表中至多有 $O(min(n,m))$ 个元素。 此外，把哈希表换成数组更快。
# 时间复杂度：O(n+m)，其中 n 是 nums 的长度。 空间复杂度：O(m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/337/d/README.md
class SolutionV2:
    def findSmallestInteger(self, nums: List[int], m: int) -> int:
        cnt = [0] * m
        for x in nums:
            # cnt 以 x % m 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x % m] += 1

        i = cnt.index(min(cnt))
        return m * cnt[i] + i

Solution = SolutionV1
