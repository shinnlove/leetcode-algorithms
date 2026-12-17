# LeetCode 398 · 随机数索引 / Random Pick Index · Medium
# 配套笔记  ../LT_0398_数学与数论_随机数索引.md
# 蓄水池抽样：扫描所有等于target的位置，第k次匹配以1/k概率替换答案；匹配位置无需提前建表，能以常量额外空间均匀选择。
# 手算样例 1（参数列表 → 参考结果）  [["Solution","pick","pick","pick"],[[[1,2,3,3,3]],[3],[1],[3]]] → [null,4,0,2]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #691
# https://leetcode.cn/problems/random-pick-index/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0398.Random%20Pick%20Index/README.md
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

# 解法 1 · 按目标出现位置取样
# 在数组中等概率返回 $target$ 的一个下标。预处理下标列表需 $O(n)$ 空间。水塘抽样按流式处理。 扫到第 $n$ 个匹配时以 $1/n$ 替换答案下标。不存全部位置。
# 若采用水塘抽样，每次查询 O(n)、一次扫描额外 O(1)；保存原始数组需要 O(n)。若预存下标，建表 O(n)，抽取期望 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0398.Random%20Pick%20Index/README.md
class SolutionV1:
    def __init__(self, nums: list[int]):
        self.nums = nums

    def pick(self, target: int) -> int:
        n = ans = 0
        for i, v in enumerate(self.nums):
            if v == target:
                n += 1
                x = random.randint(1, n)
                if x == n:
                    ans = i
        return ans


# Your SolutionV1 object will be instantiated and called as such:
# obj = SolutionV1(nums)
# param_1 = obj.pick(target)

Solution = SolutionV1
