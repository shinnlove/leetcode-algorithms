# LeetCode 1921 · 消灭怪物的最大数量 / Eliminate Maximum Number of Monsters · Medium
# 配套笔记  ../LT_1921_贪心_消灭怪物的最大数量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,4],[1,1,1]] → 3
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1437
# https://leetcode.cn/problems/eliminate-maximum-number-of-monsters/
# 排序 + 贪心、Min-堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1921.Eliminate%20Maximum%20Number%20of%20Monsters/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eliminate-maximum-number-of-monsters.md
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

# 解法 1 · 排序 + 贪心
# 武器每分钟只能消灭一只，若按到达时间任意穿插，需要比较的顺序很多。每只怪物的最晚击杀时刻由距离与速度唯一确定。 第 $i$ 分钟开始时已用掉 $i$ 次射击，因此应按最晚可击杀时间升序消灭：若排序后第 $i$ 只的时限小于 $i$，则无法再多杀。 $⌊(d-1)/s⌋$ 给出「到达前最后一分钟」，排序后扫描即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1921.Eliminate%20Maximum%20Number%20of%20Monsters/README.md
class SolutionV1:
    def eliminateMaximum(self, dist: list[int], speed: list[int]) -> int:
        times = sorted((d - 1) // s for d, s in zip(dist, speed))
        for i, t in enumerate(times):
            # 边界自测  令 t 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
            if t < i:
                return i
        return len(times)

# 解法 2 · Min-堆
# Instead of sorting all arrival times upfront, we can use a min-heap to extract the minimum arrival time on demand. This still achieves the same goal of processing monsters in order of how soon they reach the city. We pop from the heap one at a time and check if the monster arrives before the current minute.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eliminate-maximum-number-of-monsters.md
class SolutionV2:
    def eliminateMaximum(self, dist: List[int], speed: List[int]) -> int:
        minHeap = []
        for i in range(len(dist)):
            heapq.heappush(minHeap, dist[i] / speed[i])

        res = 0
        while minHeap:
            if res >= heapq.heappop(minHeap):
                return res
            # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            res += 1

        return res

Solution = SolutionV1
