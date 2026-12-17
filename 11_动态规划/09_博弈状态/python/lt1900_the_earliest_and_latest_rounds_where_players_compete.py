# LeetCode 1900 · 最佳运动员的比拼回合 / The Earliest and Latest Rounds Where Players Compete · Hard
# 配套笔记  ../LT_1900_动态规划_最佳运动员的比拼回合.md
# 手算样例 1（参数列表 → 参考结果）  [11,2,4] → [3,4]
# 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
# 11_动态规划 / 09_博弈状态 · 全局 #1014
# https://leetcode.cn/problems/the-earliest-and-latest-rounds-where-players-compete/
# 记忆化搜索 + 二进制枚举、记忆化、动态规划、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1900.The%20Earliest%20and%20Latest%20Rounds%20Where%20Players%20Compete/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1900.%20The%20Earliest%20and%20Latest%20Rounds%20Where%20Players%20Compete
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/245/d/1900.md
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

# 解法 1 · 记忆化搜索 + 二进制枚举
# 状态是当前人数与两名指定选手的位置。枚举其他对局胜者，强制两名选手晋级，再按原顺序压缩到下一轮；当两人首尾相对即下一场相遇。 我们定义一个函数 $dfs(l, r, n)$，表示在当前回合中，编号为 $l$ 和 $r$ 的运动员在 $n$ 名运动员中比拼的最早和最晚回合数。 函数 $dfs(l, r, n)$ 的执行逻辑如下： 1. 如果 $l + r = n - 1$，说明两名运动员在当前回合中比拼，返回 $[1, 1]$。 2. 如果 $f[l][r][n] \neq 0$，说明之前已经计算过这个状态，直接返回结果。 3. 初始化最早回合数为正无穷大，最晚回合数为负无穷大。 4. 计算当前回合中前半部分的运动员数目 $m = n / 2$。 5. 枚举前半部分的所有可能的胜者组合（使用二进制枚举），对于每一种组合： - 根据当前组合确定哪些运动员获胜。 - 确定当前回合中编号为 $l$ 和 $r$ 的运动员在当前回合中的位置。
# 当前二进制枚举实现每个状态有O(n·2^(n/2))转移，状态粗略上界O(n³)，故保守时间上界O(n⁴·2^(n/2))，记忆表O(n³)，递归深度O(log n)。不要套用另一种多项式转移的复杂度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1900.The%20Earliest%20and%20Latest%20Rounds%20Where%20Players%20Compete/README.md
@cache
def dfsV1(l: int, r: int, n: int):
    if l + r == n - 1:
        return [1, 1]
    res = [inf, -inf]
    m = n >> 1
    for i in range(1 << m):
        win = [False] * n
        for j in range(m):
            if i >> j & 1:
                win[j] = True
            else:
                win[n - 1 - j] = True
        if n & 1:
            win[m] = True
        win[n - 1 - l] = win[n - 1 - r] = False
        win[l] = win[r] = True
        a = b = c = 0
        for j in range(n):
            if j == l:
                a = c
            if j == r:
                b = c
            if win[j]:
                c += 1
        x, y = dfsV1(a, b, c)
        res[0] = min(res[0], x + 1)
        # 样例 1 中的一步  res[1]=-inf, y=1 → res[1]=2。
        res[1] = max(res[1], y + 1)
    return res


class SolutionV1:
    def earliestAndLatest(
        self, n: int, firstPlayer: int, secondPlayer: int
    ) -> list[int]:
        return dfsV1(firstPlayer - 1, secondPlayer - 1, n)

# 解法 2 · 记忆化、动态规划
# 时间 O(n^4)，空间 O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1900.%20The%20Earliest%20and%20Latest%20Rounds%20Where%20Players%20Compete
class SolutionV2:
  def earliestAndLatest(self, n: int,
                        firstPlayer: int, secondPlayer: int) -> list[int]:
    @functools.lru_cache(None)
    def dp(l: int, r: int, k: int) -> list[int]:
      """
      Returns the (earliest, latest) pair, the first player is the l-th player
      from the front, the second player is the r-th player from the end, and
      there're k people.
      """
      if l == r:
        return [1, 1]
      if l > r:
        return dp(r, l, k)

      a = math.inf
      b = -math.inf

      # Enumerate all the possible positions.
      for i in range(1, l + 1):
        for j in range(l - i + 1, r - i + 1):
          if not l + r - k // 2 <= i + j <= (k + 1) // 2:
            continue
          x, y = dp(i, j, (k + 1) // 2)
          # a 是滚动维护的历史最小值。新候选 x + 1 不能改进时保留原值。
          a = min(a, x + 1)
          b = max(b, y + 1)

      return [a, b]

    return dp(firstPlayer, n - secondPlayer + 1, n)

# 解法 3 · 优化前
# - 时间复杂度：$O(n^4)$。由于每个状态只会计算一次，动态规划的时间复杂度 $=$ 状态个数 $×$ 单个状态的计算时间。由于 $first$ 和 $second$ 都不超过当前回合的人数 $n$，状态数不超过等比数列之和 $n^2 + ≤ft(\dfrac{n}{2}\right)^2 + ≤ft(\dfrac{n}{4}\right)^2 + … = O(n^2)$，单个状态的计算时间为 $O(n^2)$，所以总的时间复杂度为 $O(n^4)$。 - 空间复杂度：$O(n^3)$ 或 $O(n^2)$。如果用哈希表记忆化（Python）则空间复杂度为 $O(n^2)$。数组写法也可以把第一维度优化为 $O(log n)$，第二三维度的大小根据当前回合数计算，也可以做到 $O(n^2)$ 的空间。 注：可以把 $memo$ 写到类外，使记忆化的内容能够在不同测试数据间共享。 方法二可以解决 $n≤ 10^{18}$ 的数据范围。
# 时间复杂度：O(log n)。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/245/d/1900.md
class SolutionV3:
    def earliestAndLatest(self, n: int, first: int, second: int) -> List[int]:
        # AB 一开始就相遇
        if first + second == n + 1:
            return [1, 1]

        # 保证 A 左边人数比 B 右边人数少
        # 注：题目已保证 first < second
        if first + second > n + 1:
            first, second = n + 1 - second, n + 1 - first

        def calc_earliest_rounds(n: int) -> int:
            res = 1  # 初始回合

            # 情况 5：AB 太靠左了
            if first + second <= (n + 1) // 2:
                while first + second <= (n + 1) // 2:
                    # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += 1
                    n = (n + 1) // 2

                # 情况 5a：AB 不相邻
                # 在上面循环的最后一回合，总是可以把局面调整为某些情况，使 AB 下回合就能相遇
                if second - first > 1:
                    return res + 1

                # 情况 5b：AB 相邻
                # 上面循环结束后，转化为情况 1

            # 情况 1：AB 相邻（由于 AB 不相遇，B 不可能在中轴线右侧。注意我们已保证 A 左边人数比 B 右边人数少）
            if second - first == 1:
                # 先过一回合
                res += 1
                n = (n + 1) // 2
                # 在 AB 相邻的情况下，当且仅当 n 是偶数的时候相遇（推导过程见图）
                while n % 2 > 0:
                    res += 1
                    n = (n + 1) // 2
                return res

            # 情况 2：B 在中轴线或中轴线左侧
            if second <= (n + 1) // 2:
                # 可以让 AB 左右人数一样多（构造方式见图），下回合就能相遇
                return res + 1

            # 情况 3：AB 之间恰有一个人
            if second - first == 2:
                # 下回合 AB 必定相邻，变成情况 1
                res += 1
                n = (n + 1) // 2
                while n % 2 > 0:
                    res += 1
                    n = (n + 1) // 2
                return res

            # 情况 4c：A 左侧有奇数个人，且 B 与 A' 相邻
            if first % 2 == 0 and first + second == n:
                # 一回合后，转化为情况 4a
                res += 1

            # 情况 4a：A 左侧有偶数个人
            # 情况 4b：A 左侧有奇数个人，且 B 与 A' 不相邻
            # 下回合就能相遇
            return res + 1

        # 计算最早回合数
        earliest = calc_earliest_rounds(n)

        # 计算最晚回合数
        latest = min((n - 1).bit_length(), n + 1 - second)

        return [earliest, latest]

Solution = SolutionV1
