# LeetCode 2483 · 商店的最少代价 / Minimum Penalty for a Shop · Medium
# 配套笔记  ../LT_2483_前后缀与差分_商店的最少代价.md
# 手算样例 1（参数列表 → 参考结果）  ["YYNY"] → 2
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #999
# https://leetcode.cn/problems/minimum-penalty-for-a-shop/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2483.Minimum%20Penalty%20for%20a%20Shop/README.md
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

# 解法 1 · 枚举
# 第 $j$ 小时关门的罚分为：此前每个 `N` 一次、此后每个 `Y` 一次。 $n ≤ 10^5$，从「零点即关」的罚分（全部 `Y`）出发，每向后推一小时：该小时是 `N` 则开门罚 $+1$，是 `Y` 则少一次关门罚。取罚分最小的最早 $j$。 如果商店在第 $0$ 小时关门，那么代价为 $customers$ 中字符 `'Y'` 的数量，我们初始化答案变量 $ans$ 为 $0$，代价变量 $cost$ 为 $customers$ 中字符 `'Y'` 的数量。 接下来，我们枚举商店在第 $j$ 小时关门（ $1 ≤ j ≤ n$）。如果 $customers[j - 1]$ 为 `'N'`，说明在开门期间没有顾客到达，代价增加 $1$；否则说明在关门期间有顾客到达，代价减少 $1$。如果当前代价 $cost$ 小于最小代价 $mn$，我们将答案变量 $ans$ 更新为 $j$，并将最小代价 $mn$ 更新为当前代价 $cost$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 customers 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2483.Minimum%20Penalty%20for%20a%20Shop/README.md
class SolutionV1:
    def bestClosingTime(self, customers: str) -> int:
        ans = 0
        mn = cost = customers.count("Y")
        for j, c in enumerate(customers, 1):
            cost += 1 if c == "N" else -1
            # 边界自测  令 cost 恰好等于 mn，不会进入这一分支。若改变比较符号，最小反例是什么？
            if cost < mn:
                ans, mn = j, cost
        return ans

Solution = SolutionV1



# 解法 2 · Prefix & 后缀
# Instead of recounting 'N' and 'Y' characters for each closing hour, we precompute prefix counts of 'N' and suffix counts of 'Y'. The prefix array tells us how many 'N' characters appear before each position, and the suffix array tells us how many 'Y' characters appear from each position onward. The penalty at any closing hour is simply the sum of these two precomputed values.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-penalty-for-a-shop.md
class SolutionV2:
    def bestClosingTime(self, customers: str) -> int:
        n = len(customers)
        cnt = 0

        prefixN = []
        for c in customers:
            prefixN.append(cnt)
            if c == 'N':
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
        prefixN.append(cnt)

        suffixY = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            suffixY[i] = suffixY[i + 1]
            if customers[i] == 'Y':
                # 2. suffixY 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                suffixY[i] += 1

        res = n
        minPenalty = n
        for i in range(n + 1):
            penalty = prefixN[i] + suffixY[i]
            if penalty < minPenalty:
                minPenalty = penalty
                res = i

        return res
