# LeetCode 857 · 雇佣 K 名工人的最低成本 / Minimum Cost to Hire K Workers · Hard
# 09_堆与TopK / 04_堆辅助贪心 · 全局 #882
# https://leetcode.cn/problems/minimum-cost-to-hire-k-workers/
# 贪心 + 优先队列（大根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md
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

# 解法 1 · 贪心 + 优先队列（大根堆）
# 工资须按同一比率发放且每人不少于期望，选 $k$ 人使总工资最小。比率由团中 $wage/quality$ 的最大值决定。 $n≤ 10^4$，枚举子集不可行。 按比率升序加入工人，当前比率已能覆盖团内所有人；用大根堆丢掉质量最大者，保持团大小为 $k$。每次恰好 $k$ 人时用「当前比率 $×$ 质量之和」更新答案。 我们假设选取了某一个工资组，总工作质量为 $tot$，总支付金额为 `c`。每个工人的工作质量为 $q_i$，工资为 $w_i$。那么，对于此工资组的每个工人，均满足 $c× \frac{q_i}{tot} ≥ w_i$。即 $c≥ tot× \frac{w_i}{q_i}$。 在总工作质量 $tot$ 固定的情况下，支付的金额取决于权重 $\frac{w_i}{q_i}$ 的最大值。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是工人数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0857.Minimum%20Cost%20to%20Hire%20K%20Workers/README.md
class SolutionV1:
    def mincostToHireWorkers(
        self, quality: list[int], wage: list[int], k: int
    ) -> float:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        t = sorted(zip(quality, wage), key=lambda x: x[1] / x[0])
        ans, tot = inf, 0
        h = []
        for q, w in t:
            tot += q
            heappush(h, -q)
            if len(h) == k:
                ans = min(ans, w / q * tot)
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                tot += heappop(h)
        return ans

Solution = SolutionV1
