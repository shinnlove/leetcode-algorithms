# LeetCode 1646 · 获取生成数组中的最大值 / Get Maximum in Generated Array · Easy
# 配套笔记  ../LT_1646_数组与哈希_获取生成数组中的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [7] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1828
# https://leetcode.cn/problems/get-maximum-in-generated-array/
# 模拟、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1646.Get%20Maximum%20in%20Generated%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1646.%20Get%20Maximum%20in%20Generated%20Array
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

# 解法 1 · 模拟
# 数组由下标奇偶的递推定义， $n$ 不超过百级，按定义填表后取最大值即可。 $n<2$ 时答案就是 $n$；否则令 $nums[0]=0,nums[1]=1$，偶数下标抄一半处，奇数下标取相邻两项之和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1646.Get%20Maximum%20in%20Generated%20Array/README.md
class SolutionV1:
    def getMaximumGenerated(self, n: int) -> int:
        # 1. 边界自测  令 n 恰好等于 2，不会进入这一分支。若改变比较符号，最小反例是什么？
        if n < 2:
            return n
        # 2. 样例 1 中的一步  n=7 → nums=[0,0,0,0,0,0,0,0]。
        nums = [0] * (n + 1)
        nums[1] = 1
        for i in range(2, n + 1):
            nums[i] = nums[i >> 1] if i % 2 == 0 else nums[i >> 1] + nums[(i >> 1) + 1]
        return max(nums)

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1646.%20Get%20Maximum%20in%20Generated%20Array
class SolutionV2:
  def getMaximumGenerated(self, n: int) -> int:
    if n == 0:
      return 0
    if n == 1:
      return 1

    nums = [0] * (n + 1)
    nums[1] = 1

    i = 1
    while 2 * i + 1 <= n:
      nums[2 * i] = nums[i]
      nums[2 * i + 1] = nums[i] + nums[i + 1]
      i += 1

    return max(nums)

Solution = SolutionV1



# 解法 3 · 动态规划
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/get-maximum-in-generated-array.cpp
# Time:  O(n)
# Space: O(n)

numsV3 = [0, 1]
dpV3 = [0, 1]
class SolutionV3(object):
    def getMaximumGenerated(self, n):
        """
        :type n: int
        :rtype: int
        """
        if n+1 > len(dpV3):
            for i in range(len(numsV3), n+1):
                if i%2 == 0:
                    numsV3.append(numsV3[i//2])
                else:
                    numsV3.append(numsV3[i//2] + numsV3[i//2+1])
                dpV3.append(max(dpV3[-1], numsV3[-1]))
        return dpV3[n]


