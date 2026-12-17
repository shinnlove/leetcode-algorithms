# LeetCode 3389 · 使字符频率相等的最少操作次数 / Minimum Operations to Make Character Frequencies Equal · Hard
# 配套笔记  ../LT_3389_动态规划_使字符频率相等的最少操作次数.md
# 手算样例 1（参数列表 → 参考结果）  ["acab"] → 1
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1974
# https://leetcode.cn/problems/minimum-operations-to-make-character-frequencies-equal/
# 动态规划、优化前
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3389.%20Minimum%20Operations%20to%20Make%20Character%20Frequencies%20Equal
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/428/d/README.md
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

# 解法 1 · 动态规划
# 时间 O(26n) = O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3389.%20Minimum%20Operations%20to%20Make%20Character%20Frequencies%20Equal
class SolutionV1:
  def makeStringGood(self, s: str) -> int:
    count = [0] * 26
    for c in s:
      count[ord(c) - ord('a')] += 1
    return min(self._getMinOperations(count, target)
               for target in range(1, max(count) + 1))

  def _getMinOperations(self, count: list[int], target: int) -> int:
    # dp[i] represents the minimum number of operations to make the frequency of
    # (i..25)-th (0-indexed) letters equal to `target`.
    dp = [0] * 27

    for i in range(25, -1, -1):
      # 1. Delete all the i-th letters.
      deleteAllToZero = count[i]
      # 2. Insert/delete the i-th letters to have `target` number of letters.
      deleteOrInsertToTarget = abs(target - count[i])
      # 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
      dp[i] = min(deleteAllToZero, deleteOrInsertToTarget) + dp[i + 1]
      if i + 1 < 26 and count[i + 1] < target:
        # 2. 样例 1 中的一步  target=1, count[25]=0, i=24 → nextDeficit=1。
        nextDeficit = target - count[i + 1]
        # Make the frequency of the i-th letter equal to the `target` or 0.
        needToChange = count[i] if count[i] <= target else count[i] - target
        changeToTarget = (
            # 3. Change all the i-th letters to the next letter and then
            # insert the remaining deficit for the next letter.
            needToChange + (nextDeficit - needToChange) if nextDeficit > needToChange
            # 4. Change `nextDeficit` i-th letters to the next letter and
            # then delete the remaining i-th letters.
            else nextDeficit + (needToChange - nextDeficit)
        )
        dp[i] = min(dp[i], changeToTarget + dp[i + 2])

    # 3. 需要交出的状态是 dp[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[0]

# 解法 2 · 优化前
# 1. 统计 $s$ 每种字母的个数，记到一个长为 $26$ 的 $cnt$ 数组中。 2. 设 $m = max(cnt)$。枚举每种字母都变成 $target$，其中 $target=0,1,2,\ldots,m$。 3. 每种字母的个数要么变成 $0$，要么变成 $target$。 4. 分析性质（下文细说），发现需要写一个线性 DP，决策： 1. 当前字母的个数单独变成 $0$ 或者 $target$； 2. 当前字母和下一个字母的个数一起考虑，变成 $0$ 或者 $target$。 比如 a 出现了 $6$ 次，b 出现了 $2$ 次，$target = 3$。 - 如果 $6$ 和 $2$ 都单独变成 $3$（使用操作一和操作二），那么需要操作 $(6-3)+(3-2)=4$ 次。
# 时间复杂度：O(n／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/428/d/README.md
class SolutionV2:
    def makeStringGood(self, s: str) -> int:
        cnt = Counter(s)
        cnt = [cnt[c] for c in ascii_lowercase]

        ans = len(s)  # target = 0 时的答案
        f = [0] * 27
        for target in range(1, max(cnt) + 1):
            # 1. 写入 f[25] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[25] = min(cnt[25], abs(cnt[25] - target))
            for i in range(24, -1, -1):
                x, y = cnt[i], cnt[i + 1]
                # 单独操作 x（变成 target 或 0）
                f[i] = f[i + 1] + min(x, abs(x - target))
                # x 变成 target 或 0，y 变成 target
                if y < target:  # 只有当 y 需要变大时，才去执行第三种操作
                    t = target if x > target else 0
                    # 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = min(f[i], f[i + 2] + max(x - t, target - y))
            ans = min(ans, f[0])
        return ans

Solution = SolutionV1



# 解法 3 · 频数表, 动态规划
# 与首解相比，省去递归调用。 完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。
# 时间 O(26 * n)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-make-character-frequencies-equal.cpp
# Time:  O(26 * n)
# Space: O(26)

# freq table, dp
class SolutionV3(object):
    def makeStringGood(self, s):
        """
        :type s: str
        :rtype: int
        """
        cnt = [0]*26
        for x in s:
            cnt[ord(x)-ord('a')] += 1
        result = len(s)
        for f in range(min(x for x in cnt if x), max(cnt)+1):
            # dp1: min number of the last one of the operations is insert
            # dp2: min number of the last one of the operations is delete
            dp1 = dp2 = 0
            for i in range(26):
                if not cnt[i]:
                    continue
                if cnt[i] >= f:
                    new_dp1 = len(s)
                    new_dp2 = min(dp1, dp2)+(cnt[i]-f)
                else:
                    free = (cnt[i-1]-f if cnt[i-1] >= f else cnt[i-1]) if i-1 >= 0 else 0
                    new_dp1 = min(min(dp1, dp2)+(f-cnt[i]), dp2+max((f-cnt[i])-free, 0))
                    new_dp2 = min(dp1, dp2)+cnt[i]
                dp1, dp2 = new_dp1, new_dp2
            # result 是滚动维护的历史最小值。新候选 dp1, dp2 不能改进时保留原值。
            result = min(result, dp1, dp2)
        return result
