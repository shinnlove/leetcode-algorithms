# LeetCode 2035 · 将数组分成两个数组并最小化数组和的差 / Partition Array Into Two Arrays to Minimize Sum Difference · Hard
# 配套笔记  ../LT_2035_动态规划_将数组分成两个数组并最小化数组和的差.md
# 手算样例 1（参数列表 → 参考结果）  [[3,9,7,3]] → 2
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #536
# https://leetcode.cn/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
# 题解实现、DFS、二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2035.Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2035.%20Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference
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

# 解法 1 · 折半枚举与分组二分
# $2n ≤ 30$，分成两个等长子集使和差最小。全集枚举 $C(30,15)$ 偏紧；折半后每半 $n ≤ 15$，可枚举选法。 对左右两半，按所选个数 $cnt$ 记录「选中减未选」的和集合。左边选 $i$ 个则右边须选 $n-i$ 个，目标和接近相反数。 将两边集合排序后二分配对，取 $|a+b|$ 最小。 $2^{15}$ 级枚举可接受。
# 设原数组长 2n。各半枚举 2ⁿ 个子集，分组排序、二分合并，总时间 O(n·2ⁿ)，辅助 O(2ⁿ)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2035.Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference/README.md
class SolutionV1:
    def minimumDifference(self, nums: list[int]) -> int:
        n = len(nums) >> 1
        f = defaultdict(set)
        g = defaultdict(set)
        for i in range(1 << n):
            s = cnt = 0
            s1 = cnt1 = 0
            for j in range(n):
                # 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                if (i & (1 << j)) != 0:
                    s += nums[j]
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    s1 += nums[n + j]
                    cnt1 += 1
                else:
                    s -= nums[j]
                    s1 -= nums[n + j]
            f[cnt].add(s)
            # 3. 样例 1 中的一步  s1=-10, g={}, cnt1=0 → g[0]={-10}。
            g[cnt1].add(s1)

        ans = inf
        for i in range(n + 1):
            fi, gi = sorted(list(f[i])), sorted(list(g[n - i]))
            # min(abs(f[i] + g[n - i]))
            for a in fi:
                left, right = 0, len(gi) - 1
                b = -a
                while left < right:
                    mid = (left + right) >> 1
                    if gi[mid] >= b:
                        right = mid
                    else:
                        left = mid + 1
                # 4. ans 是滚动维护的历史最小值。新候选 abs(a + gi[left]) 不能改进时保留原值。
                ans = min(ans, abs(a + gi[left]))
                if left > 0:
                    ans = min(ans, abs(a + gi[left - 1]))
        return ans

# 解法 2 · DFS、二分查找、排序
# 时间 O(n · 2^{n/2})，空间 O(2^{n/2})
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2035.%20Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference
class SolutionV2:
  def minimumDifference(self, nums: list[int]) -> int:
    n = len(nums) // 2
    summ = sum(nums)
    goal = summ // 2
    lNums = nums[:n]
    rNums = nums[n:]
    ans = abs(sum(lNums) - sum(rNums))
    lSums = [[] for _ in range(n + 1)]
    rSums = [[] for _ in range(n + 1)]

    def dfs(
        arr: list[int],
        i: int,
        count: int,
        path: int,
        sums: list[list[int]]
    ):
      if i == len(arr):
        sums[count].append(path)
        return
      dfs(arr, i + 1, count + 1, path + arr[i], sums)
      dfs(arr, i + 1, count, path, sums)

    dfs(lNums, 0, 0, 0, lSums)
    dfs(rNums, 0, 0, 0, rSums)

    for lCount in range(n):
      l = lSums[lCount]
      r = rSums[n - lCount]
      # 1. 先使 r 有序，后面的二分才能根据中点判断整侧元素。
      r.sort()
      for lSum in l:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        i = bisect_left(r, goal - lSum)
        if i < len(r):
          sumPartOne = summ - lSum - r[i]
          sumPartTwo = summ - sumPartOne
          # 2. ans 是滚动维护的历史最小值。新候选 abs(sumPartOne - sumPartTwo) 不能改进时保留原值。
          ans = min(ans, abs(sumPartOne - sumPartTwo))
        if i > 0:
          sumPartOne = summ - lSum - r[i - 1]
          sumPartTwo = summ - sumPartOne
          ans = min(ans, abs(sumPartOne - sumPartTwo))

    return ans

Solution = SolutionV1



# 解法 3 · 二分查找、排序、回溯
# 时间 O(n * 2^n)，空间 O(2^n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/partition-array-into-two-arrays-to-minimize-sum-difference.cpp
# Time:  O(n * 2^n)
# Space: O(2^n)

import itertools
import bisect


class SolutionV3(object):
    def minimumDifference(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        left, right = nums[:len(nums)//2], nums[len(nums)//2:]
        total1, total2 = sum(left), sum(right)
        result = float("inf")
        for k in range(len(left)+1): 
            sums = sorted(2*sum(comb)-total1 for comb in itertools.combinations(left, k))
            for comb in itertools.combinations(right, len(left)-k): 
                diff = 2*sum(comb)-total2
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                i = bisect.bisect_left(sums, -diff)
                if i < len(sums):
                    # 1. result 是滚动维护的历史最小值。新候选 abs(sums[i]+diff) 不能改进时保留原值。
                    result = min(result, abs(sums[i]+diff))
                if i > 0:
                    # 2. result 是滚动维护的历史最小值。新候选 abs(sums[i-1]+diff) 不能改进时保留原值。
                    result = min(result, abs(sums[i-1]+diff))
        return result
