# LeetCode 1089 · 复写零 / Duplicate Zeros · Easy
# 配套笔记  ../LT_1089_双指针_复写零.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,2,3,0,4,5,0]] → [1,0,0,2,3,0,0,4]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1186
# https://leetcode.cn/problems/duplicate-zeros/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1089.Duplicate%20Zeros/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1089.%20Duplicate%20Zeros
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
# 要求原地把每个 $0$ 复写成两个，超出原长度的部分丢弃。 $n≤ 10^4$，另开数组再拷回不符合原地。从左写入会覆盖尚未处理的元素，应先算能留下的最右原下标，再从右回填。 指针 $i$ 与虚拟长度 $k$ 同步前进：非零 $k$ 加 $1$，零加 $2$，直到 $k≥ n$。若最后一次因零使 $k=n+1$，该零只能写一次，先放在末尾。 然后 $j$ 从 $n-1$ 回写：零连续写两格，非零写一格。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1089.Duplicate%20Zeros/README.md
class SolutionV1:
    def duplicateZeros(self, arr: list[int]) -> None:
        """
        Do not return anything, modify arr in-place instead.
        """
        n = len(arr)
        i, k = -1, 0
        # 1. 边界自测  令 k 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while k < n:
            i += 1
            # 2. 样例 1 中的一步  k=0, arr[0]=1, i=0 → k=1。
            k += 1 if arr[i] else 2
        j = n - 1
        if k == n + 1:
            arr[j] = 0
            i, j = i - 1, j - 1
        while ~j:
            if arr[i] == 0:
                arr[j] = arr[j - 1] = arr[i]
                j -= 1
            else:
                arr[j] = arr[i]
            i, j = i - 1, j - 1

# 解法 2 · 逐项维护状态
# 先统计截断位置之前有多少个 0 会被重复写入，随后从数组末尾倒着复制。若最后一个 0 只能容下一份，要先单独写入。
# 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1089.%20Duplicate%20Zeros
class SolutionV2:
  def duplicateZeros(self, arr: list[int]) -> None:
    zeros = arr.count(0)
    i = len(arr) - 1
    j = len(arr) + zeros - 1

    # 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
    while i < j:
      if j < len(arr):
        arr[j] = arr[i]
      if arr[i] == 0:
        j -= 1
        if j < len(arr):
          arr[j] = arr[i]
      i -= 1
      j -= 1

Solution = SolutionV1
