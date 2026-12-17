# LeetCode 3289 · 数字小镇中的捣蛋鬼 / The Two Sneaky Numbers of Digitville · Easy
# 配套笔记  ../LT_3289_数学与数论_数字小镇中的捣蛋鬼.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,1,0]] → [0,1]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1070
# https://leetcode.cn/problems/the-two-sneaky-numbers-of-digitville/
# 计数、位运算、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3289.The%20Two%20Sneaky%20Numbers%20of%20Digitville/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/415/a/README.md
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
# 数组含 $0\ldots n-1$ 各一次，另有两个数各多一次。 $n≤ 100$，计数后收集频数为 $2$ 的值即可。 哈希或长为 $n$ 的数组统计出现次数，等于 $2$ 的两个数就是答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3289.The%20Two%20Sneaky%20Numbers%20of%20Digitville/README.md
class SolutionV1:
    def getSneakyNumbers(self, nums: list[int]) -> list[int]:
        # 样例 1 中的一步  nums=[0,1,1,0] → cnt={0:2,1:2}。
        cnt = Counter(nums)
        return [x for x, v in cnt.items() if v == 2]

# 解法 2 · 位运算
# 方法一用了线性额外空间。两个重复数的异或等于「数组全部异或再异或 $0\ldots n-1$」。取该异或值的最高不同位，按这一位把数分成两组分别异或，即可在 $O(1)$ 额外空间分离两个答案。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3289.The%20Two%20Sneaky%20Numbers%20of%20Digitville/README.md
class SolutionV2:
    def getSneakyNumbers(self, nums: list[int]) -> list[int]:
        n = len(nums) - 2
        xx = nums[n] ^ nums[n + 1]
        for i in range(n):
            xx ^= i ^ nums[i]
        k = xx.bit_length() - 1
        ans = [0, 0]
        for x in nums:
            ans[x >> k & 1] ^= x
        for i in range(n):
            ans[i >> k & 1] ^= i
        return ans

# 解法 3 · 逐项维护状态
# - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(1)$。 设多出的两个数分别为 $x$ 和 $y$。 也就是说，$nums = [0,1,2,…,n-1,x,y]$。 设 $nums$ 的元素和为 $s$，$nums$ 的元素平方之和为 $s_2$，那么有 $$ \begin{aligned} &x+y = s - (0 + 1 + 2 + … + n-1) = a \\ &x^2+y^2 = s_2 - (0^2 + 1^2 + 2^2 + … + (n-1)^2) = b \\ \end{aligned} $$ 解得 $$ \begin{cases} x = \dfrac{a-\sqrt{2b-a^2}}{2} \\ y = \dfrac{a+\sqrt{2b-a^2}}{2} \\ \end{cases} $$ 也可以先算出 $x$，然后算出 $y=a-x$。
# 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/415/a/README.md
class SolutionV3:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        n = len(nums) - 2
        a = -n * (n - 1) // 2
        b = -n * (n - 1) * (n * 2 - 1) // 6
        for x in nums:
            a += x
            b += x * x
        x = (a - isqrt(b * 2 - a * a)) // 2
        return [x, a - x]

Solution = SolutionV1
