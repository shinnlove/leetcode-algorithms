# LeetCode 274 · H 指数 / H-Index · Medium
# 配套笔记  ../LT_0274_排序与分治_H_指数.md
# 排序或桶计数后找满足数量阈值的 H 指数。
# 手算样例 1（参数列表 → 参考结果）  [[3,0,6,1,5]] → 3
# 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
# 21_排序与分治 / 01_排序实现与比较器 · 全局 #197
# https://leetcode.cn/problems/h-index/
# 排序、计数 + 求和、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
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

# 解法 1 · 排序
# $h$ 指数是最大的 $h$ 使得至少 $h$ 篇论文引用不少于 $h$。降序排序后， $citations[h-1]≥ h$ 即满足，从大到小找第一个即可。 我们可以先对数组 $citations$ 按照元素值从大到小进行排序。然后我们从大到小枚举 $h$ 值，如果某个 $h$ 值满足 $citations[h-1] ≥ h$，则说明有至少 $h$ 篇论文分别被引用了至少 $h$ 次，直接返回 $h$ 即可。如果没有找到这样的 $h$ 值，说明所有的论文都没有被引用，返回 $0$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 citations 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
class SolutionV1:
    def hIndex(self, citations: list[int]) -> int:
        # 样例 1 中的一步  citations=[3,0,6,1,5] → citations=[6,5,3,1,0]。
        citations.sort(reverse=True)
        for h in range(len(citations), 0, -1):
            if citations[h - 1] >= h:
                return h
        return 0

# 解法 2 · 计数 + 求和
# 排序为 $O(n log n)$。 $h$ 不超过 $n$，可把引用次数封顶为 $n$ 后计数，从大到小累加篇数，第一次 $s≥ h$ 即答案。 我们可以使用一个长度为 $n+1$ 的数组 $cnt$，其中 $cnt[i]$ 表示引用次数为 $i$ 的论文的篇数。我们遍历数组 `citations`，将引用次数大于 $n$ 的论文都当作引用次数为 $n$ 的论文，然后将每篇论文的引用次数作为下标，将 $cnt$ 中对应的元素值加 $1$。这样我们就统计出了每个引用次数对应的论文篇数。 接下来，我们从大到小枚举 $h$ 值，将 $cnt$ 中下标为 $h$ 的元素值加到变量 $s$ 中，其中 $s$ 表示引用次数大于等于 $h$ 的论文篇数。如果 $s ≥ h$，说明至少有 $h$ 篇论文分别被引用了至少 $h$ 次，直接返回 $h$ 即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 citations 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
class SolutionV2:
    def hIndex(self, citations: list[int]) -> int:
        n = len(citations)
        cnt = [0] * (n + 1)
        for x in citations:
            # 1. cnt 以 min(x, n) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[min(x, n)] += 1
        s = 0
        for h in range(n, -1, -1):
            # 2. 本轮对 s 的贡献是 cnt[h]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += cnt[h]
            if s >= h:
                return h

# 解法 3 · 二分查找
# “至少 $h$ 篇引用 $≥ h$”对 $h$ 单调，可二分最大可行 $h$。每次统计 $≥ mid$ 的篇数以决定收缩哪一侧。 我们注意到，如果存在一个 $h$ 值满足至少有 $h$ 篇论文至少被引用 $h$ 次，那么对于任意一个 $h' \lt h$，都有至少 $h'$ 篇论文至少被引用 $h'$ 次。因此我们可以使用二分查找的方法，找到最大的 $h$ 值，使得至少有 $h$ 篇论文至少被引用 $h$ 次。 我们定义二分查找的左边界 $l=0$，右边界 $r=n$。每次我们取 $mid = ⌊ \frac{l + r + 1}{2} ⌋$，其中 $⌊ x ⌋$ 表示对 $x$ 向下取整。然后我们统计数组 `citations` 中大于等于 $mid$ 的元素的个数，记为 $s$。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
class SolutionV3:
    def hIndex(self, citations: list[int]) -> int:
        l, r = 0, len(citations)
        # 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while l < r:
            mid = (l + r + 1) >> 1
            if sum(x >= mid for x in citations) >= mid:
                l = mid
            else:
                r = mid - 1
        return l

Solution = SolutionV1
