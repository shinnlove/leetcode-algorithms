# LeetCode 1648 · 销售价值减少的颜色球 / Sell Diminishing-Valued Colored Balls · Medium
# 配套笔记  ../LT_1648_二分查找_销售价值减少的颜色球.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5],4] → 14
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1446
# https://leetcode.cn/problems/sell-diminishing-valued-colored-balls/
# 贪心 + 优化模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1648.Sell%20Diminishing-Valued%20Colored%20Balls/README.md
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

# 解法 1 · 贪心 + 优化模拟
# 每次应卖出当前库存最大的颜色。 $orders$ 可达 $10^9$，逐个卖会超时，需要按「同一最高库存的颜色个数」批量卖。 库存降序后，最高档与下一档的差值是一批，一批数量为档内颜色数乘以该差值；若超过剩余订单，再按等差数列求和拆成整轮与余数。 卖完一批后把最高库存降到下一档，继续直到订单耗尽，答案对 $10^9+7$ 取模。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组 inventory 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1648.Sell%20Diminishing-Valued%20Colored%20Balls/README.md
class SolutionV1:
    def maxProfit(self, inventory: list[int], orders: int) -> int:
        # 1. 样例 1 中的一步  inventory=[2,5] → inventory=[5,2]。
        inventory.sort(reverse=True)
        mod = 10**9 + 7
        ans = i = 0
        n = len(inventory)
        # 2. 边界自测  令 orders 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while orders > 0:
            while i < n and inventory[i] >= inventory[0]:
                i += 1
            nxt = 0
            if i < n:
                nxt = inventory[i]
            cnt = i
            x = inventory[0] - nxt
            tot = cnt * x
            if tot > orders:
                decr = orders // cnt
                a1, an = inventory[0] - decr + 1, inventory[0]
                ans += (a1 + an) * decr // 2 * cnt
                ans += (inventory[0] - decr) * (orders % cnt)
            else:
                a1, an = nxt + 1, inventory[0]
                ans += (a1 + an) * x // 2 * cnt
                inventory[0] = nxt
            orders -= tot
            ans %= mod
        return ans

Solution = SolutionV1



# 解法 2 · 二分查找
# 时间 O(nlogm), m is the max of inventory, n is the size of inventory，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sell-diminishing-valued-colored-balls.cpp
# Time:  O(nlogm), m is the max of inventory, n is the size of inventory
# Space: O(1)

class SolutionV2(object):
    def maxProfit(self, inventory, orders):
        """
        :type inventory: List[int]
        :type orders: int
        :rtype: int
        """
        MOD = 10**9+7
        def check(inventory, orders, x):
            return count(inventory, x) > orders
        
        def count(inventory, x):
            return sum(count-x+1 for count in inventory if count >= x)

        left, right = 1, max(inventory)
        while left <= right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left + (right-left)//2
            if not check(inventory, orders, mid):
                right = mid-1
            else:
                # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid+1
        # assert(orders-count(inventory, left) >= 0)
        return (sum((left+cnt)*(cnt-left+1)//2 for cnt in inventory if cnt >= left) +
                (left-1)*(orders-count(inventory, left)))% MOD



# 解法 3 · 排序
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1648.%20Sell%20Diminishing-Valued%20Colored%20Balls
class SolutionV3:
  def maxProfit(self, inventory: list[int], orders: int) -> int:
    MOD = 1_000_000_007
    ans = 0
    largestCount = 1

    def trapezoid(a: int, b: int) -> int:
      return (a + b) * (a - b + 1) // 2

    for a, b in itertools.pairwise(sorted(inventory, reverse=True) + [0]):
      # 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
      if a > b:
        # If we are at the last inventory, or inventory[i] > inventory[i + 1].
        # In either case, we will pick inventory[i - largestCount + 1..i].
        pick = a - b
        # We have run out of orders, so we need to recalculate the number of
        # balls that we actually pick for inventory[i - largestCount + 1..i].
        if largestCount * pick >= orders:
          actualPick, remaining = divmod(orders, largestCount)
          return (ans +
                  largestCount * trapezoid(a, a - actualPick + 1) +
                  remaining * (a - actualPick)) % MOD
        ans += largestCount * trapezoid(a, a - pick + 1)
        ans %= MOD
        orders -= largestCount * pick
      largestCount += 1
