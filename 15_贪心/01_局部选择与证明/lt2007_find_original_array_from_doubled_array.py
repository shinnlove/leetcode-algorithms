# LeetCode 2007 · 从双倍数组中还原原数组 / Find Original Array From Doubled Array · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #820
# https://leetcode.cn/problems/find-original-array-from-doubled-array/
# 排序、BFS、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2007.Find%20Original%20Array%20From%20Doubled%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2007.%20Find%20Original%20Array%20From%20Doubled%20Array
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

# 解法 1 · 排序
# $n ≤ 10^5$，不能对每个元素再线性查找其两倍。若 `changed` 可由某数组翻倍得到，则其中最小者必属于原数组：更小的「一半」不存在。 排序后从小到大消费：每次把 $x$ 配给尚存的 $2x$。计数器记录剩余次数，已配对的 $x$ 跳过。 若某次 $2x$ 不足，则无法还原。零与重复值由计数器一并处理。 我们注意到，如果数组 `changed` 是一个双倍数组，那么数组 `changed` 中最小的元素也一定是原数组中的元素，因此，我们可以先对数组 `changed` 进行排序，然后以第一个元素作为起点，从小到大遍历数组 `changed`。 我们使用一个哈希表或数组 $cnt$ 来统计数组 `changed` 中每个元素的出现次数。对于数组 `changed` 中的每个元素 $x$，我们首先检查 $x$ 是否存在于 $cnt$ 中。如果不存在，我们直接跳过这个元素。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 changed 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2007.Find%20Original%20Array%20From%20Doubled%20Array/README.md
class SolutionV1:
    def findOriginalArray(self, changed: list[int]) -> list[int]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        changed.sort()
        cnt = Counter(changed)
        ans = []
        for x in changed:
            if cnt[x] == 0:
                continue
            cnt[x] -= 1
            if cnt[x << 1] <= 0:
                return []
            cnt[x << 1] -= 1
            ans.append(x)
        return ans

# 解法 2 · BFS、排序
# 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2007.%20Find%20Original%20Array%20From%20Doubled%20Array
class SolutionV2:
  def findOriginalArray(self, changed: list[int]) -> list[int]:
    ans = []
    q = collections.deque()

    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    for num in sorted(changed):
      if q and num == q[0]:
        # 从队首取出待扩展状态；新发现的状态从队尾加入。
        q.popleft()
      else:
        q.append(num * 2)
        ans.append(num)

    return [] if q else ans

Solution = SolutionV1
