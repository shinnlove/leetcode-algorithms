# LeetCode 384 · 打乱数组 / Shuffle an Array · Medium
# 配套笔记  ../LT_0384_数学与数论_打乱数组.md
# 手算样例 1（参数列表 → 参考结果）  [["Solution","shuffle","reset","shuffle"],[[[1,2,3]],[],[],[]]] → [null,[3,1,2],[1,2,3],[1,3,2]]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #726
# https://leetcode.cn/problems/shuffle-an-array/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0384.Shuffle%20an%20Array/README.md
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

# 解法 1 · 等概率交换洗牌
# 实现重置与均匀乱序。重置须保留原数组副本。Fisher–Yates 从左到右把 $i$ 与 $[i,n)$ 中随机位置交换，每个排列等概。 `reset` 从副本拷回；`shuffle` 就地洗牌后返回。
# 保存初始数组 O(n)。Fisher–Yates 洗牌 O(n)，生成独立数组时额外 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0384.Shuffle%20an%20Array/README.md
class SolutionV1:
    def __init__(self, nums: list[int]):
        self.nums = nums
        self.original = nums.copy()

    def reset(self) -> list[int]:
        self.nums = self.original.copy()
        return self.nums

    def shuffle(self) -> list[int]:
        for i in range(len(self.nums)):
            j = random.randrange(i, len(self.nums))
            self.nums[i], self.nums[j] = self.nums[j], self.nums[i]
        return self.nums


# Your SolutionV1 object will be instantiated and called as such:
# obj = SolutionV1(nums)
# param_1 = obj.reset()
# param_2 = obj.shuffle()

Solution = SolutionV1
