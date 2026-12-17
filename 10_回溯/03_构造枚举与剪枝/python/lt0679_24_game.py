# LeetCode 679 · 24 点游戏 / 24 Game · Hard
# 配套笔记  ../LT_0679_回溯_24_点游戏.md
# DFS：每次选有序两数并枚举四则运算，用结果替代它们递归。减法除法有顺序，除数不能为0；浮点结果用误差阈值比较24。
# 手算样例 1（参数列表 → 参考结果）  [[4,1,8,7]] → true
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #844
# https://leetcode.cn/problems/24-game/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0679.24%20Game/README.md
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

# 解法 1 · DFS
# 以 dfs(nums: list[float]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 每次选有序两数并枚举四则运算，用结果替代它们递归。减法除法有顺序，除数不能为0；浮点结果用误差阈值比较24。 我们设计一个函数 $dfs(nums)$，其中 $nums$ 表示当前的数字序列，函数返回一个布尔值，表示是否存在一种排列方式，使得这个数字序列可以得到 $24$。 如果 $nums$ 的长度为 $1$，那么只有当这个数字等于 $24$ 时，我们才返回 $true$，否则返回 $false$。 否则，我们可以枚举 $nums$ 中的任意两个数 $a$ 和 $b$ 作为左右两个操作数，枚举 $a$ 和 $b$ 之间的运算符 $op$，那么 $a\ op\ b$ 的结果就可以作为新的数字序列的一个元素，我们将其加入到新的数字序列中，并从 $nums$ 中移除 $a$ 和 $b$，然后递归地调用 $dfs$ 函数，如果返回 $true$，那么我们就找到了一种排列方式，使得这个数字序列可以得到 $24$，我们就返回 $true$。
# 题面固定4张牌，时间和空间均O(1)。若推广N个数，搜索上界O(4^N·(N!)²·N)，当前递归列表累计辅助空间O(N²)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0679.24%20Game/README.md
class SolutionV1:
    def judgePoint24(self, cards: list[int]) -> bool:
        def dfs(nums: list[float]):
            n = len(nums)
            if n == 1:
                if abs(nums[0] - 24) < 1e-6:
                    return True
                return False
            ok = False
            for i in range(n):
                for j in range(n):
                    if i != j:
                        nxt = [nums[k] for k in range(n) if k != i and k != j]
                        for op in ops:
                            match op:
                                case "/":
                                    if nums[j] == 0:
                                        continue
                                    ok |= dfs(nxt + [nums[i] / nums[j]])
                                case "*":
                                    ok |= dfs(nxt + [nums[i] * nums[j]])
                                case "+":
                                    ok |= dfs(nxt + [nums[i] + nums[j]])
                                case "-":
                                    ok |= dfs(nxt + [nums[i] - nums[j]])
                            if ok:
                                return True
            return ok

        ops = ("+", "-", "*", "/")
        # 样例 1 中的一步  cards=[4,1,8,7] → nums=[4.0,1.0,8.0,7.0]。
        nums = [float(x) for x in cards]
        return dfs(nums)

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(n^3 * 4^n) = O(1), n = 4，空间 O(n^2) = O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/24-game.cpp
# Time:  O(n^3 * 4^n) = O(1), n = 4
# Space: O(n^2) = O(1)

from operator import add, sub, mul, truediv
from fractions import Fraction


class SolutionV2(object):
    def judgePoint24(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        if len(nums) == 1:
            return abs(nums[0]-24) < 1e-6
        ops = [add, sub, mul, truediv]
        for i in range(len(nums)):
            for j in range(len(nums)):
                if i == j:
                    continue
                next_nums = [nums[k] for k in range(len(nums)) if i != k != j]
                for op in ops:
                    if ((op is add or op is mul) and j > i) or \
                       (op == truediv and nums[j] == 0):
                        continue
                    next_nums.append(op(nums[i], nums[j]))
                    if self.judgePoint24(next_nums):
                        return True
                    next_nums.pop()
        return False





# 解法 3 · 深度优先搜索、回溯
# 以 dfs(nums: list[float]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(2^n), 其中 n = 4，空间 O(2^n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/679.%2024%20Game
class SolutionV3:
  def judgePoint24(self, nums: list[int]) -> bool:
    def generate(a: float, b: float) -> list[float]:
      return [a * b,
              math.inf if b == 0 else a / b,
              math.inf if a == 0 else b / a,
              a + b, a - b, b - a]

    def dfs(nums: list[float]) -> bool:
      if len(nums) == 1:
        return abs(nums[0] - 24.0) < 0.001

      for i, j in itertools.combinations(range(len(nums)), 2):
        for num in generate(nums[i], nums[j]):
          nextRound = [num]
          for k in range(len(nums)):
            if k == i or k == j:
              continue
            nextRound.append(nums[k])
          if dfs(nextRound):
            return True

      return False

    return dfs(nums)
