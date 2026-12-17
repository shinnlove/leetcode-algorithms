# LeetCode 1090 · 受标签影响的最大值 / Largest Values From Labels · Medium
# 配套笔记  ../LT_1090_数组与哈希_受标签影响的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1],[1,1,2,2,3],3,1] → 9
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1787
# https://leetcode.cn/problems/largest-values-from-labels/
# 贪心 + 排序 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1090.Largest%20Values%20From%20Labels/README.md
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

# 解法 1 · 贪心 + 排序 + 哈希表
# 子集大小不超过 $numWanted$，同一标签至多 $useLimit$ 次，要值和最大。应优先取数值大的项，并用计数卡住标签配额。 $n≤ 2× 10^4$，排序后线性挑选即可。 把 $(value,label)$ 按值降序，扫描时若该标签未达上限则选入，直到选满 $numWanted$。 哈希表 $cnt$ 记录各标签已用次数。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是集合中的元素个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1090.Largest%20Values%20From%20Labels/README.md
class SolutionV1:
    def largestValsFromLabels(
        self, values: list[int], labels: list[int], numWanted: int, useLimit: int
    ) -> int:
        ans = num = 0
        cnt = Counter()
        for v, l in sorted(zip(values, labels), reverse=True):
            if cnt[l] < useLimit:
                # 1. cnt 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[l] += 1
                num += 1
                # 2. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += v
                if num == numWanted:
                    break
        return ans

Solution = SolutionV1



# 解法 2 · 排序、哈希计数
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/largest-values-from-labels.cpp
# Time:  O(nlogn)
# Space: O(n)

import collections


class SolutionV2(object):
    def largestValsFromLabels(self, values, labels, num_wanted, use_limit):
        """
        :type values: List[int]
        :type labels: List[int]
        :type num_wanted: int
        :type use_limit: int
        :rtype: int
        """
        counts = collections.defaultdict(int)
        val_labs = list(zip(values,labels))
        val_labs.sort(reverse=True)
        result = 0
        for val, lab in val_labs:
            if counts[lab] >= use_limit:
                continue
            result += val
            # counts 以 lab 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            counts[lab] += 1
            num_wanted -= 1
            if num_wanted == 0:
                break
        return result
