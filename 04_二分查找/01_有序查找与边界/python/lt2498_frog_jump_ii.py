# LeetCode 2498 · 青蛙过河 II / Frog Jump II · Medium
# 配套笔记  ../LT_2498_二分查找_青蛙过河_II.md
# 手算样例 1（参数列表 → 参考结果）  [[0,2,5,6,7]] → 5
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1136
# https://leetcode.cn/problems/frog-jump-ii/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2498.Frog%20Jump%20II/README.md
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

# 解法 1 · 脑筋急转弯
# 去程与回程必须访问所有石块且方向各一次，最小化最大跳距。 $n ≤ 10^5$，最优是间隔跳：去程走偶数下标，回程走奇数（或反之），最大跨度即相邻隔一块的距离，还要计入第一步 $stones[1]-stones[0]$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 stones 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2498.Frog%20Jump%20II/README.md
class SolutionV1:
    def maxJump(self, stones: list[int]) -> int:
        # 1. 样例 1 中的一步  stones[1]=2, stones[0]=0 → ans=2。
        ans = stones[1] - stones[0]
        for i in range(2, len(stones)):
            # 2. ans 是滚动维护的历史最大值。新候选 stones[i] - stones[i - 2] 不能改进时保留原值。
            ans = max(ans, stones[i] - stones[i - 2])
        return ans

Solution = SolutionV1
