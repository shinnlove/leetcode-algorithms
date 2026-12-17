# LeetCode 813 · 最大平均值和的分组 / Largest Sum of Averages · Medium
# 配套笔记  ../LT_0813_动态规划_最大平均值和的分组.md
# 手算样例 1（参数列表 → 参考结果）  [[9,1,2,3,9],3] → 20.0
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1179
# https://leetcode.cn/problems/largest-sum-of-averages/
# 前缀和 + 记忆化搜索、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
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

# 解法 1 · 前缀和 + 记忆化搜索
# 把数组分成至多 $k$ 段、最大化各段平均值之和。段的分界未知，朴素子集划分过多； $n,k≤ 100$，按「从 $i$ 起还剩 $k$ 段」搜索并记忆化即可。 前缀和使一段 $[i,j)$ 的平均值 $O(1)$ 可得。 $k=1$ 时整段只能作为最后一组；否则枚举第一段右端，递归剩余。
# 时间复杂度 O(n^2k)，空间复杂度 O(nk)。其中 n 表示数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
class SolutionV1:
    def largestSumOfAverages(self, nums: list[int], k: int) -> float:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, k: int) -> float:
            if i == n:
                return 0
            if k == 1:
                return (s[n] - s[i]) / (n - i)
            ans = 0
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                ans = max(ans, (s[j] - s[i]) / (j - i) + dfs(j, k - 1))
            return ans

        n = len(nums)
        # 3. 样例 1 中的一步  nums=[9,1,2,3,9] → s=[0,9,10,12,15,24]。
        s = list(accumulate(nums, initial=0))
        return dfs(0, k)

# 解法 2 · 动态规划
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 记忆化搜索的递归深度与枚举顺序可以改写成递推，去掉递归常数。 $f[i][j]$ 表示前 $i$ 个数分成 $j$ 组的最大平均值和，内层枚举上一组分界 $h$。 边界 $f[i][1]$ 即前 $i$ 个数的平均值。答案为 $f[n][k]$，复杂度同为 $O(n^2k)$。
# 时间复杂度 O(n^2k)，空间复杂度 O(nk)。其中 n 表示数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
class SolutionV2:
    def largestSumOfAverages(self, nums: list[int], k: int) -> float:
        n = len(nums)
        f = [[0] * (k + 1) for _ in range(n + 1)]
        s = list(accumulate(nums, initial=0))
        for i in range(1, n + 1):
            f[i][1] = s[i] / i
            for j in range(2, min(i + 1, k + 1)):
                for h in range(i):
                    # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i][j], f[h][j - 1] + (s[i] - s[h]) / (i - h))
        return f[n][k]

Solution = SolutionV1



# 解法 3 · 状态递推
# 典型的dp求解的题目。不过dfs方式去做速度还挺快。看到A的大小是100，那么时间复杂度应该在O(n^3)。 我们定义一个函数LSA，这个函数的含义是，把A这个数组的前n个元素分成k个组得到的最大平均数和。使用m_二维数组完成记忆化，使得搜索速度变快。用sum_保存前i项数组的和，使得可以快速求平均数。 所以递归的方式： 把A这个数组的前i个元素分成k个组得到的最大平均数和 = max(把A这个数组的前j个元素分成k-1个组得到的最大平均数和 + 数组A从j+1到i个元素的平均值）。 如果读不懂上面这句话，可以直观的理解成k个组的最大平均数和 是怎么组成的？它是由前k-1个组与后面一个组放在一起组成，所以求怎么划分的情况下，前部分和后部分的求平均数的和最大。 代码如下：
# 典型的dp求解的题目。不过dfs方式去做速度还挺快。看到A的大小是100，那么时间复杂度应该在O(n^3)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/813.%20Largest%20Sum%20of%20Averages%20%E6%9C%80%E5%A4%A7%E5%B9%B3%E5%9D%87%E5%80%BC%E5%92%8C%E7%9A%84%E5%88%86%E7%BB%84.md
class SolutionV3:
    def largestSumOfAverages(self, A, K):
        """
        :type A: List[int]
        :type K: int
        :rtype: float
        """
        n = len(A)
        m_ = [[0 for i in range(n + 1)] for j in range(K + 1)]
        sum_ = [0] * (n + 1)
        for i in range(1, n + 1):
            sum_[i] = sum_[i - 1] + A[i - 1]
        return self.LSA(A, sum_, m_, n, K)

    # Largest sum of averages for first n elements in A partioned into K groups
    def LSA(self, A, sum_, m_, n, k):
        if m_[k][n] > 0: return m_[k][n]
        if k == 1: return sum_[n] / n
        for i in range(k - 1, n):
            m_[k][n] = max(m_[k][n], self.LSA(A, sum_, m_, i, k - 1) + (sum_[n] - sum_[i]) / (n - i))
        # 需要交出的状态是 m_[k][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return m_[k][n]
