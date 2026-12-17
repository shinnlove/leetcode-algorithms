# LeetCode 1833 · 雪糕的最大数量 / Maximum Ice Cream Bars · Medium
# 配套笔记  ../LT_1833_贪心_雪糕的最大数量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,4,1],7] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1345
# https://leetcode.cn/problems/maximum-ice-cream-bars/
# 贪心 + 排序、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1833.Maximum%20Ice%20Cream%20Bars/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/237/b/1833.md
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

# 解法 1 · 贪心 + 排序
# 预算固定，买尽可能多支雪糕，顺序不限。若优先买贵的，数量一定不会更多。 按价格升序购买，直到下一支超过剩余硬币。排序后一次扫描即得最大支数。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 costs 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1833.Maximum%20Ice%20Cream%20Bars/README.md
class SolutionV1:
    def maxIceCream(self, costs: list[int], coins: int) -> int:
        # 1. 先确定 costs 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        costs.sort()
        for i, c in enumerate(costs):
            if coins < c:
                return i
            # 2. 样例 1 中的一步  coins=7, c=1 → coins=6。
            coins -= c
        return len(costs)

# 解法 2 · 逐项维护状态
# - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $costs$ 的长度。 - 空间复杂度：$O(1)$。忽略排序的栈开销。
# 时间复杂度：O(n + U)，其中 n 是 costs 的长度，U=max(costs)。 空间复杂度：O(U)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/237/b/1833.md
class SolutionV2:
    def maxIceCream(self, costs: List[int], coins: int) -> int:
        mx = max(costs)
        cnt = [0] * (mx + 1)
        for cost in costs:
            # 1. cnt 以 cost 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[cost] += 1

        # 按照价格从低到高买
        ans = 0
        for cost in range(1, mx + 1):
            if coins < cost:  # 钱不够
                break
            num = min(cnt[cost], coins // cost)
            coins -= cost * num  # 买 num 根雪糕
            # 2. 本轮对 ans 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += num
        return ans

Solution = SolutionV1
