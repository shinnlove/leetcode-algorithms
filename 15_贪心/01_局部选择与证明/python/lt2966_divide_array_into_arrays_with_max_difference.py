# LeetCode 2966 · 划分数组并满足最大差限制 / Divide Array Into Arrays With Max Difference · Medium
# 配套笔记  ../LT_2966_贪心_划分数组并满足最大差限制.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,4,8,7,9,3,5,1],2] → [[1,1,3],[3,4,5],[7,8,9]]
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #823
# https://leetcode.cn/problems/divide-array-into-arrays-with-max-difference/
# 排序、计数 Sort
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2966.Divide%20Array%20Into%20Arrays%20With%20Max%20Difference/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-arrays-with-max-difference.md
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

# 解法 1 · 排序
# 把数组分成若干长为 $3$ 的组，组内最大差 $≤ k$，并按任意顺序返回。排序后相邻三元组是差最小的分法：跨更远的元素只会增大极差。 每三段检查 $t[2]-t[0]$，超限则无解。 $n$ 为 $3$ 的倍数且可达 $10^5$，排序后线性分组。 我们先对数组进行排序，然后每次取出三个元素，如果这三个元素的最大值和最小值的差大于 $k$，则无法满足条件，返回空数组。否则，我们将这三个元素组成的数组加入答案数组中。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2966.Divide%20Array%20Into%20Arrays%20With%20Max%20Difference/README.md
class SolutionV1:
    def divideArray(self, nums: list[int], k: int) -> list[list[int]]:
        # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        ans = []
        n = len(nums)
        for i in range(0, n, 3):
            t = nums[i : i + 3]
            if t[2] - t[0] > k:
                return []
            # 2. 样例 1 中的一步  t=[1,1,3], ans=[] → ans=[[1,1,3]]。
            ans.append(t)
        return ans

# 解法 2 · 计数 Sort
# When the range of values is bounded, counting sort can be faster than comparison-based sorting. We count occurrences of each number, then iterate through possible values in order, building groups of three. As we form each group, we verify that the difference between the smallest and largest element in the group does not exceed `k`.
# 时间: O(n + m) 空间: O(n + m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-arrays-with-max-difference.md
class SolutionV2:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        max_num = max(nums)
        count = [0] * (max_num + 1)
        for num in nums:
            # 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num] += 1

        res = []
        group = []

        for num in range(max_num + 1):
            while count[num] > 0:
                group.append(num)
                # 2. count 以 num 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[num] -= 1

                if len(group) == 3:
                    if group[2] - group[0] > k:
                        return []
                    res.append(group)
                    group = []

        return res

Solution = SolutionV1
