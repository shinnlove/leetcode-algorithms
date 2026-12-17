# LeetCode 2561 · 重排水果 / Rearranging Fruits · Hard
# 配套笔记  ../LT_2561_贪心_重排水果.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,2,2],[1,4,1,2]] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #807
# https://leetcode.cn/problems/rearranging-fruits/
# 贪心 + 构造
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2561.Rearranging%20Fruits/README.md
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

# 解法 1 · 贪心 + 构造
# 交换两篮中的水果使两边多重集相同，一次代价为二者较小值。先对每个取值做差：一侧多出的必须与另一侧多出的对换。差为奇数则无解。 需要换出的水果按值排序后，较小的一半应与较大的一半配对。直接交换代价是较小者本身；也可借全局最小水果 $mi$ 中转两次，代价 $2mi$。对较小一半取 $min(x,2mi)$ 之和。 我们可以先将两个数组中共有的元素去掉，对于剩下的每个数字，其出现的次数必须为偶数，否则无法构造出相同的数组。不妨记去除共有元素后，两数组分别为 $a$ 和 $b$。 接下来，我们考虑如何进行交换。 如果我们要交换 $a$ 中最小的数，那么我们要在 $b$ 中找到最大的数，与其进行交换；同理，如果我们要交换 $b$ 中最小的数，那么我们要在 $a$ 中找到最大的数，与其进行交换。可以通过排序来实现。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2561.Rearranging%20Fruits/README.md
class SolutionV1:
    def minCost(self, basket1: list[int], basket2: list[int]) -> int:
        cnt = Counter()
        for a, b in zip(basket1, basket2):
            # 1. cnt 以 a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[a] += 1
            cnt[b] -= 1
        # 2. 样例 1 中的一步  cnt={4:0,1:-2,2:2} → mi=1。
        mi = min(cnt)
        nums = []
        for x, v in cnt.items():
            if v % 2:
                return -1
            nums.extend([x] * (abs(v) // 2))
        # 3. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        nums.sort()
        m = len(nums) // 2
        return sum(min(x, mi * 2) for x in nums[:m])

Solution = SolutionV1



# 解法 2 · 频数表, 贪心, 快速选择
# 时间 O(n) on average，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rearranging-fruits.cpp
# Time:  O(n) on average
# Space: O(n)

import random
import collections


# freq table, greedy, quick select
class SolutionV2(object):
    def minCost(self, basket1, basket2):
        """
        :type basket1: List[int]
        :type basket2: List[int]
        :rtype: int
        """
        def nth_element(nums, n, left=0, compare=lambda a, b: a < b):
            def tri_partition(nums, left, right, target, compare):
                mid = left
                while mid <= right:
                    if nums[mid] == target:
                        mid += 1
                    elif compare(nums[mid], target):
                        nums[left], nums[mid] = nums[mid], nums[left]
                        left += 1
                        mid += 1
                    else:
                        nums[mid], nums[right] = nums[right], nums[mid]
                        right -= 1
                return left, right
            
            right = len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1
    
        cnt = collections.Counter()
        for x in basket1:
            # 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x] += 1
        for x in basket2:
            # 2. cnt 以 x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[x] -= 1
        mn = min(cnt.keys())
        swaps = []
        for k, v in cnt.items():
            if v%2:
                return -1
            swaps.extend(k for _ in range(abs(v)//2))
        nth_element(swaps, len(swaps)//2)
        return sum(min(swaps[i], mn*2) for i in range(len(swaps)//2))
