# LeetCode 930 · 和相同的二元子数组 / Binary Subarrays With Sum · Medium
# 配套笔记  ../LT_0930_滑动窗口_和相同的二元子数组.md
# 二元数组可用窗口计数，也可前缀频次。
# 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1],2] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #394
# https://leetcode.cn/problems/binary-subarrays-with-sum/
# 数组或哈希表 + 前缀和、双指针、前缀和 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0930.Binary%20Subarrays%20With%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-subarrays-with-sum.md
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

# 解法 1 · 数组或哈希表 + 前缀和
# 求元素为 $0/1$ 的数组中和为 $goal$ 的子数组个数。 $n$ 较大，不能枚举区间。前缀和 $s$ 出现时，左端满足 $s-goal$ 的前缀个数即为以当前为右端的答案。用计数表维护前缀出现次数，初始 $cnt[0]=1$。 我们可以用数组或哈希表 $cnt$ 记录每个前缀和出现的次数，其中 $cnt[i]$ 表示前缀和为 $i$ 的子数组个数。初始时 $cnt[0] = 1$。 接下来我们遍历数组 `nums`，用变量 $s$ 维护当前的前缀和，对于每个 $s$，我们可以计算出 $s - goal$ 出现的次数，即为以当前位置结尾的满足条件的子数组个数，累加到答案中。然后我们将 $s$ 的计数值加 $1$。 最终的答案即为满足条件的子数组个数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0930.Binary%20Subarrays%20With%20Sum/README.md
class SolutionV1:
    def numSubarraysWithSum(self, nums: list[int], goal: int) -> int:
        cnt = Counter({0: 1})
        ans = s = 0
        for v in nums:
            # 1. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            ans += cnt[s - goal]
            # 2. cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s] += 1
        return ans

# 解法 2 · 双指针
# 方法一需要线性额外空间。数组非负，窗口和随右端单调，可用两条左指针分别维护和大于 $goal$ 与和至少为 $goal$ 的边界，两者之差即和恰为 $goal$ 的子数组个数，额外空间为常数。 同步维护和不超过 goal 与和严格小于 goal 的两个窗口。对每个右端点，两条左边界之差就是和恰好等于 goal 的子数组数。
# 时间 O(n)，辅助空间 O(1)。数组只有零和一，窗口和具有单调性。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0930.Binary%20Subarrays%20With%20Sum/README.md
class SolutionV2:
    def numSubarraysWithSum(self, nums: list[int], goal: int) -> int:
        i1 = i2 = s1 = s2 = j = ans = 0
        n = len(nums)
        while j < n:
            s1 += nums[j]
            s2 += nums[j]
            while i1 <= j and s1 > goal:
                s1 -= nums[i1]
                i1 += 1
            while i2 <= j and s2 >= goal:
                s2 -= nums[i2]
                i2 += 1
            # 本轮对 ans 的贡献是 i2 - i1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += i2 - i1
            j += 1
        return ans

# 解法 3 · 前缀和 + 哈希表
# For a subarray from index `i+1` to `j` to have sum equal to `goal`, we need `prefixSum[j] - prefixSum[i] = goal`, which means `prefixSum[i] = prefixSum[j] - goal`. As we iterate through the array computing prefix sums, we can use a hash map to count how many times each prefix sum has occurred. For each position, we check how many previous positions had a prefix sum that would give us our target subarray sum.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-subarrays-with-sum.md
class SolutionV3:
    def numSubarraysWithSum(self, nums: List[int], goal: int) -> int:
        prefixSum = 0
        count = { 0 : 1 } # prefixSum -> count
        res = 0

        for num in nums:
            prefixSum += num
            res += count.get(prefixSum - goal, 0)
            count[prefixSum] = count.get(prefixSum, 0) + 1

        return res

Solution = SolutionV1
