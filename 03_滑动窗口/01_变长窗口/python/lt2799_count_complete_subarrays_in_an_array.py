# LeetCode 2799 · 统计完全子数组的数目 / Count Complete Subarrays in an Array · Medium
# 配套笔记  ../LT_2799_滑动窗口_统计完全子数组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,1,2,2]] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #612
# https://leetcode.cn/problems/count-complete-subarrays-in-an-array/
# 哈希表 + 枚举、哈希表 + 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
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

# 解法 1 · 哈希表 + 枚举
# 完全子数组须包含原数组的全部不同元素。枚举左右端点后对每个窗口建集合，在 $n≤ 1000$ 下可以接受。 先求出全局种类数 $cnt$，再枚举左端、向右扩张集合，一旦种类数达到 $cnt$ 就计入一个完全子数组。 我们先用哈希表统计数组中不同元素的数目，记为 $cnt$。 接下来，我们枚举子数组的左端点下标 $i$，并维护一个集合 $s$，用于存储子数组中的元素。每次向右移动右端点下标 $j$ 时，我们将 $nums[j]$ 加入集合 $s$ 中，并判断集合 $s$ 的大小是否等于 $cnt$。如果等于 $cnt$，则说明当前子数组是完全子数组，我们将答案增加 $1$。 枚举结束后，返回答案即可。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
class SolutionV1:
    def countCompleteSubarrays(self, nums: list[int]) -> int:
        cnt = len(set(nums))
        ans, n = 0, len(nums)
        for i in range(n):
            s = set()
            for x in nums[i:]:
                # 1. 样例 1 中的一步  x=1, s=set() → s={1}。
                s.add(x)
                if len(s) == cnt:
                    # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
        return ans

# 解法 2 · 哈希表 + 双指针
# 方法一对每个左端重建集合，重复统计同一窗口。种类数随右端单调不减：右端纳入新元素后，一旦窗口已完全，以该右端为结尾、左端不超过当前 $i$ 的子数组都完全，个数为 $n-j$；再右移左端并维护计数。 与方法一类似，我们可以使用哈希表统计数组中不同元素的数目，记为 $cnt$。 接下来，我们使用双指针维护一个滑动窗口，滑动窗口的右端点下标为 $j$，左端点下标为 $i$。 每次固定左端点下标 $i$，然后向右移动右端点下标 $j$，当滑动窗口中的元素种类数等于 $cnt$ 时，这意味着从左端点下标 $i$ 到右端点下标 $j$ 以及右侧的所有子数组都是完全子数组，我们将答案增加 $n - j$，其中 $n$ 是数组的长度。然后我们将左端点下标 $i$ 右移一位，继续上述过程。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
class SolutionV2:
    def countCompleteSubarrays(self, nums: list[int]) -> int:
        cnt = len(set(nums))
        d = Counter()
        ans, n = 0, len(nums)
        i = 0
        for j, x in enumerate(nums):
            # 1. d 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            d[x] += 1
            while len(d) == cnt:
                # 2. 本轮对 ans 的贡献是 n - j。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += n - j
                d[nums[i]] -= 1
                if d[nums[i]] == 0:
                    d.pop(nums[i])
                i += 1
        return ans

Solution = SolutionV1
