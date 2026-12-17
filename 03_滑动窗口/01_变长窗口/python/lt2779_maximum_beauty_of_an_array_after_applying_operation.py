# LeetCode 2779 · 数组的最大美丽值 / Maximum Beauty of an Array After Applying Operation · Medium
# 配套笔记  ../LT_2779_滑动窗口_数组的最大美丽值.md
# 手算样例 1（参数列表 → 参考结果）  [[4,6,1,2],2] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #911
# https://leetcode.cn/problems/maximum-beauty-of-an-array-after-applying-operation/
# 差分数组、Regular Window
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2779.Maximum%20Beauty%20of%20an%20Array%20After%20Applying%20Operation/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2779.%20Maximum%20Beauty%20of%20an%20Array%20After%20Applying%20Operation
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

# 解法 1 · 差分数组
# 每个数可变成 $[x-k,x+k]$ 内任一整数，美丽值是能变成同一值的最多元素个数。枚举目标值再判断每个数能否覆盖，值域与 $n$ 都到 $10^5$ 时偏慢。 一个数能覆盖的目标区间是 $[x,x+2k]$（整体平移 $k$ 后）。差分数组在左端 $+1$、右端外 $-1$，前缀和的最大值即重叠最多的目标。 我们注意到，对于每一次操作，区间 $[nums[i]-k, nums[i]+k]$ 内的所有元素都会增加 $1$，因此我们可以使用差分数组来记录这些操作对美丽值的贡献。 题目中 $nums[i]-k$ 可能为负数，我们统一将所有元素加上 $k$，保证结果为非负数。因此，我们可以创建一个长度为 $max(nums) + k × 2 + 2$ 的差分数组 $d$。 接下来，遍历数组 $nums$，对于当前遍历到的元素 $x$，我们将 $d[x]$ 增加 $1$，将 $d[x+k×2+1]$ 减少 $1$。
# 时间复杂度 O(M + 2k + n)，空间复杂度 O(M + 2k)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2779.Maximum%20Beauty%20of%20an%20Array%20After%20Applying%20Operation/README.md
class SolutionV1:
    def maximumBeauty(self, nums: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  nums=[4,6,1,2], k=2 → m=12。
        m = max(nums) + k * 2 + 2
        d = [0] * m
        for x in nums:
            # 2. d 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            d[x] += 1
            d[x + k * 2 + 1] -= 1
        return max(accumulate(d))

# 解法 2 · Regular Window
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2779.%20Maximum%20Beauty%20of%20an%20Array%20After%20Applying%20Operation
class SolutionV2:
  def maximumBeauty(self, nums: list[int], k: int) -> int:
    # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    nums.sort()

    # l and r track the maximum window instead of the valid window.
    l = 0
    for r in range(len(nums)):
      if nums[r] - nums[l] > 2 * k:
        l += 1

    # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
    return r - l + 1

Solution = SolutionV1
