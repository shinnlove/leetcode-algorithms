# LeetCode 3160 · 所有球里面不同颜色的数目 / Find the Number of Distinct Colors Among the Balls · Medium
# 配套笔记  ../LT_3160_数组与哈希_所有球里面不同颜色的数目.md
# 手算样例 1（参数列表 → 参考结果）  [4,[[1,4],[2,5],[1,3],[3,4]]] → [1,2,2,3]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1611
# https://leetcode.cn/problems/find-the-number-of-distinct-colors-among-the-balls/
# 双哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3160.Find%20the%20Number%20of%20Distinct%20Colors%20Among%20the%20Balls/README.md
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

# 解法 1 · 双哈希表
# 每次给一个球涂色，查询当前不同颜色数。 $limit$ 可达 $10^9$，不能开数组；若每次重扫全部球则过慢。 真正变化的只有被涂的那个球：新颜色计数加一，旧颜色计数减一并在归零时删除。不同颜色数即计数表大小。 用 $g$ 记球到颜色， $cnt$ 记颜色到个数。按询问更新后把 $len(cnt)$ 追加到答案。
# 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为数组 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3160.Find%20the%20Number%20of%20Distinct%20Colors%20Among%20the%20Balls/README.md
class SolutionV1:
    def queryResults(self, limit: int, queries: list[list[int]]) -> list[int]:
        g = {}
        cnt = Counter()
        ans = []
        for x, y in queries:
            # 1. cnt 以 y 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[y] += 1
            if x in g:
                # 2. cnt 以 g[x] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[g[x]] -= 1
                if cnt[g[x]] == 0:
                    cnt.pop(g[x])
            g[x] = y
            # 3. 样例 1 中的一步  cnt={4:1}, ans=[] → ans=[1]。
            ans.append(len(cnt))
        return ans

Solution = SolutionV1
