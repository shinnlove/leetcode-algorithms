# LeetCode 4012 · 统计每个班次结束后的未完成任务数 / Count of Unfinished Tasks After Each Shift · Medium
# 配套笔记  ../LT_4012_二分查找_统计每个班次结束后的未完成任务数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,4],[9,1,4]] → [0,2,1]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1672
# https://leetcode.cn/problems/count-of-unfinished-tasks-after-each-shift/
# 前缀和 + 二分查找、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/4000-4099/4012.Count%20of%20Unfinished%20Tasks%20After%20Each%20Shift/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/513/c/README.md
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

# 解法 1 · 前缀和 + 二分查找
# 班次依次消耗循环任务队列。若每个班次都从当前任务线性向后模拟， $n$ 与 $m$ 相乘可能偏大。 任务耗时的前缀和单调，剩余工时还能再完成到哪一项可以二分定位。先用前缀和回答「从某任务之后再做若干完整任务」的耗时，再按班次更新当前下标与已做完的部分工时。 当剩余时间足够清空整段队列时，指针回到队首，该班次结束时未完成数为 $0$。
# 时间复杂度 O((m + n) log m)，空间复杂度 O(m)。其中 m 和 n 分别是数组 tasks 和 shifts 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/4000-4099/4012.Count%20of%20Unfinished%20Tasks%20After%20Each%20Shift/README.md
class SolutionV1:
    def countTasks(self, tasks: list[int], shifts: list[int]) -> list[int]:
        m, n = len(tasks), len(shifts)
        s = list(accumulate(tasks, initial=0))
        # 1. 样例 1 中的一步  n=3 → ans=[0,0,0]。
        ans = [0] * n
        i = cur = 0
        for j in range(n):
            if shifts[j] < tasks[i] - cur:
                # 2. 本轮对 cur 的贡献是 shifts[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                cur += shifts[j]
                ans[j] = m - i
            else:
                t = shifts[j] - (tasks[i] - cur)
                if t >= s[-1] - s[i + 1]:
                    i = cur = 0
                else:
                    l, r = i + 1, m
                    while l < r:
                        # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        mid = (l + r) >> 1
                        if t < s[mid + 1] - s[i + 1]:
                            # 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                            r = mid
                        else:
                            l = mid + 1
                    cur = t - (s[l] - s[i + 1])
                    i = l
                    ans[j] = m - i
        return ans

# 解法 2 · 二分查找
# 从时刻 $0$ 开始计时，设当前累计时间为 $t$。如何快速计算 $t$ 时间内可以完成多少个任务？ 例如 $tasks = [2,3,4]$，其前缀和数组为 $s = [2,5,9]$。 由于 $tasks$ 中的数都是非负数，所以 $s$ 是递增的。我们可以在有序数组 $s$ 中二分查找最后一个 $≤ t$ 的数的下标 $k$，那么已完成的任务下标为 $[0,k]$，未完成的任务下标为 $[k+1,n-1]$，这有 $n-k-1$ 个。关于二分查找的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 代码实现时，可以改成在 $s$ 中二分查找第一个 $> t$ 的数的下标 $k' = k+1$，那么未完成的任务数为 $n-k'$ 个。 如果 $k' = n$，则重置累计时间 $t = 0$。
# 时间复杂度：O(n + mlog n)，其中 n 是 tasks 的长度，m 是 shifts 的长度。 空间复杂度：O(n) 或 O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/513/c/README.md
class SolutionV2:
    def countTasks(self, tasks: list[int], shifts: list[int]) -> list[int]:
        n = len(tasks)
        # 原地计算 tasks 的前缀和
        for i in range(1, n):
            tasks[i] += tasks[i - 1]

        t = 0
        for i, shift in enumerate(shifts):
            t += shift
            if t >= tasks[-1]:  # 完成所有任务
                t = 0
                shifts[i] = 0
            else:
                # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                shifts[i] = n - bisect_right(tasks, t)
        return shifts

Solution = SolutionV1
