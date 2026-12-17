# LeetCode 413 · 等差数列划分 / Arithmetic Slices · Medium
# 配套笔记  ../LT_0413_动态规划_等差数列划分.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 3
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #537
# https://leetcode.cn/problems/arithmetic-slices/
# 遍历计数、$O(n)$ space
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0413.Arithmetic%20Slices/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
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

# 解法 1 · 遍历计数
# 枚举所有长度至少为 $3$ 的子数组再验公差，需要 $O(n^2)$。 $n≤ 5000$ 勉强可行，但相邻公差一旦确定，整段贡献可以闭式累加。 一次扫描维护当前公差与连续段内新增切片数 $cnt$：公差不变则 $cnt$ 加一并计入答案，否则重置。 长度为 $L$ 的等差段恰好贡献 $1+2+…+(L-2)$ 个切片，边走边加 $cnt$ 即完成求和。 我们用 $d$ 表示当前相邻两个元素的差值，用 $cnt$ 表示当前等差数列的长度，初始时 $d = 3000$, $cnt = 2$。 遍历数组 `nums`，对于相邻的两个元素 $a$ 和 $b$，如果 $b - a = d$，则说明当前元素 $b$ 也属于当前等差数列，此时 $cnt$ 自增 1；否则说明当前元素 $b$ 不属于当前等差数列，此时更新 $d = b - a$，且 $cnt = 2$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0413.Arithmetic%20Slices/README.md
class SolutionV1:
    def numberOfArithmeticSlices(self, nums: list[int]) -> int:
        ans = cnt = 0
        d = 3000
        for a, b in pairwise(nums):
            if b - a == d:
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            else:
                # 2. 样例 1 中的一步  b=2, a=1 → d=1。
                d = b - a
                cnt = 0
            # 3. 本轮对 ans 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt
        return ans

# 解法 2 · $O(n)$ space
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
class SolutionV2:
  def numberOfArithmeticSlices(self, nums: list[int]) -> int:
    ans = 0
    dp = 0

    for i in range(2, len(nums)):
      if nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]:
        dp += 1
        # 本轮对 ans 的贡献是 dp。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += dp
      else:
        dp = 0

    return ans

Solution = SolutionV1



# 解法 3 · 递归
# 从上面的思路中，我们已经逐渐的抽象出一个思路了：固定起点，判断后面的等差数列有多少个。 ​ 类似的思路，我们可以构造出「自顶向下」的递归解法：定义递归函数 `slices(A, end)`的含义是区间 `A[0, end]` 中，以 `end` 作为终点的，等差数列的个数。 ​ `A[0, end]`内的以 `end`作为终点的等差数列的个数，相当于在 `A[0, end - 1]`的基础上，增加了 `A[end]` 。
# 时间复杂度：O(N^2)。因为递归函数最多被调用 N 次，每次调用的时候都需要向前遍历一次。 空间复杂度：O(N)，递归栈的最大深度是 N。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/413.%20Arithmetic%20Slices%20%E7%AD%89%E5%B7%AE%E6%95%B0%E5%88%97%E5%88%92%E5%88%86.md
class SolutionV3(object):
    def numberOfArithmeticSlices(self, A):
        N = len(A)
        self.res = 0
        self.slices(A, N - 1)
        return self.res
    
    def slices(self, A, end):
        if end < 2: return 0
        op = 0
        if A[end] - A[end - 1] == A[end - 1] - A[end - 2]:
            op = 1 + self.slices(A, end - 1)
            self.res += op 
        else:
            self.slices(A, end - 1)
        return op
