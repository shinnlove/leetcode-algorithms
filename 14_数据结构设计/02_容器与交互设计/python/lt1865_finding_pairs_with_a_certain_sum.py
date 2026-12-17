# LeetCode 1865 · 找出和为指定值的下标对 / Finding Pairs With a Certain Sum · Medium
# 配套笔记  ../LT_1865_数据结构设计_找出和为指定值的下标对.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1030
# https://leetcode.cn/problems/finding-pairs-with-a-certain-sum/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1865.Finding%20Pairs%20With%20a%20Certain%20Sum/README.md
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

# 解法 1 · 哈希表
# 要支持修改 $nums2$ 的一个元素，并查询 $nums1[i]+nums2[j]=tot$ 的对数。 $nums2$ 很长，每次查询双层枚举不可行。 $nums1$ 长度不超过 $10^3$，对其枚举即可。用哈希表维护 $nums2$ 的频次： $count$ 对每个 $x\in nums1$ 累加 $cnt[tot-x]$； $add$ 时先减旧值再加新值。 我们注意到，数组 $nums1$ 的长度不超过 ${10}^3$，数组 $nums2$ 的长度达到 ${10}^5$，因此，如果直接暴力枚举所有下标对 $(i, j)$，计算 $nums1[i] + nums2[j]$ 是否等于指定值 $tot$，那么会超出时间限制。 能否只枚举长度较短的数组 $nums1$ 呢？答案是可以的。
# 时间复杂度 O(nq)，空间复杂度 O(m)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度，而 q 是调用 count 方法的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1865.Finding%20Pairs%20With%20a%20Certain%20Sum/README.md
class FindSumPairsV1:
    def __init__(self, nums1: list[int], nums2: list[int]):
        self.cnt = Counter(nums2)
        self.nums1 = nums1
        self.nums2 = nums2

    def add(self, index: int, val: int) -> None:
        self.cnt[self.nums2[index]] -= 1
        self.nums2[index] += val
        self.cnt[self.nums2[index]] += 1

    def count(self, tot: int) -> int:
        return sum(self.cnt[tot - x] for x in self.nums1)


# Your FindSumPairsV1 object will be instantiated and called as such:
# obj = FindSumPairsV1(nums1, nums2)
# obj.add(index,val)
# param_2 = obj.count(tot)

FindSumPairs = FindSumPairsV1
