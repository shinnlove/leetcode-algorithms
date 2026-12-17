# LeetCode 3723 · 数位平方和的最大值 / Maximize Sum of Squares of Digits · Medium
# 配套笔记  ../LT_3723_贪心_数位平方和的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [2,3] → "30"
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1511
# https://leetcode.cn/problems/maximize-sum-of-squares-of-digits/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3723.Maximize%20Sum%20of%20Squares%20of%20Digits/README.md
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

# 解法 1 · 贪心
# 直接枚举所有恰好 $num$ 位、数位和为 $sum$ 的整数并比较分数，在 $num$ 达到 $2× 10^5$ 时无法完成。候选规模随位数指数增长，而平方和仍与数字的分布有关，比较本身成为瓶颈。由于平方在非负整数上是凸函数，总和固定时数字越集中平方和越大，最优的数字多重集只能是尽可能多的 $9$ 再加上至多一个余数。我们把这些较大的数字从高位写起：平方和不变，同时在所有同分整数中取到数值最大者，因此答案可以按这一顺序直接拼成字符串。
# 时间复杂度 O(num)，空间复杂度 O(num)。其中 num 是好整数的位数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3723.Maximize%20Sum%20of%20Squares%20of%20Digits/README.md
class SolutionV1:
    def maxSumOfSquares(self, num: int, sum: int) -> str:
        if num * 9 < sum:
            return ""
        # 1. 样例 1 中的一步  sum=3 → k=0, s=3。
        k, s = divmod(sum, 9)
        ans = "9" * k
        if s:
            # 2. 本轮对 ans 的贡献是 str(s)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += str(s)
        ans += "0" * (num - len(ans))
        return ans

Solution = SolutionV1
