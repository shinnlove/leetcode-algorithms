# LeetCode 179 · 最大数 / Largest Number · Medium
# 配套笔记  ../LT_0179_排序与分治_最大数.md
# 字符串拼接比较 ab 和 ba，而非数值直接比较。
# 手算样例 1（参数列表 → 参考结果）  [[10,2]] → "210"
# 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
# 21_排序与分治 / 01_排序实现与比较器 · 全局 #223
# https://leetcode.cn/problems/largest-number/
# 自定义排序、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0179.Largest%20Number/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-number.md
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

# 解法 1 · 自定义排序
# 拼接出一个最大整数。按数值或普通字典序排序都不对： $9$ 应排在 $98$ 前面，因为 $998>989$。 $n≤ 100$。比较 $a+b$ 与 $b+a$ 即可决定两串的先后，整体按这个比较排序再拼接；若最高位是 $0$，说明全是 $0$，返回 $"0"$。 先转成字符串列表，再对字符串列表进行字典序降序排列。最后将列表所有字符串拼接即可。
# 时间 O(n d log n)，辅助空间 O(n d)，d 为单个整数最多位数，包含字符串与排序缓冲。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0179.Largest%20Number/README.md
class SolutionV1:
    def largestNumber(self, nums: list[int]) -> str:
        # 样例 1 中的一步  nums=[10,2] → nums=["10","2"]。
        nums = [str(v) for v in nums]
        nums.sort(key=cmp_to_key(lambda a, b: 1 if a + b < b + a else -1))
        return "0" if nums[0] == "0" else "".join(nums)

# 解法 2 · 枚举所有候选
# To form the largest number, we need to decide the order of numbers such that when concatenated, they produce the maximum value. The key insight is that comparing two numbers `a` and `b` requires checking which concatenation is larger: `a + b` or `b + a`. For example, given `9` and `34`, we compare `"934"` vs `"349"` and pick the order that gives the larger result. The brute force approach repeatedly finds the "best" number …
# 时间: O(n * N) 空间: O(N)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-number.md
class SolutionV2:
    def largestNumber(self, nums: List[int]) -> str:
        arr = [str(num) for num in nums]

        res = []
        while arr:
            maxi = 0
            for i in range(1, len(arr)):
                if arr[i] + arr[maxi] > arr[maxi] + arr[i]:
                    maxi = i
            res.append(arr[maxi])
            arr.pop(maxi)

        result = "".join(res)
        return result if result[0] != '0' else '0'

Solution = SolutionV1
