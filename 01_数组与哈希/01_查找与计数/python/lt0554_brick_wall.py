# LeetCode 554 · 砖墙 / Brick Wall · Medium
# 配套笔记  ../LT_0554_数组与哈希_砖墙.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,2,1],[3,1,2],[1,3,2],[2,4],[3,1,2],[1,3,1,1]]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #800
# https://leetcode.cn/problems/brick-wall/
# 哈希表 + 前缀和、枚举所有候选、哈希计数、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0554.Brick%20Wall/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brick-wall.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/554.%20Brick%20Wall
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

# 解法 1 · 哈希表 + 前缀和
# 穿过整面墙，不穿过砖的内部时，穿过的砖数 = 行数 $-$ 该缝对齐的行数。枚举每条竖直缝再数行，会重复计算。 对各行（不含最后一块砖）做前缀和，哈希统计每个缝位置出现的次数。出现最多的缝穿过的砖最少，答案为行数减该次数。墙边缘不计入，否则穿过 $0$ 块砖，题目不允许。缝的位置是若干砖宽之和，宽度可达 $2^{31}-1$，前缀和会超过 $2^{31}-1$。Java 与 C++ 用 64 位整数累加；32 位求和会把相差 $2^{32}$ 的两条缝记成同一个键。 我们可以用一个哈希表 $cnt$ 记录每一行除了最后一个砖块以外的前缀和，其中键为前缀和的值，值为该前缀和出现的次数。 遍历每一行，对于当前行的每一个砖块，我们将其加到当前的前缀和上，然后更新 $cnt$。 最后我们遍历 $cnt$，找出出现次数最多的前缀和，这就是穿过的砖块数量最少的情况。最后答案即为砖墙的行数减去穿过的砖块数量。
# 时间复杂度 O(mn)，空间复杂度 O(n)。其中 m 和 n 分别是砖墙的行数和砖墙的砖块数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0554.Brick%20Wall/README.md
class SolutionV1:
    def leastBricks(self, wall: list[list[int]]) -> int:
        cnt = Counter()
        for row in wall:
            s = 0
            for x in row[:-1]:
                # 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                s += x
                cnt[s] += 1
        return len(wall) - max(cnt.values(), default=0)

# 解法 2 · 枚举所有候选
# The goal is to draw a vertical line through the wall that crosses the fewest bricks. A line crosses a brick only if it doesn't pass through a gap between bricks. So we need to find the vertical position where the most gaps align across all rows. The brute force approach is straightforward: for every possible vertical position (from 1 to wall width minus 1), count how many rows do NOT have a gap at that position. The positio…
# 时间: O(m * n * g) 空间: O(n * g)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brick-wall.md
class SolutionV2:
    def leastBricks(self, wall: List[List[int]]) -> int:
        n = len(wall)
        m = 0
        for brick in wall[0]:
            m += brick

        gaps = [[] for _ in range(n)]
        for i in range(n):
            gap = 0
            for brick in wall[i]:
                gap += brick
                gaps[i].append(gap)

        res = n
        for line in range(1, m):
            cuts = 0
            for i in range(n):
                if line not in gaps[i]:
                    cuts += 1

            # res 是滚动维护的历史最小值。新候选 cuts 不能改进时保留原值。
            res = min(res, cuts)
        return res

# 解法 3 · 哈希计数、前缀和
# 时间 O(n), 其中 n = ／\text{bricks}／，空间
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/554.%20Brick%20Wall
class SolutionV3:
  def leastBricks(self, wall: list[list[int]]) -> int:
    maxFreq = 0
    count = collections.defaultdict(int)

    for row in wall:
      prefix = 0
      for i in range(len(row) - 1):
        prefix += row[i]
        # count 以 prefix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[prefix] += 1
        maxFreq = max(maxFreq, count[prefix])

    return len(wall) - maxFreq

Solution = SolutionV1
