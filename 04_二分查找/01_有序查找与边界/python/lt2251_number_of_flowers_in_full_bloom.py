# LeetCode 2251 · 花期内花的数目 / Number of Flowers in Full Bloom · Hard
# 配套笔记  ../LT_2251_二分查找_花期内花的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,6],[3,7],[9,12],[4,13]],[2,3,7,11]] → [1,2,2,2]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1845
# https://leetcode.cn/problems/number-of-flowers-in-full-bloom/
# 排序 + 二分查找、差分 + 排序 + 离线查询、Two Min-Heaps
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-flowers-in-full-bloom.md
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

# 解法 1 · 排序 + 二分查找
# 每位访客到达时，统计仍在花期的花数。花与人均为 $5× 10^4$，时间戳达 $10^9$，不能按天模拟。一朵花在 $t$ 开放当且仅当 $start ≤ t ≤ end$，即「已开放数减去已凋谢数」。 把所有 $start$、 $end$ 分别排序。对到达时刻 $p$，用 $bisect\_right$ 数出已开放的花，用 $bisect\_left$ 数出结束时间小于 $p$ 的花，二者之差即答案。
# 时间复杂度 O((m + n) log n)，空间复杂度 O(n)。其中 n 和 m 分别是数组 flowers 和 people 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
class SolutionV1:
    def fullBloomFlowers(
        self, flowers: list[list[int]], people: list[int]
    ) -> list[int]:
        start, end = sorted(a for a, _ in flowers), sorted(b for _, b in flowers)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return [bisect_right(start, p) - bisect_left(end, p) for p in people]

# 解法 2 · 差分 + 排序 + 离线查询
# 方法一对每个询问独立二分。也可以把花期差分离线处理：在 $start$ 加一、在 $end+1$ 减一，按时间排序后与按到达时间排序的询问一起扫描。 指针扫过不超过当前 $t$ 的差分点并累加，即可得到该时刻的开放数。时间同阶，少了对每次询问的两次二分。
# 时间复杂度 O(m log m + n log n)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 flowers 和 people 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
class SolutionV2:
    def fullBloomFlowers(
        self, flowers: list[list[int]], people: list[int]
    ) -> list[int]:
        d = defaultdict(int)
        for st, ed in flowers:
            d[st] += 1
            d[ed + 1] -= 1
        ts = sorted(d)
        s = i = 0
        m = len(people)
        ans = [0] * m
        for t, j in sorted(zip(people, range(m))):
            while i < len(ts) and ts[i] <= t:
                # 本轮对 s 的贡献是 d[ts[i]]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += d[ts[i]]
                i += 1
            ans[j] = s
        return ans

# 解法 3 · Two Min-Heaps
# Instead of checking every flower for every person, we can process people in sorted order of their arrival times. By using two min-heaps (one for start times, one for end times), we can efficiently track how many flowers have started blooming and how many have finished. The difference gives us the count of flowers currently in bloom.
# 时间: O(m log m + n log n) 空间: O(m + n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-flowers-in-full-bloom.md
class SolutionV3:
    def fullBloomFlowers(self, flowers: List[List[int]], people: List[int]) -> List[int]:
        people = sorted((p, i) for i, p in enumerate(people))
        res = [0] * len(people)
        count = 0

        start = [f[0] for f in flowers]
        end = [f[1] for f in flowers]

        heapq.heapify(start)
        heapq.heapify(end)

        for p, i in people:
            while start and start[0] <= p:
                heapq.heappop(start)
                # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                count += 1
            while end and end[0] < p:
                heapq.heappop(end)
                count -= 1
            res[i] = count

        return res

Solution = SolutionV1
