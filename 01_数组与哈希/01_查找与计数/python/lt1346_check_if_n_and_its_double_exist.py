# LeetCode 1346 · 检查整数及其两倍数是否存在 / Check If N and Its Double Exist · Easy
# 配套笔记  ../LT_1346_数组与哈希_检查整数及其两倍数是否存在.md
# 手算样例 1（参数列表 → 参考结果）  [[10,2,5,3]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #510
# https://leetcode.cn/problems/check-if-n-and-its-double-exist/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1346.Check%20If%20N%20and%20Its%20Double%20Exist/README.md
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
# 是否存在 $i \neq j$ 使 $arr[i]=2\,arr[j]$。双重循环在 $n ≤ 500$ 可过，但一遍哈希即可：扫描时若 $2x$ 或（偶数时） $x/2$ 已出现则成功，否则把 $x$ 放入集合。集合只含左侧元素，自然保证下标不同。 我们定义一个哈希表 $s$，用于记录访问过的元素。 遍历数组 $arr$，对于每个元素 $x$，如果 $x$ 的两倍或者 $x$ 的一半在哈希表 $s$ 中，那么返回 `true`。否则将 $x$ 加入哈希表 $s$。 若遍历结束后没有找到满足条件的元素，返回 `false`。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1346.Check%20If%20N%20and%20Its%20Double%20Exist/README.md
class SolutionV1:
    def checkIfExist(self, arr: list[int]) -> bool:
        s = set()
        for x in arr:
            if x * 2 in s or (x % 2 == 0 and x // 2 in s):
                return True
            # 样例 1 中的一步  x=10, s=set() → s={10}。
            s.add(x)
        return False

Solution = SolutionV1
