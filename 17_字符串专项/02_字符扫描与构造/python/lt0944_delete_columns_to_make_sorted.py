# LeetCode 944 · 删列造序 / Delete Columns to Make Sorted · Easy
# 配套笔记  ../LT_0944_字符串专项_删列造序.md
# 手算样例 1（参数列表 → 参考结果）  [["cba","daf","ghi"]] → 1
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #837
# https://leetcode.cn/problems/delete-columns-to-make-sorted/
# 逐列比较、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0944.Delete%20Columns%20to%20Make%20Sorted/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/111/b/944.md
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

# 解法 1 · 逐列比较
# 删除最少列使每一列从上到下非降。列之间独立，一列只要存在相邻逆序就必须删。逐列比较相邻行，发现逆序即计数并处理下一列。
# 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为字符串数组 strs 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0944.Delete%20Columns%20to%20Make%20Sorted/README.md
class SolutionV1:
    def minDeletionSize(self, strs: list[str]) -> int:
        m, n = len(strs[0]), len(strs)
        ans = 0
        for j in range(m):
            for i in range(1, n):
                if strs[i][j] < strs[i - 1][j]:
                    # 样例 1 中的一步  ans=0 → ans=1。
                    ans += 1
                    break
        return ans

# 解法 2 · 排序
# 时间复杂度：O(nm)，其中 n 是 strs 的长度，m 是 strs[i] 的长度。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/111/b/944.md
class SolutionV2:
    def minDeletionSize(self, strs: List[str]) -> int:
        ans = 0
        for col in zip(*strs):
            if list(col) != sorted(col):
                ans += 1
        return ans

Solution = SolutionV1
