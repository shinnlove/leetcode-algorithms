# LeetCode 1207 · 独一无二的出现次数 / Unique Number of Occurrences · Easy
# 配套笔记  ../LT_1207_数组与哈希_独一无二的出现次数.md
# 再对出现次数做一次去重。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1,1,3]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #181
# https://leetcode.cn/problems/unique-number-of-occurrences/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1207.Unique%20Number%20of%20Occurrences/README.md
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
# $n ≤ 1000$，统计每个值的出现次数后检查这些次数是否互不相同即可。哈希表一次遍历得到频次，再将频次放入集合：集合大小等于不同数值的个数，当且仅当每个频次只出现一次。 我们用哈希表 $cnt$ 统计数组 $arr$ 中每个数的出现次数，然后用哈希表 $vis$ 统计出现次数的种类，最后判断 $cnt$ 和 $vis$ 的大小是否相等即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1207.Unique%20Number%20of%20Occurrences/README.md
class SolutionV1:
    def uniqueOccurrences(self, arr: list[int]) -> bool:
        # 样例 1 中的一步  arr=[1,2,2,1,1,3] → cnt={1:3,2:2,3:1}。
        cnt = Counter(arr)
        return len(set(cnt.values())) == len(cnt)

Solution = SolutionV1
