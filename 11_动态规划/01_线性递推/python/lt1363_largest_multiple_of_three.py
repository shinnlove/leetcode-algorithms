# LeetCode 1363 · 形成三的最大倍数 / Largest Multiple of Three · Hard
# 配套笔记  ../LT_1363_动态规划_形成三的最大倍数.md
# 手算样例 1（参数列表 → 参考结果）  [[8,1,9]] → "981"
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1957
# https://leetcode.cn/problems/largest-multiple-of-three/
# 贪心 + 动态规划 + 逆推、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1363.Largest%20Multiple%20of%20Three/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1363.%20Largest%20Multiple%20of%20Three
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

# 解法 1 · 贪心 + 动态规划 + 逆推
# 用给定数位组成能被 $3$ 整除的最大整数。贪心删掉模 $3$ 余数最小的若干位即可，但同等长度下还要尽量靠左放较大数位，实现上容易漏边界。数位和模 $3$ 为 $0$ 当且仅当所选集合模 $3$ 为 $0$，因此先升序，再用 $f[i][j]$ 表示前 $i$ 个数中选出和模 $3$ 为 $j$ 的最大个数。 从 $f[n][0]$ 逆推所选数位：能转移则取当前位。升序保证同等长度时较大位更晚被考虑、因而更先被写入答案；去掉前导零后即为最大整数。无法选出任何位（含单独的 $0$ 之外的空集）则返回空串。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1363.Largest%20Multiple%20of%20Three/README.md
class SolutionV1:
    def largestMultipleOfThree(self, digits: list[int]) -> str:
        # 1. 先确定 digits 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        digits.sort()
        n = len(digits)
        f = [[-inf] * 3 for _ in range(n + 1)]
        f[0][0] = 0
        for i, x in enumerate(digits, 1):
            for j in range(3):
                # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = max(f[i - 1][j], f[i - 1][(j - x % 3 + 3) % 3] + 1)
        if f[n][0] <= 0:
            return ""
        arr = []
        j = 0
        for i in range(n, 0, -1):
            k = (j - digits[i - 1] % 3 + 3) % 3
            if f[i - 1][k] + 1 == f[i][j]:
                # 3. 样例 1 中的一步  digits[2]=9, i=3, arr=[] → arr=[9]。
                arr.append(digits[i - 1])
                j = k
        i = 0
        while i < len(arr) - 1 and arr[i] == 0:
            i += 1
        return "".join(map(str, arr[i:]))

# 解法 2 · 哈希计数
# n 个数位，计数分桶或按模 3 做状态。排序版 O(n log n)，逐位 DP 常数状态为 O(n)；保留重建记录或结果时空间 O(n)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1363.%20Largest%20Multiple%20of%20Three
class SolutionV2:
  def largestMultipleOfThree(self, digits: list[int]) -> str:
    ans = ''
    mod1 = [1, 4, 7, 2, 5, 8]
    mod2 = [2, 5, 8, 1, 4, 7]
    count = collections.Counter(digits)
    summ = sum(digits)

    while summ % 3 != 0:
      for digit in (mod1 if summ % 3 == 1 else mod2):
        if count[digit]:
          count[digit] -= 1
          summ -= digit
          break

    for digit in reversed(range(10)):
      ans += str(digit) * count[digit]

    return '0' if len(ans) and ans[0] == '0' else ans

Solution = SolutionV1
