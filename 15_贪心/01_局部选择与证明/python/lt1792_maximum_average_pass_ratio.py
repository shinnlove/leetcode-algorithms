# LeetCode 1792 · 最大平均通过率 / Maximum Average Pass Ratio · Medium
# 配套笔记  ../LT_1792_贪心_最大平均通过率.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,5],[2,2]],2] → 0.78333
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #595
# https://leetcode.cn/problems/maximum-average-pass-ratio/
# 优先队列（增量大根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1792.Maximum%20Average%20Pass%20Ratio/README.md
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

# 解法 1 · 优先队列（增量大根堆）
# 每个额外通过生只能进一个班，班级平均通过率的总和（再除以班数）要最大。增量 $\frac{a+1}{b+1}-\frac{a}{b}$ 随人数增加而递减，应每次把人分给当前增量最大的班。 用增量的相反数作小根堆（或直接按增量建堆）。分配一名学生后更新该班人数并重新入堆，最后求各班通过率均值。 假设一个班级当前的通过率为 $\frac{a}{b}$，那么如果我们将一个聪明的学生安排到此班级，那么班级的通过率就会变为 $\frac{a+1}{b+1}$。我们可以发现，通过率的增量为 $\frac{a+1}{b+1} - \frac{a}{b}$。 我们维护一个大根堆，堆中存储的是每个班级的通过率增量。 进行 `extraStudents` 次操作，每次从堆顶取出一个班级，将这个班级的人数和通过人数都加 $1$，然后将这个班级的通过率增量重新计算并放回堆中。重复这个过程，直到将所有的学生都分配完毕。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为班级数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1792.Maximum%20Average%20Pass%20Ratio/README.md
class SolutionV1:
    def maxAverageRatio(self, classes: list[list[int]], extraStudents: int) -> float:
        h = [(a / b - (a + 1) / (b + 1), a, b) for a, b in classes]
        heapify(h)
        for _ in range(extraStudents):
            _, a, b = heappop(h)
            a, b = a + 1, b + 1
            # 样例 1 中的一步  a=3, b=4 → h=[(-0.06666667,3,5),(0.0,2,2),(-0.05,3,4)]。
            heappush(h, (a / b - (a + 1) / (b + 1), a, b))
        return sum(v[1] / v[2] for v in h) / len(classes)

Solution = SolutionV1



# 解法 2 · 堆
# 时间 C++/Java: O(／classes／ + ／extraStudents／ log ／classes／), Python: O((／classes／ + ／extraStudents／) log ／classes／)，空间 O(／classes／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1792.%20Maximum%20Average%20Pass%20Ratio
class SolutionV2:
  def maxAverageRatio(
      self,
      classes: list[list[int]],
      extraStudents: int,
  ) -> float:
    def extraPassRatio(pas: int, total: int) -> float:
      """Returns the extra pass ratio if a brilliant student joins."""
      return (pas + 1) / (total + 1) - pas / total

    maxHeap = [(-extraPassRatio(pas, total), pas, total)
               for pas, total in classes]
    heapq.heapify(maxHeap)

    for _ in range(extraStudents):
      _, pas, total = heapq.heappop(maxHeap)
      heapq.heappush(
          maxHeap, (-extraPassRatio(pas + 1, total + 1), pas + 1, total + 1))

    return sum(pas / total for _, pas, total in maxHeap) / len(maxHeap)
