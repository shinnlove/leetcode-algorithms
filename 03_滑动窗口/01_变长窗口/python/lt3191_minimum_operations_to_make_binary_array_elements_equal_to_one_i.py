# LeetCode 3191 · 使二进制数组全部等于 1 的最少操作次数 I / Minimum Operations to Make Binary Array Elements Equal to One I · Medium
# 配套笔记  ../LT_3191_滑动窗口_使二进制数组全部等于_1_的最少操作次数_I.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,1,1,0,0]] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #919
# https://leetcode.cn/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/
# 顺序遍历 + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3191.Minimum%20Operations%20to%20Make%20Binary%20Array%20Elements%20Equal%20to%20One%20I/README.md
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

# 解法 1 · 顺序遍历 + 模拟
# 每次翻转长度为 $3$ 的窗口。从左遇到 $0$ 若不立刻翻，左侧这个 $0$ 再无机会被更靠右的窗口覆盖。 贪心在每个 $0$ 处翻转 $i,i+1,i+2$；若 $i+2$ 越界则不可能。 顺序扫描，遇 $0$ 则异或后两位并计数。扫完若曾越界返回 $-1$，否则返回次数。 我们注意到，数组中的第一个为 $0$ 的位置，一定需要进行一次反转操作，否则无法将其变为 $1$。因此，我们可以顺序遍历数组，每次遇到 $0$，就将其后两个元素进行反转操作，累计一次操作次数。 遍历结束后，返回答案即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3191.Minimum%20Operations%20to%20Make%20Binary%20Array%20Elements%20Equal%20to%20One%20I/README.md
class SolutionV1:
    def minOperations(self, nums: list[int]) -> int:
        ans = 0
        for i, x in enumerate(nums):
            if x == 0:
                if i + 2 >= len(nums):
                    return -1
                # 1. 样例 1 中的一步  nums[4]=0, i=3 → nums[4]=1。
                nums[i + 1] ^= 1
                nums[i + 2] ^= 1
                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

Solution = SolutionV1
