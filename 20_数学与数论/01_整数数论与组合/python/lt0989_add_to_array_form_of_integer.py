# LeetCode 989 · 数组形式的整数加法 / Add to Array-Form of Integer · Easy
# 配套笔记  ../LT_0989_数学与数论_数组形式的整数加法.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,0,0],34] → [1,2,3,4]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #829
# https://leetcode.cn/problems/add-to-array-form-of-integer/
# 模拟、Without Reverse()
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0989.Add%20to%20Array-Form%20of%20Integer/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-to-array-form-of-integer.md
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
# 数组表示的整数加上 $k$，需处理进位。从最低位起把 $k$ 加到当前位，用除法留下进位继续，直到数组与 $k$ 都耗尽。结果先低后高，最后反转。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 表示 num 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0989.Add%20to%20Array-Form%20of%20Integer/README.md
class SolutionV1:
    def addToArrayForm(self, num: list[int], k: int) -> list[int]:
        ans = []
        i = len(num) - 1
        while i >= 0 or k:
            # 样例 1 中的一步  k=34, i=3, num[3]=0 → k=34。
            k += 0 if i < 0 else num[i]
            k, x = divmod(k, 10)
            ans.append(x)
            i -= 1
        return ans[::-1]

# 解法 2 · Without Reverse()
# We can avoid the explicit reverse operation by inserting digits at the front of our result as we compute them. Using a deque (double-ended queue) or linked list allows O(1) insertion at the front. The logic remains the same: process from right to left, compute each digit with the carry, and build the result. The difference is just in how we construct the output to avoid a final reversal step.
# 时间: O(max(n, m)) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-to-array-form-of-integer.md
class SolutionV2:
    def addToArrayForm(self, num: List[int], k: int) -> List[int]:
        from collections import deque
        result = deque()
        i = len(num) - 1
        carry = 0

        while i >= 0 or k > 0 or carry > 0:
            digit = k % 10
            sum_val = carry + (num[i] if i >= 0 else 0) + digit

            result.appendleft(sum_val % 10)
            carry = sum_val // 10

            k //= 10
            i -= 1

        return list(result)

Solution = SolutionV1
