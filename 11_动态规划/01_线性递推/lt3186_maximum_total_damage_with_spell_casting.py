# LeetCode 3186 · 施咒的最大总伤害 / Maximum Total Damage With Spell Casting · Medium
# 11_动态规划 / 01_线性递推 · 全局 #973
# https://leetcode.cn/problems/maximum-total-damage-with-spell-casting/
# 二分查找 + 记忆化搜索、二分查找 + 动态规划、动态规划、排序、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3186.Maximum%20Total%20Damage%20With%20Spell%20Casting/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3186.%20Maximum%20Total%20Damage%20With%20Spell%20Casting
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

# 解法 1 · 二分查找 + 记忆化搜索
# 选一个伤害 $x$ 就不能再选 $[x-2,x+2]$ 中的其他值，相同 $x$ 可全选。对每个互异伤害做子集枚举是指数的。 排序后决策变为：跳过当前值的全部副本，或收下它们并跳到第一个大于 $x+2$ 的位置。下一位置可用二分预计算。 记忆化 $dfs(i)=max(dfs(i+cnt[x]),\,x· cnt[x]+dfs(nxt[i]))$。每个互异伤害只展开一次。 我们可以先对数组 $power$ 进行排序，用一个哈希表 $cnt$ 来记录每个伤害值的出现次数，然后遍历数组 $power$，对于每个伤害值 $x$，我们可以得出使用伤害值为 $x$ 的咒语时，可以使用的下一个伤害值的索引，即第一个大于 $x + 2$ 的伤害值的索引，我们可以使用二分查找来找到这个索引，记录在数组 $nxt$ 中。 接下来，我们定义一个函数 $dfs$，用来计算从第 $i$ 个伤害值开始，可以获得的最大伤害值。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 power 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3186.Maximum%20Total%20Damage%20With%20Spell%20Casting/README.md
class SolutionV1:
    def maximumTotalDamage(self, power: list[int]) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int) -> int:
            if i >= n:
                return 0
            a = dfs(i + cnt[power[i]])
            b = power[i] * cnt[power[i]] + dfs(nxt[i])
            return max(a, b)

        n = len(power)
        cnt = Counter(power)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        power.sort()
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        nxt = [bisect_right(power, x + 2, lo=i + 1) for i, x in enumerate(power)]
        return dfs(0)

# 解法 2 · 二分查找 + 动态规划
# 选一个伤害 $x$ 就不能再选 $[x-2,x+2]$ 里的其他值，相同的 $x$ 可以全部收下。 $n$ 可达 $10^5$，按互异伤害做子集枚举是指数的。 排序后，跳过当前值总会先调用更靠后的下标。伤害互异且彼此相邻时，每次只前进 $1$，调用链长度为 $n$，栈会溢出。 更靠后的下标在从末尾往前走时已经就绪。令 $f[i]$ 为从下标 $i$ 起的最大伤害：跳过落到 $i+cnt[x]$，收下落到第一个大于 $x+2$ 的位置，该位置由二分预先算好。 先对数组 $power$ 排序，用哈希表 $cnt$ 记录每个伤害值的出现次数。对每个下标 $i$，二分找到第一个大于 $power[i] + 2$ 的位置，记为 $nxt[i]$。 令 $f[i]$ 表示从下标 $i$ 开始能够获得的最大伤害， $f[n] = 0$，答案为 $f[0]$。 从 $i = n - 1$ 填到 $0$。记 $x = power[i]$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 power 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3186.Maximum%20Total%20Damage%20With%20Spell%20Casting/README.md
class SolutionV2:
    def maximumTotalDamage(self, power: list[int]) -> int:
        n = len(power)
        cnt = Counter(power)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        power.sort()
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        nxt = [bisect_right(power, x + 2, lo=i + 1) for i, x in enumerate(power)]
        f = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            j = i + cnt[power[i]]
            a = f[j] if j <= n else 0
            b = power[i] * cnt[power[i]] + f[nxt[i]]
            f[i] = max(a, b)
        return f[0]

# 解法 3 · 动态规划、排序、哈希计数
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3186.%20Maximum%20Total%20Damage%20With%20Spell%20Casting
class SolutionV3:
  def maximumTotalDamage(self, power: list[int]) -> int:
    count = collections.Counter(power)
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    uniqueDamages = sorted(count.keys())
    # dp[i][k] := the maximum damage using uniqueDamages[0..i], where k
    # indicates if the i-th damage is used
    dp = [[0] * 2 for _ in range(len(uniqueDamages))]

    for i, damage in enumerate(uniqueDamages):
      if i == 0:
        # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[0] = [0, damage * count[damage]]
        continue
      dp[i][0] = max(dp[i - 1])
      dp[i][1] = damage * count[damage]
      if i >= 1 and uniqueDamages[i - 1] not in (damage - 1, damage - 2):
        dp[i][1] += max(dp[i - 1])
      elif i >= 2 and uniqueDamages[i - 2] != damage - 2:
        dp[i][1] += max(dp[i - 2])
      elif i >= 3:
        dp[i][1] += max(dp[i - 3])

    return max(dp[-1])

Solution = SolutionV1
