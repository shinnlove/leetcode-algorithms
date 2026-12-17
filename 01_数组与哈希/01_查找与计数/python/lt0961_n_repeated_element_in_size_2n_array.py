# LeetCode 961 · 在长度 2N 的数组中找出重复 N 次的元素 / N-Repeated Element in Size 2N Array · Easy
# 配套笔记  ../LT_0961_数组与哈希_在长度_2N_的数组中找出重复_N_次的元素.md
# 哈希表：长度为 2n 的数组中恰有一个元素出现 n 次，其余各一次。第一次碰到已见过的值即为答案，用集合记录即可。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #866
# https://leetcode.cn/problems/n-repeated-element-in-size-2n-array/
# 哈希表、数学、哈希集合（暴力）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0961.N-Repeated%20Element%20in%20Size%202N%20Array/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/116/a/961.md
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

# 解法 1 · 哈希表
# 长度为 $2n$ 的数组中恰有一个元素出现 $n$ 次，其余各一次。第一次碰到已见过的值即为答案，用集合记录即可。 由于数组 $nums$ 一共有 $2n$ 个元素，其中有 $n + 1$ 个不同的元素，且有一个元素重复了 $n$ 次，说明数组中的其余 $n$ 个元素都是不同的。 因此，我们只需要遍历数组 $nums$，用哈希表 $s$ 记录遍历过的元素。当遍历到某个元素 $x$ 时，如果 $x$ 在哈希表 $s$ 中已经存在，说明 $x$ 是重复的元素，直接返回 $x$ 即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0961.N-Repeated%20Element%20in%20Size%202N%20Array/README.md
class SolutionV1:
    def repeatedNTimes(self, nums: list[int]) -> int:
        s = set()
        for x in nums:
            if x in s:
                return x
            # 样例 1 中的一步  x=1, s=set() → s={1}。
            s.add(x)

# 解法 2 · 数学
# 哈希需要线性空间。出现 $n$ 次的元素在环形意义下间隔至多为 $2$，故从下标 $2$ 起与前两项比较即可；若都不同，答案必为 $nums[0]$。 根据题目描述，数组 $nums$ 中有一半的元素都是相同的，如果我们将数组视为环形排列，那么两个相同元素之间的最多间隔 $1$ 个其他元素。 因此，我们从下标 $2$ 开始遍历数组 $nums$，对于每个下标 $i$，我们比较 $nums[i]$ 与 $nums[i - 1]$ 和 $nums[i - 2]$ 的值，如果相等则返回该值。 如果没有在上述过程中找到重复的元素，那么重复的元素一定是 $nums[0]$，我们直接返回 $nums[0]$ 即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0961.N-Repeated%20Element%20in%20Size%202N%20Array/README.md
class SolutionV2:
    def repeatedNTimes(self, nums: list[int]) -> int:
        for i in range(2, len(nums)):
            if nums[i] == nums[i - 1] or nums[i] == nums[i - 2]:
                return nums[i]
        return nums[0]

# 解法 3 · 哈希集合（暴力）
# 遍历 $nums$，同时用一个哈希集合记录遍历过的数。 如果遍历到相同数字（哈希集合中有），由于题目保证只有一个数字是重复的，返回这个数。
# 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/116/a/961.md
class SolutionV3:
    def repeatedNTimes(self, nums: List[int]) -> int:
        seen = set()
        for x in nums:
            if x in seen:
                return x
            seen.add(x)

Solution = SolutionV1
