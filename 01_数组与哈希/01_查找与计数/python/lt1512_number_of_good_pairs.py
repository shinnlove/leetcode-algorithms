# LeetCode 1512 · 好数对的数目 / Number of Good Pairs · Easy
# 配套笔记  ../LT_1512_数组与哈希_好数对的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,1,3]] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #541
# https://leetcode.cn/problems/number-of-good-pairs/
# 计数、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1512.Number%20of%20Good%20Pairs/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-pairs.md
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
# 统计满足 $i<j$ 且 $nums[i]=nums[j]$ 的下标对。双重循环在 $n≤ 100$ 时可通过，但每次都回头扫描相同值。 对当前 $x$ 而言，它能与此前出现的每一个 $x$ 各组成一对。用计数器记录已扫过的频次，遇到 $x$ 时先把已有次数加入答案再自增，一次遍历即可。 遍历数组，对于每个元素 $x$，计算 $x$ 之前有多少个元素与其相等，即为 $x$ 与之前元素组成的好数对的数目。遍历完数组后，即可得到答案。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为数组长度，而 C 为数组中元素的取值范围。本题中 C = 101。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1512.Number%20of%20Good%20Pairs/README.md
class SolutionV1:
    def numIdenticalPairs(self, nums: list[int]) -> int:
        ans = 0
        cnt = Counter()
        for x in nums:
            # 本轮对 ans 的贡献是 cnt[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[x]
            cnt[x] += 1
        return ans

# 解法 2 · 枚举所有候选
# A good pair is defined as a pair `(i, j)` where `i < j` and `nums[i] == nums[j]`. The simplest approach is to check every possible pair of indices and count those that satisfy both conditions.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-pairs.md
class SolutionV2:
    def numIdenticalPairs(self, nums: List[int]) -> int:
        res = 0
        for i in range(len(nums)):
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, len(nums)):
                if nums[i] == nums[j]:
                    # 2. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += 1
        return res

Solution = SolutionV1
