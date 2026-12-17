# LeetCode 3346 · 执行操作后元素的最高频率 I / Maximum Frequency of an Element After Performing Operations I · Medium
# 配套笔记  ../LT_3346_滑动窗口_执行操作后元素的最高频率_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,5],1,2] → 2
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #826
# https://leetcode.cn/problems/maximum-frequency-of-an-element-after-performing-operations-i/
# 差分、排序、哈希计数、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3346.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3346.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 差分
# 每个 $x$ 可变成 $[x-k,x+k]$ 内任一整数，至多改 $numOperations$ 次，使某个值频率最大。 $n ≤ 10^5$，不能枚举目标再扫数组。 目标 $y$ 能吸引所有区间覆盖 $y$ 的元素；其中已经等于 $y$ 的不必改。差分数组在 $x-k$ 加一、 $x+k+1$ 减一，并在 $x$ 处插 $0$ 以便统计原值。 按坐标排序做前缀和得覆盖数 $s$，频率为 $min(s,cnt[y]+numOperations)$，取最大。 根据题目描述，对于数组 $nums$ 中的每个元素 $x$，我们可以将其变为 $[x-k, x+k]$ 范围内的任意整数。我们希望通过对 $nums$ 中的若干元素进行操作，使得某个整数在数组中出现的次数最多。 题目可以转化为，将每个元素 $x$ 对应的区间 $[x-k, x+k]$ 的所有元素进行合并，找出合并后区间中包含最多原始元素的整数。这可以通过差分数组来实现。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3346.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I/README.md
class SolutionV1:
    def maxFrequency(self, nums: list[int], k: int, numOperations: int) -> int:
        cnt = defaultdict(int)
        d = defaultdict(int)
        for x in nums:
            # 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x] += 1
            d[x] += 0
            # 2. d 以 x - k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            d[x - k] += 1
            d[x + k + 1] -= 1
        ans = s = 0
        for x, t in sorted(d.items()):
            # 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
            s += t
            ans = max(ans, min(s, cnt[x] + numOperations))
        return ans

# 解法 2 · 排序、哈希计数、哈希集合
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3346.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I
from sortedcontainers import SortedDict


class SolutionV2:
  def maxFrequency(self, nums: list[int], k: int, numOperations: int) -> int:
    ans = 1
    adjustable = 0
    count = collections.Counter(nums)
    line = SortedDict()
    candidates = set()

    for num in nums:
      line[num - k] = line.get(num - k, 0) + 1
      line[num + k + 1] = line.get(num + k + 1, 0) - 1
      candidates.add(num)
      candidates.add(num - k)
      candidates.add(num + k + 1)

    for num in sorted(candidates):
      adjustable += line.get(num, 0)
      adjusted = adjustable - count[num]
      # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, count[num] + min(numOperations, adjusted))

    return ans

Solution = SolutionV1
