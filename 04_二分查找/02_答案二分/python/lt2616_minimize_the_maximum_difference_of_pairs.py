# LeetCode 2616 · 最小化数对的最大差值 / Minimize the Maximum Difference of Pairs · Medium
# 配套笔记  ../LT_2616_二分查找_最小化数对的最大差值.md
# 手算样例 1（参数列表 → 参考结果）  [[10,1,2,7,1,3],2] → 1
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #594
# https://leetcode.cn/problems/minimize-the-maximum-difference-of-pairs/
# 二分查找 + 贪心、贪心 + 动态规划 (自顶向下) (May Exceed Time Limit)、贪心 + 动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2616.Minimize%20the%20Maximum%20Difference%20of%20Pairs/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimize-the-maximum-difference-of-pairs.md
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

# 解法 1 · 二分查找 + 贪心
# 要选 $p$ 对不相交下标，最小化各对差值的最大值。搜索配对方案组合数过大； $n ≤ 10^5$ 需要多项式做法。 最大差值 $x$ 单调：能在上限 $x$ 下凑满 $p$ 对，则更大上限也可。排序后相邻更可能配对，从左到右能配则立刻配，以免占用后面的位置。 对 $x$ 二分，用该贪心检验能否选出 $p$ 对。 我们注意到，最大差值具备单调性，即如果最大差值 $x$ 满足条件，那么 $x-1$ 也一定满足条件。因此我们可以使用二分查找的方法，找到最小的满足条件的最大差值。 我们可以将数组 $nums$ 排序，然后枚举最大差值 $x$，判断是否存在 $p$ 个下标对，每个下标对对应数值取差值的最大值不超过 $x$。如果存在，那么我们就可以将 $x$ 减小，否则我们就将 $x$ 增大。 判断是否存在 $p$ 个下标对，每个下标对对应数值取差值的最大值不超过 $x$，可以使用贪心的方法。
# 时间复杂度 O(n(log n + log m))，空间复杂度 O(1)。其中 n 是数组 nums 的长度，而 m 是数组 nums 中的最大值与最小值的差值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2616.Minimize%20the%20Maximum%20Difference%20of%20Pairs/README.md
class SolutionV1:
    def minimizeMax(self, nums: list[int], p: int) -> int:
        def check(diff: int) -> bool:
            cnt = i = 0
            while i < len(nums) - 1:
                if nums[i + 1] - nums[i] <= diff:
                    # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    i += 2
                else:
                    # 2. 样例 1 中的一步  i=4 → i=5。
                    i += 1
            return cnt >= p

        # 3. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(nums[-1] - nums[0] + 1), True, key=check)

# 解法 2 · 贪心 + 动态规划 (自顶向下) (May Exceed Time Limit)
# To minimize the maximum difference among `p` pairs, we first sort the array. After sorting, optimal pairs are always adjacent elements because non-adjacent pairs would have larger differences. The problem becomes selecting `p` non-overlapping adjacent pairs to minimize the largest difference. This is a classic DP problem: at each position, we decide whether to pair the current element with the next one (taking them both) or…
# 时间: O(n * p) 空间: O(n * p)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimize-the-maximum-difference-of-pairs.md
class SolutionV2:
    def minimizeMax(self, nums: List[int], p: int) -> int:
        n = len(nums)
        # 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()
        dp = {}

        def dfs(i, pairs):
            if pairs == p:
                return 0
            if i >= n - 1:
                return float('inf')
            if (i, pairs) in dp:
                return dp[(i, pairs)]

            take = max(nums[i + 1] - nums[i], dfs(i + 2, pairs + 1))
            skip = dfs(i + 1, pairs)
            # 2. 写入 dp[(i, pairs)] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[(i, pairs)] = min(take, skip)
            return dp[(i, pairs)]

        return dfs(0, 0)

# 解法 3 · 贪心 + 动态规划 (自底向上)
# The same logic as the top-down approach, but we fill the DP table iteratively from the end of the array backward. At each position and pair count, we compute the minimum maximum difference achievable.
# 时间: O(n * p) 空间: O(n * p)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimize-the-maximum-difference-of-pairs.md
class SolutionV3:
    def minimizeMax(self, nums: List[int], p: int) -> int:
        n = len(nums)
        # 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()

        dp = [[float('inf')] * (p + 1) for _ in range(n + 1)]
        for i in range(n + 1):
            dp[i][0] = 0

        for i in range(n - 2, -1, -1):
            for pairs in range(1, p + 1):
                take = float('inf')
                if i + 1 < n:
                    take = max(nums[i + 1] - nums[i], dp[i + 2][pairs - 1])

                skip = dp[i + 1][pairs]
                # 2. 写入 dp[i][pairs] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][pairs] = min(take, skip)

        return dp[0][p]

Solution = SolutionV1
