# LeetCode 2221 · 数组的三角和 / Find Triangular Sum of an Array · Medium
# 配套笔记  ../LT_2221_数学与数论_数组的三角和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 8
# 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
# 20_数学与数论 / 03_组合计数与模运算 · 全局 #1312
# https://leetcode.cn/problems/find-triangular-sum-of-an-array/
# 模拟、组合数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2221.Find%20Triangular%20Sum%20of%20an%20Array/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/75/b/2221.md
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

# 解法 1 · 模拟
# 每一轮把相邻两数之和模 $10$ 写成新数组，直到剩一个数。 $n ≤ 10^3$，模拟 $n$ 轮、第 $k$ 轮做 $k$ 次加法，总时间 $O(n^2)$，可以通过。无需闭式或组合数，按题意原地更新即可。 从长为 $n-1$ 的一轮做到长为 $1$，内层把 $nums[i]$ 写成 $(nums[i]+nums[i+1]) \bmod 10$。最后留下的 $nums[0]$ 即三角和。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2221.Find%20Triangular%20Sum%20of%20an%20Array/README.md
class SolutionV1:
    def triangularSum(self, nums: list[int]) -> int:
        for k in range(len(nums) - 1, 0, -1):
            for i in range(k):
                # 样例 1 中的一步  i=0, nums[0]=1 → nums[0]=3。
                nums[i] = (nums[i] + nums[i + 1]) % 10
        return nums[0]

# 解法 2 · 组合数学
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/75/b/2221.md
MODV2 = 10
MXV2 = 1000
POW2V2 = (2, 4, 8, 6)

# 计算组合数，需要计算阶乘及其逆元
fV2 = [0] * (MXV2 + 1)  # fV2[n] = n!（去掉质因子 2 和 5）
inv_fV2 = [0] * (MXV2 + 1)  # inv_fV2[n] = n!^-1（去掉质因子 2 和 5）
p2V2 = [0] * (MXV2 + 1)  # n! 中的 2 的幂次
p5V2 = [0] * (MXV2 + 1)  # n! 中的 5 的幂次

fV2[0] = inv_fV2[0] = 1
for i in range(1, MXV2 + 1):
    x = i

    # 分离质因子 2，计算 2 的幂次
    e2 = (x & -x).bit_length() - 1
    x >>= e2

    # 分离质因子 5，计算 5 的幂次
    e5 = 0
    while x % 5 == 0:
        e5 += 1
        x //= 5

    fV2[i] = fV2[i - 1] * x % MODV2
    inv_fV2[i] = pow(fV2[i], 3, MODV2)  # 欧拉定理求逆元
    p2V2[i] = p2V2[i - 1] + e2
    p5V2[i] = p5V2[i - 1] + e5

def combV2(n: int, k: int) -> int:
    e2 = p2V2[n] - p2V2[k] - p2V2[n - k]
    return fV2[n] * inv_fV2[k] * inv_fV2[n - k] * \
        (POW2V2[(e2 - 1) % 4] if e2 else 1) * \
        (5 if p5V2[n] - p5V2[k] - p5V2[n - k] else 1)

class SolutionV2:
    def triangularSum(self, nums: List[int]) -> int:
        n = len(nums)
        return sum(combV2(n - 1, i) * x for i, x in enumerate(nums)) % MODV2

Solution = SolutionV1
