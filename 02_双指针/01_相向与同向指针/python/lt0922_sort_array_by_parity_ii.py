# LeetCode 922 · 按奇偶排序数组 II / Sort Array By Parity II · Easy
# 配套笔记  ../LT_0922_双指针_按奇偶排序数组_II.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,5,7]] → [4,5,2,7]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1021
# https://leetcode.cn/problems/sort-array-by-parity-ii/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0922.Sort%20Array%20By%20Parity%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/922.%20Sort%20Array%20By%20Parity%20II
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

# 解法 1 · 双指针
# 偶数下标放偶数、奇数下标放奇数，且两种数各占一半。另开数组按奇偶分发即可，但可原地完成。 $i$ 只扫偶数下标，若该位为奇，则 $j$ 在奇数下标找一个偶数交换； $j$ 只增不减，线性完成。 我们用两个指针 $i$ 和 $j$ 分别指向偶数下标和奇数下标，初始时 $i = 0$, $j = 1$。 当 $i$ 指向偶数下标时，如果 $nums[i]$ 是奇数，那么我们需要找到一个奇数下标 $j$，使得 $nums[j]$ 是偶数，然后交换 $nums[i]$ 和 $nums[j]$。继续遍历，直到 $i$ 指向数组末尾。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums[i] 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0922.Sort%20Array%20By%20Parity%20II/README.md
class SolutionV1:
    def sortArrayByParityII(self, nums: list[int]) -> list[int]:
        n, j = len(nums), 1
        for i in range(0, n, 2):
            if nums[i] % 2:
                while nums[j] % 2:
                    j += 2
                nums[i], nums[j] = nums[j], nums[i]
        return nums

# 解法 2 · 逐项维护状态
# 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/922.%20Sort%20Array%20By%20Parity%20II
class SolutionV2:
  def sortArrayByParityII(self, nums: list[int]) -> list[int]:
    n = len(nums)

    i = 0
    j = 1
    # 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
    while i < n:
      while i < n and nums[i] % 2 == 0:
        i += 2
      while j < n and nums[j] % 2 == 1:
        j += 2
      if i < n:
        nums[i], nums[j] = nums[j], nums[i]

    return nums

Solution = SolutionV1



# 解法 3 · 排序
# 先对A进行排序，使得偶数都在前面，奇数都在后面，然后每次从前从后各取一个数，然后放到结果里就好了。
# 时间复杂度是O(NlogN)，空间复杂度是O(1)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/922.%20Sort%20Array%20By%20Parity%20II%20%E6%8C%89%E5%A5%87%E5%81%B6%E6%8E%92%E5%BA%8F%E6%95%B0%E7%BB%84%20II.md
class SolutionV3:
    def sortArrayByParityII(self, A):
        """
        :type A: List[int]
        :rtype: List[int]
        """
        A.sort(key = lambda x : x % 2)
        N = len(A)
        res = []
        for i in range(N // 2):
            res.append(A[i])
            res.append(A[N - 1 - i])
        return res
