# LeetCode 628 · 三个数的最大乘积 / Maximum Product of Three Numbers · Easy
# 配套笔记  ../LT_0628_数学与数论_三个数的最大乘积.md
# 最大乘积可能来自三个最大值或两个最小负数。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,-3]] → -6
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #353
# https://leetcode.cn/problems/maximum-product-of-three-numbers/
# 排序 + 分类讨论、一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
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

# 解法 1 · 排序 + 分类讨论
# 三个数乘积的最大者，可能来自三个最大正数，也可能来自两个绝对值很大的负数再乘最大正数。 $n≤ 10^4$，排序后分类即可。 排序后比较 $nums[-1]× nums[-2]× nums[-3]$ 与 $nums[-1]× nums[0]× nums[1]$，覆盖全正、全负与正负并存。 我们先对数组 $nums$ 进行排序，接下来分两种情况讨论： - 如果 $nums$ 中全是非负数或者全是非正数，那么答案即为最后三个数的乘积，即 $nums[n-1] × nums[n-2] × nums[n-3]$； - 如果 $nums$ 中既有正数也有负数，那么答案可能是两个最小负数和一个最大整数的乘积，即 $nums[n-1] × nums[0] × nums[1]$；也可能是最后三个数的乘积，即 $nums[n-1] × nums[n-2] × nums[n-3]$。 最后返回两种情况的最大值即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
class SolutionV1:
    def maximumProduct(self, nums: list[int]) -> int:
        # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        a = nums[-1] * nums[-2] * nums[-3]
        # 2. 样例 1 中的一步  nums[-1]=2, nums[0]=-3, nums[1]=1 → b=-6。
        b = nums[-1] * nums[0] * nums[1]
        return max(a, b)

# 解法 2 · 一次遍历
# 方法一付出排序的 $O(n log n)$。乘积只依赖最小两个与最大三个数，一次遍历（或 `nlargest`）维护这五个极值即可降到线性。 我们可以不用对数组进行排序，而是维护五个变量，其中 $mi1$ 和 $mi2$ 表示数组中最小的两个数，而 $mx1$, $mx2$ 和 $mx3$ 表示数组中最大的三个数。 最后返回 $max(mi1 × mi2 × mx1, mx1 × mx2 × mx3)$ 即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0628.Maximum%20Product%20of%20Three%20Numbers/README.md
class SolutionV2:
    def maximumProduct(self, nums: list[int]) -> int:
        top3 = nlargest(3, nums)
        bottom2 = nlargest(2, nums, key=lambda x: -x)
        return max(top3[0] * top3[1] * top3[2], top3[0] * bottom2[0] * bottom2[1])

Solution = SolutionV1
