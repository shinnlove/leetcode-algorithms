# LeetCode 681 · 最近时刻 / Next Closest Time · Medium
# 配套笔记  ../LT_0681_回溯_最近时刻.md
# 手算样例 1（参数列表 → 参考结果）  ["19:34"] → "19:39"
# 自测  从 23:59 出发，为什么可以返回 22:22？如果输入 11:11，下一次合法时刻相隔多久？
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1684
# https://leetcode.cn/problems/next-closest-time/
# 按位进位与有序查找、逐分钟枚举并检查可用数字、DFS 枚举四位数字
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

# 解法 1 · 按位进位与有序查找
# 从分钟个位开始向左尝试进位。在当前位找出严格更大且不超过上限的最小可用数字，一旦找到即可返回。
# 如果找不到，就把该位重置为最小可用数字，继续尝试高一位。保留的高位越多，时间增量就越小。四位都无法增大时，结果落在次日。
# bisect_right 跳过相等的数字。排序后冒号位于下标 4，因此 next 等于 4 时已没有更大数字。
# 时间 O(1)，辅助空间 O(1)。最多处理四个数位。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
class SolutionV1:
  def nextClosestTime(self, time: str) -> str:
    # 样例 1 中的一步  time="19:34" → ans=["1","9",":","3","4"]。
    ans = list(time)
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

    # 小时十位为 2 时，小时个位最多取 3，避免构造出 24 点。
    ans[1] = nextClosest(ans[1], '3' if ans[0] == '2' else '9')
    if time[1] < ans[1]:
      return ''.join(ans)

    ans[0] = nextClosest(ans[0], '2')
    return ''.join(ans)

# 解法 2 · 逐分钟枚举并检查可用数字
# 从下一分钟开始检查，每次对 1440 取模以处理跨天。第一个四位数字都可用的时刻就是答案。即使只有一个数字可用，次日同一时刻也必定满足条件。
# 比较两个字符集合。冒号两边都有，同一个数字可反复使用，因此只需判断子集关系。
# 时间 O(1)，辅助空间 O(1)。最多检查 1440 个时刻。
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



# 解法 3 · DFS 枚举四位数字
# 每一位都可从原有的数字中重复选取。若有 d 个不同数字，就有 d⁴ 个四位串，其中一部分时分非法。
# 把合法时刻换算成分钟，只保留当天严格晚于当前时刻且间隔最小的候选。若找不到，就用最小数字填满四位，得到次日最早的时刻。
# 时间 O(1)，辅助空间 O(1)。最多检查 4⁴ 个候选，递归只填四位。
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
