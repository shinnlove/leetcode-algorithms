# LeetCode 2006 · 差的绝对值为 K 的数对数目 / Count Number of Pairs With Absolute Difference K · Easy
# 配套笔记  ../LT_2006_数组与哈希_差的绝对值为_K_的数对数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1],1] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1340
# https://leetcode.cn/problems/count-number-of-pairs-with-absolute-difference-k/
# 暴力枚举、哈希表或数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2006.Count%20Number%20of%20Pairs%20With%20Absolute%20Difference%20K/README.md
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

# 解法 1 · 暴力枚举
# $n ≤ 200$，枚举全部 $i<j$ 并判断绝对值是否为 $k$，次数约 $2 × 10^4$，约束允许。值域与 $k$ 都很小，这一方法不依赖额外结构。 双重循环直接对应题目定义，实现与正确性都直观。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2006.Count%20Number%20of%20Pairs%20With%20Absolute%20Difference%20K/README.md
class SolutionV1:
    def countKDifference(self, nums: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  nums=[1,2,2,1] → n=4。
        n = len(nums)
        return sum(
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            abs(nums[i] - nums[j]) == k for i in range(n) for j in range(i + 1, n)
        )

# 解法 2 · 哈希表或数组
# 方法一对每个数对都扫描一次，虽能通过，但仍是平方。注意到只需统计差值恰为 $k$ 的个数，对当前 $x$，此前出现的 $x-k$ 与 $x+k$ 均可配对。 为此边遍历边用计数器累加，再写入 $x$，避免重复计数且只需线性时间。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2006.Count%20Number%20of%20Pairs%20With%20Absolute%20Difference%20K/README.md
class SolutionV2:
    def countKDifference(self, nums: list[int], k: int) -> int:
        ans = 0
        cnt = Counter()
        for num in nums:
            ans += cnt[num - k] + cnt[num + k]
            # cnt 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[num] += 1
        return ans

Solution = SolutionV1
