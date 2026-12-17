# LeetCode 1005 · K 次取反后最大化的数组和 / Maximize Sum Of Array After K Negations · Easy
# 配套笔记  ../LT_1005_贪心_K_次取反后最大化的数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,3],1] → 5
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1825
# https://leetcode.cn/problems/maximize-sum-of-array-after-k-negations/
# 贪心 + 计数、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1005.Maximize%20Sum%20Of%20Array%20After%20K%20Negations/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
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

# 解法 1 · 贪心 + 计数
# 每次取当前最小元素取反并重复 $k$ 次可以得到最优解， $n$ 与 $k$ 均不超过 $10^4$，但反复找最小值需要额外的选择结构。元素范围只有 $[-100,100]$，不必在原数组上排序。 为使总和最大，应优先把绝对值最大的负数翻成正数；若次数用尽后仍剩奇数次且没有 $0$，则必须再翻一次最小的正数。 用计数数组按 $-100$ 到 $-1$ 依次消耗翻转次数，再在必要时对最小正数补一次翻转，最后按频次加权求和。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和 nums 的数据范围大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1005.Maximize%20Sum%20Of%20Array%20After%20K%20Negations/README.md
class SolutionV1:
    def largestSumAfterKNegations(self, nums: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  nums=[4,2,3] → cnt={4:1,2:1,3:1}。
        cnt = Counter(nums)
        for x in range(-100, 0):
            if cnt[x]:
                m = min(cnt[x], k)
                cnt[x] -= m
                cnt[-x] += m
                k -= m
                if k == 0:
                    break
        if k & 1 and cnt[0] == 0:
            for x in range(1, 101):
                if cnt[x]:
                    # 2. cnt 以 x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt[x] -= 1
                    cnt[-x] += 1
                    break
        return sum(x * v for x, v in cnt.items())

# 解法 2 · 排序
# 时间 O(sort)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations
class SolutionV2:
  def largestSumAfterKNegations(self, nums: list[int], k: int) -> int:
    # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    nums.sort()

    for i, num in enumerate(nums):
      if num > 0 or k == 0:
        break
      nums[i] = -num
      k -= 1

    return sum(nums) - (k % 2) * min(nums) * 2

Solution = SolutionV1



# 解法 3 · 小根堆
# 这个题稍微一分析就知道：我们优先翻转负数翻转成正数，这样和就会变大。那么优先翻转哪个负数呢？肯定是最小的负数，这样求相反数之后会变得最大。那么，当负数翻转完了之后怎么办？那么只能翻转非负数了，所以如果有0就一直翻转0，否则就每次挑正数翻转成负数，翻转之后继续选负数翻转。 总而言之：维护一个最小堆，每次翻转堆里面的最小数字，翻转之后的结果仍然放入堆中以便下次翻转。 每次翻转之后和会增加二倍翻转的数字的相反数。所以，不要每次翻转之后都去求和，而应该在刚开始的时候求一次和就行。 Python代码如下：
# n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1000-1099/1005.%20Maximize%20Sum%20Of%20Array%20After%20K%20Negations%20K%20%E6%AC%A1%E5%8F%96%E5%8F%8D%E5%90%8E%E6%9C%80%E5%A4%A7%E5%8C%96%E7%9A%84%E6%95%B0%E7%BB%84%E5%92%8C.md
class SolutionV3(object):
    def largestSumAfterKNegations(self, A, K):
        """
        :type A: List[int]
        :type K: int
        :rtype: int
        """
        _sum = sum(A)
        heapq.heapify(A)
        # 边界自测  令 K 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while K > 0:
            curmin = heapq.heappop(A)
            heapq.heappush(A, -curmin)
            K -= 1
            _sum += -curmin * 2;
        return _sum
