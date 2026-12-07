# LeetCode 681 · 最近时刻 / Next Closest Time · Medium
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1684
# https://leetcode.cn/problems/next-closest-time/
# 二分查找、排序、哈希集合
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-closest-time.cpp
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

# 解法 1 · 二分查找、排序
# 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
class SolutionV1:
  def nextClosestTime(self, time: str) -> str:
    ans = list(time)
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    digits = sorted(ans)

    def nextClosest(digit: str, limit: str) -> str:
      # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
      next = bisect_right(digits, digit)
      return digits[0] if next == 4 or digits[next] > limit else digits[next]

    ans[4] = nextClosest(ans[4], '9')
    if time[4] < ans[4]:
      return ''.join(ans)

    ans[3] = nextClosest(ans[3], '5')
    if time[3] < ans[3]:
      return ''.join(ans)

    ans[1] = nextClosest(ans[1], '3' if ans[0] == '2' else '9')
    if time[1] < ans[1]:
      return ''.join(ans)

    ans[0] = nextClosest(ans[0], '2')
    return ''.join(ans)

# 解法 2 · 哈希集合
# 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-closest-time.cpp
# Time:  O(1)
# Space: O(1)

class SolutionV2(object):
    def nextClosestTime(self, time):
        """
        :type time: str
        :rtype: str
        """
        h, m = time.split(":")
        curr = int(h) * 60 + int(m)
        result = None
        for i in range(curr+1, curr+1441):
            t = i % 1440
            h, m = t // 60, t % 60
            result = "%02d:%02d" % (h, m)
            if set(result) <= set(time):
                break
        return result

Solution = SolutionV1



# 解法 3 · DFS
# 用当前时刻出现过的数字组成下一个最近合法时间，可跨天。四个数字全排列只有 $4^4$ 种，可全部生成。 DFS 填四位并校验时分合法，换成分钟后取严格大于当前时刻的最小者；若没有，则用最小数字组成的时刻，表示次日最早。
# 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0681.Next%20Closest%20Time/README.md
class SolutionV3:
    def nextClosestTime(self, time: str) -> str:
        def check(t):
            h, m = int(t[:2]), int(t[2:])
            return 0 <= h < 24 and 0 <= m < 60

        def dfs(curr):
            if len(curr) == 4:
                if not check(curr):
                    return
                nonlocal ans, d
                p = int(curr[:2]) * 60 + int(curr[2:])
                if t < p < t + d:
                    d = p - t
                    ans = curr[:2] + ':' + curr[2:]
                return
            for c in s:
                dfs(curr + c)

        s = {c for c in time if c != ':'}
        t = int(time[:2]) * 60 + int(time[3:])
        d = inf
        ans = None
        dfs('')
        if ans is None:
            mi = min(int(c) for c in s)
            ans = f'{mi}{mi}:{mi}{mi}'
        return ans
