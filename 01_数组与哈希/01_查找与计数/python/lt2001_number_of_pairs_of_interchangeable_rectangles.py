# LeetCode 2001 · 可互换矩形的组数 / Number of Pairs of Interchangeable Rectangles · Medium
# 配套笔记  ../LT_2001_数组与哈希_可互换矩形的组数.md
# 手算样例 1（参数列表 → 参考结果）  [[[4,8],[3,6],[10,20],[15,30]]] → 6
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1778
# https://leetcode.cn/problems/number-of-pairs-of-interchangeable-rectangles/
# 数学 + 哈希表、哈希表 (两次扫描)、哈希表 (单次扫描)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2001.Number%20of%20Pairs%20of%20Interchangeable%20Rectangles/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-pairs-of-interchangeable-rectangles.md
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

# 解法 1 · 数学 + 哈希表
# 可互换当且仅当宽高比相同。 $n ≤ 10^5$，两两比较比值会达到平方级，难以接受。 浮点除法存在精度误差，不能直接用 $w/h$ 作为键。将 $(w,h)$ 除以 $\gcd(w,h)$ 后，同一最简分数对应同一对整数。 为此用哈希表统计每个最简对出现次数；每读入一个矩形，先累加已有同比例个数，再写入计数，避免组合数的二次扫描。
# 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 和 M 分别是矩形的数量和矩形的最大边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2001.Number%20of%20Pairs%20of%20Interchangeable%20Rectangles/README.md
class SolutionV1:
    def interchangeableRectangles(self, rectangles: list[list[int]]) -> int:
        ans = 0
        cnt = Counter()
        for w, h in rectangles:
            # 1. 样例 1 中的一步  w=4, h=8 → g=4。
            g = gcd(w, h)
            w, h = w // g, h // g
            ans += cnt[(w, h)]
            # 2. cnt 以 (w, h) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[(w, h)] += 1
        return ans

# 解法 2 · 哈希表 (两次扫描)
# Instead of comparing every pair, we can group rectangles by their aspect ratio. Rectangles with the same ratio form a group, and any two rectangles in the same group are interchangeable. If a group has `c` rectangles, the number of pairs is `c * (c-1) / 2` (choosing 2 from `c`). We use a hash map to count how many rectangles share each ratio.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-pairs-of-interchangeable-rectangles.md
class SolutionV2:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        count = {}
        for w, h in rectangles:
            count[w / h] = 1 + count.get(w / h, 0)

        res = 0
        for c in count.values():
            # 边界自测  令 c 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if c > 1:
                res += (c * (c - 1)) // 2
        return res

# 解法 3 · 哈希表 (单次扫描)
# We can optimize the two-pass approach into a single pass. As we process each rectangle, we check how many rectangles with the same ratio we have seen before. Each previously seen rectangle with the same ratio forms a new interchangeable pair with the current rectangle. This way, we count pairs incrementally as we go.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-pairs-of-interchangeable-rectangles.md
class SolutionV3:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        count = {}
        res = 0
        for w, h in rectangles:
            res += count.get(w / h, 0)
            count[w / h] = 1 + count.get(w / h, 0)
        return res

Solution = SolutionV1
