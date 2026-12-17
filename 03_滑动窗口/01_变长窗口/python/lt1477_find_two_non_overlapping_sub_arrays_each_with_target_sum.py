# LeetCode 1477 · 找两个和为目标值且不重叠的子数组 / Find Two Non-overlapping Sub-arrays Each With Target Sum · Medium
# 配套笔记  ../LT_1477_滑动窗口_找两个和为目标值且不重叠的子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,2,4,3],3] → 2
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #777
# https://leetcode.cn/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/
# 哈希表 + 前缀和 + 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1477.Find%20Two%20Non-overlapping%20Sub-arrays%20Each%20With%20Target%20Sum/README.md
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

# 解法 1 · 哈希表 + 前缀和 + 动态规划
# 最直接的做法是枚举所有和为 $target$ 的子数组，再两两检查是否重叠并取长度和的最小值。 $n ≤ 10^5$，子数组数量达到平方级，无法通过。 选定右段之后，左段必须完全落在它左侧的前缀里，而且我们只关心那段前缀中最短的合法子数组。这要求我们在扫描过程中随时能回答「前缀里的最短合法段」。 数组元素均为正整数，前缀和严格递增，每个前缀和只对应一个位置。因此用哈希表记下前缀和出现的下标后，就能在常数时间定位以当前位置结尾、和为 $target$ 的区间 $[j+1,i]$。 于是从左到右维护 $f[i]$：前 $i$ 个元素中和为 $target$ 的最短子数组长度。每当找到 $[j+1,i]$，就用 $f[j]$ 与当前长度相加更新答案，再令 $f[i]=min(f[i-1], i-j)$。左段始终取自当前段之前，两段自然不重叠。 我们用哈希表 $d$ 记录每个前缀和出现的位置，初始时 $d[0]=0$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1477.Find%20Two%20Non-overlapping%20Sub-arrays%20Each%20With%20Target%20Sum/README.md
class SolutionV1:
    def minSumOfLengths(self, arr: list[int], target: int) -> int:
        d = {0: 0}
        s, n = 0, len(arr)
        # 1. 样例 1 中的一步  n=5 → f=[inf,inf,inf,inf,inf,inf]。
        f = [inf] * (n + 1)
        ans = inf
        for i, v in enumerate(arr, 1):
            # 2. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            f[i] = f[i - 1]
            if s - target in d:
                j = d[s - target]
                # 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i] = min(f[i], i - j)
                ans = min(ans, f[j] + i - j)
            d[s] = i
        return -1 if ans > n else ans

Solution = SolutionV1



# 解法 2 · 动态规划、前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-two-non-overlapping-sub-arrays-each-with-target-sum.cpp
# Time:  O(n)
# Space: O(n)

class SolutionV2(object):
    def minSumOfLengths(self, arr, target):
        """
        :type arr: List[int]
        :type target: int
        :rtype: int
        """
        prefix, dp = {0: -1}, [0]*len(arr)  # dp[i], min len of target subarray until i
        result = min_len = float("inf")
        accu = 0
        for right in range(len(arr)):
            accu += arr[right]
            prefix[accu] = right
            if accu-target in prefix:
                left = prefix[accu-target]
                # 1. min_len 是滚动维护的历史最小值。新候选 right-left 不能改进时保留原值。
                min_len = min(min_len, right-left)
                if left != -1:
                    # 2. result 是滚动维护的历史最小值。新候选 dp[left] + (right-left) 不能改进时保留原值。
                    result = min(result, dp[left] + (right-left))
            dp[right] = min_len
        return result if result != float("inf") else -1
