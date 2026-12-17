# LeetCode 2125 · 银行中的激光束数量 / Number of Laser Beams in a Bank · Medium
# 配套笔记  ../LT_2125_矩阵与模拟_银行中的激光束数量.md
# 手算样例 1（参数列表 → 参考结果）  [["011001","000000","010100","001000"]] → 8
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1415
# https://leetcode.cn/problems/number-of-laser-beams-in-a-bank/
# 逐行统计
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2125.Number%20of%20Laser%20Beams%20in%20a%20Bank/README.md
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

# 解法 1 · 逐行统计
# 激光只存在于两行安全设备之间，且中间行不能再有设备。若枚举行对再检查中间是否全空，行数为 $m$ 时可达 $O(m^2)$ 的行对，再乘上扫行的代价。 相邻两个「非空行」之间的光束数恰为两行设备数之积，中间的空行可以跳过。因此只需按行统计 `1` 的个数，记住上一非空行的计数。 扫过每一行，若当前计数 $cur>0$，则累加 $pre×cur$ 并更新 $pre$。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2125.Number%20of%20Laser%20Beams%20in%20a%20Bank/README.md
class SolutionV1:
    def numberOfBeams(self, bank: list[str]) -> int:
        ans = pre = 0
        for row in bank:
            if (cur := row.count("1")) > 0:
                # 样例 1 中的一步  ans=0, pre=0, cur=3 → ans=0。
                ans += pre * cur
                pre = cur
        return ans

Solution = SolutionV1
