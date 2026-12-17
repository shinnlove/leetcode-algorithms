# LeetCode 754 · 到达终点数字 / Reach a Number · Medium
# 配套笔记  ../LT_0754_二分查找_到达终点数字.md
# 手算样例 1（参数列表 → 参考结果）  [2] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1401
# https://leetcode.cn/problems/reach-a-number/
# 数学分析
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0754.Reach%20a%20Number/README.md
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

# 解法 1 · 数学分析
# 第 $i$ 步必须走 $i$，方向自选，求到达 $target$ 的最少步数。目标可达 $10^9$，搜索步数序列不可行。 方向关于原点对称，可先取绝对值。连续向右走 $k$ 步到达三角数 $s$；若 $s-target$ 为偶数，把其中 $\frac{s-target}{2}$ 这一步反向即可，步数不变。 增大 $k$ 直到 $s≥ target$ 且差为偶数。 $k$ 为 $O(\sqrt{|target|})$。
# 时间复杂度 O(√{ ／ target ／ })，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0754.Reach%20a%20Number/README.md
class SolutionV1:
    def reachNumber(self, target: int) -> int:
        target = abs(target)
        s = k = 0
        while 1:
            if s >= target and (s - target) % 2 == 0:
                return k
            k += 1
            # 本轮对 s 的贡献是 k。手推时保留累加前后的两个值，检查是否多算了一次。
            s += k

Solution = SolutionV1
