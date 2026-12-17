# LeetCode 881 · 救生艇 / Boats to Save People · Medium
# 配套笔记  ../LT_0881_贪心_救生艇.md
# 最重者必须上船，能与最轻者同船则配对。
# 手算样例 1（参数列表 → 参考结果）  [[1,2],3] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #341
# https://leetcode.cn/problems/boats-to-save-people/
# 贪心 + 双指针、计数 Sort
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0881.Boats%20to%20Save%20People/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boats-to-save-people.md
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

# 解法 1 · 贪心 + 双指针
# 每艘船最多两人且体重和不超过 $limit$，求最少船数。 $n≤ 5· 10^4$，应让最重者尽量与最轻者同船。 排序后双指针：两端能同船则两人一起走，否则最重者独自走。每步消耗一艘船，直到指针交错。 排序后，使用双指针分别指向数组首尾，每次取两个指针指向的元素之和与 $limit$ 比较，如果小于等于 $limit$，则两个指针同时向中间移动一位，否则只移动右指针。累加答案即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 people 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0881.Boats%20to%20Save%20People/README.md
class SolutionV1:
    def numRescueBoats(self, people: list[int], limit: int) -> int:
        # 1. 先把 people 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        people.sort()
        ans = 0
        i, j = 0, len(people) - 1
        while i <= j:
            if people[i] + people[j] <= limit:
                # 2. 样例 1 中的一步  i=0 → i=1。
                i += 1
            j -= 1
            # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return ans

# 解法 2 · 计数 Sort
# When the range of weights is limited, counting sort can be faster than comparison-based sorting. We count the frequency of each weight, then reconstruct the sorted array. After sorting, we apply the same two-pointer greedy strategy as before.
# 时间: O(n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boats-to-save-people.md
class SolutionV2:
    def numRescueBoats(self, people: List[int], limit: int) -> int:
        m = max(people)
        count = [0] * (m + 1)
        for p in people:
            # 1. count 以 p 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[p] += 1

        idx, i = 0, 1
        while idx < len(people):
            while count[i] == 0:
                i += 1
            people[idx] = i
            # 2. count 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            count[i] -= 1
            idx += 1

        res, l, r = 0, 0, len(people) - 1
        while l <= r:
            remain = limit - people[r]
            r -= 1
            # 3. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            res += 1
            if l <= r and remain >= people[l]:
                l += 1
        return res

Solution = SolutionV1
