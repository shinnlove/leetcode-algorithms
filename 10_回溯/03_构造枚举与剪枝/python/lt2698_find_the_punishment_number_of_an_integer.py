# LeetCode 2698 · 求一个整数的惩罚数 / Find the Punishment Number of an Integer · Medium
# 配套笔记  ../LT_2698_回溯_求一个整数的惩罚数.md
# 手算样例 1（参数列表 → 参考结果）  [10] → 182
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1435
# https://leetcode.cn/problems/find-the-punishment-number-of-an-integer/
# 枚举 + DFS、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2698.Find%20the%20Punishment%20Number%20of%20an%20Integer/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2698.%20Find%20the%20Punishment%20Number%20of%20an%20Integer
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

# 解法 1 · 枚举 + DFS
# 判断 $i^2$ 的十进制能否分割成若干段其和为 $i$。 $n ≤ 1000$，平方至多 $7$ 位，分割方案有限，枚举 $i$ 再 DFS 切分即可。 从左累积当前段，超过剩余目标则剪枝；切完时目标和为 $0$ 则合法，累加该平方。
# 时间复杂度 O(n^{1 + 2 log_{10}^2})，空间复杂度 O(log n)。其中 n 为给定的正整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2698.Find%20the%20Punishment%20Number%20of%20an%20Integer/README.md
class SolutionV1:
    def punishmentNumber(self, n: int) -> int:
        def check(s: str, i: int, x: int) -> bool:
            m = len(s)
            # 1. 边界自测  令 i 恰好等于 m，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if i >= m:
                return x == 0
            y = 0
            for j in range(i, m):
                y = y * 10 + int(s[j])
                if y > x:
                    break
                if check(s, j + 1, x - y):
                    return True
            return False

        ans = 0
        for i in range(1, n + 1):
            # 2. 样例 1 中的一步  i=1 → x=1。
            x = i * i
            if check(str(x), 0, i):
                ans += x
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2698.%20Find%20the%20Punishment%20Number%20of%20an%20Integer
class SolutionV2:
  def punishmentNumber(self, n: int) -> int:
    def isPossible(
            accumulate: int, running: int, numChars: list[str],
            s: int, target: int) -> bool:
      """
      Returns True if the sum of any split of `numChars` equals to the target.
      """
      if s == len(numChars):
        return target == accumulate + running
      d = int(numChars[s])
      return (
          # Keep growing `running`.
          isPossible(accumulate, running * 10 + d, numChars, s + 1, target) or
          # Start a new `running`.
          isPossible(accumulate + running, d, numChars, s + 1, target)
      )

    return sum(i * i
               for i in range(1, n + 1)
               if isPossible(0, 0, str(i * i), 0, i))

Solution = SolutionV1



# 解法 3 · 深度优先搜索
# 以 dfs(j + 1, sum + x) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 把 $i^2$ 转成字符串 $s$，然后写一个递归，枚举 $s$ 分割出的第一个子串、第二个子串、……，把每个子串对应的整数值 $x$ 加到 $sum$ 中。 递归到终点时，如果 $sum=i$，则说明 $i$ 符合要求。 如果你不清楚怎么写这个递归，请看 回溯算法套路①子集型回溯【基础算法精讲 14】。 代码实现时，可以预处理 $[1,1000]$ 内的所有数的惩罚数。
# 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/346/c/README.md
PRE_SUMV3 = [0] * 1001
for i in range(1, 1001):
    s = str(i * i)
    n = len(s)
    def dfs(p: int, sum: int) -> bool:
        if p == n:  # 递归终点
            return sum == i  # i 符合要求
        x = 0
        for j in range(p, n):  # 枚举分割出从 s[p] 到 s[j] 的子串
            x = x * 10 + int(s[j])  # 子串对应的整数值
            if dfs(j + 1, sum + x):
                return True
        return False
    PRE_SUMV3[i] = PRE_SUMV3[i - 1] + (i * i if dfs(0, 0) else 0)

class SolutionV3:
    def punishmentNumber(self, n: int) -> int:
        return PRE_SUMV3[n]
