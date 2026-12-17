# LeetCode 2747 · 统计没有收到请求的服务器数目 / Count Zero Request Servers · Medium
# 配套笔记  ../LT_2747_高级查询数据结构_统计没有收到请求的服务器数目.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[1,3],[2,6],[1,5]],5,[10,11]] → [1,2]
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1550
# https://leetcode.cn/problems/count-zero-request-servers/
# 离线查询 + 排序 + 双指针、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2747.Count%20Zero%20Request%20Servers/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2747.%20Count%20Zero%20Request%20Servers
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

# 解法 1 · 离线查询 + 排序 + 双指针
# 对每个时刻 $q$，统计在 $[q-x,q]$ 内没有日志的服务器数。在线对每个询问扫日志是 $O(qm)$。 询问离线按右端点排序，日志按时间排序。双指针把落入窗口的日志加入计数器、把过期的删去，窗口内出现过的服务器种类数用哈希表维护，答案为 $n$ 减该种类数。
# 时间复杂度 O(l log l + m log m + n)，空间复杂度 O(l + m)。其中 l 和 n 分别是数组 logs 的长度和服务器的数量，而 m 是数组 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2747.Count%20Zero%20Request%20Servers/README.md
class SolutionV1:
    def countServers(
        self, n: int, logs: list[list[int]], x: int, queries: list[int]
    ) -> list[int]:
        cnt = Counter()
        # 样例 1 中的一步  logs=[[1,3],[2,6],[1,5]] → logs=[[1,3],[1,5],[2,6]]。
        logs.sort(key=lambda x: x[1])
        ans = [0] * len(queries)
        j = k = 0
        for r, i in sorted(zip(queries, count())):
            l = r - x
            while k < len(logs) and logs[k][1] <= r:
                cnt[logs[k][0]] += 1
                k += 1
            while j < len(logs) and logs[j][1] < l:
                cnt[logs[j][0]] -= 1
                if cnt[logs[j][0]] == 0:
                    cnt.pop(logs[j][0])
                j += 1
            ans[i] = n - len(cnt)
        return ans

# 解法 2 · 排序
# 时间 O(sort(n) + sort(q) + qlog n)，空间 O(n + q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2747.%20Count%20Zero%20Request%20Servers
from dataclasses import dataclass


@dataclass(frozen=True)
class IndexedQueryV2:
  queryIndex: int
  query: int

  def __iter__(self):
    yield self.queryIndex
    yield self.query


class SolutionV2:
  def countServers(
      self,
      n: int,
      logs: list[list[int]],
      x: int,
      queries: list[int],
  ) -> list[int]:
    ans = [0] * len(queries)
    count = [0] * (n + 1)

    logs.sort(key=lambda x: x[1])

    i = 0
    j = 0
    servers = 0

    # For each query, we care about logs[i..j].
    for queryIndex, query in sorted([IndexedQueryV2(i, query)
                                     for i, query in enumerate(queries)],
                                    key=lambda x: x.query):
      while j < len(logs) and logs[j][1] <= query:
        count[logs[j][0]] += 1
        if count[logs[j][0]] == 1:
          servers += 1
        j += 1
      while i < len(logs) and logs[i][1] < query - x:
        count[logs[i][0]] -= 1
        if count[logs[i][0]] == 0:
          servers -= 1
        i += 1
      ans[queryIndex] = n - servers

    return ans

Solution = SolutionV1
