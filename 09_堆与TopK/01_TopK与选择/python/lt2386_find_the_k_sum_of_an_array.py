# LeetCode 2386 · 找出数组的第 K 大和 / Find the K-Sum of an Array · Hard
# 配套笔记  ../LT_2386_堆与TopK_找出数组的第_K_大和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,4,-2],5] → 2
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1681
# https://leetcode.cn/problems/find-the-k-sum-of-an-array/
# 优先队列（小根堆）、二分答案 + 暴搜
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2386.Find%20the%20K-Sum%20of%20an%20Array/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/307/d/README.md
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

# 解法 1 · 优先队列（小根堆）
# 子序列和的第 $k$ 大。最大和 $mx$ 是全体正数之和，其余和等于 $mx$ 减去某段绝对值子序列。 $n ≤ 10^5$ 且 $k ≤ 2000$，不能枚举 $2^n$。 把绝对值排序后，用小根堆按不降顺序展开子序列和：每次弹出 $(s,i)$，再压入「加上 $nums[i]$」与「用 $nums[i]$ 替换 $nums[i-1]$」。第 $k-1$ 次弹出后堆顶即第 $k$ 小的减去量。
# 时间复杂度 O(n log n + k log k)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2386.Find%20the%20K-Sum%20of%20an%20Array/README.md
class SolutionV1:
    def kSum(self, nums: list[int], k: int) -> int:
        mx = 0
        for i, x in enumerate(nums):
            if x > 0:
                # 1. 样例 1 中的一步  mx=0, x=2 → mx=2。
                mx += x
            else:
                nums[i] = -x
        # 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        h = [(0, 0)]
        for _ in range(k - 1):
            s, i = heappop(h)
            if i < len(nums):
                heappush(h, (s + nums[i], i + 1))
                if i:
                    heappush(h, (s + nums[i] - nums[i - 1], i + 1))
        return mx - h[0][0]

# 解法 2 · 二分答案 + 暴搜
# 计算 $nums$ 中所有非负数的和，记作 $sum$。 $nums$ 的任意一个子序列的元素和，都等价于从 $sum$ 中减去某些非负数 / 加上某些负数得到。 例如 $nums=[1,2,3,-4]$，其非负数的和为 $1+2+3=6$，我们可以从 $6$ 中减去 $2$ 得到 $nums$ 的子序列 $[1,3]$ 的和 $1+3=4$，也可以把 $6$ 和 $-4$ 相加，得到 $nums$ 的子序列 $[1,2,3,-4]$ 的和 $2$。 注意到，「减去非负数」和「加上负数」都相当于减去 $|nums[i]|$。 $sum$ 减去的数越小，$nums$ 的子序列和就越大。 现在要解决的问题是： - 把每个 $nums[i]$ 取绝对值后，$nums$ 的第 $k$ 小的子序列和是多少？ 1. 二分原理 2. 子集型回溯 二分答案，设当前二分的值为 $sumLimit$。
# 时间复杂度：O(nlog n + klog U)，其中 n 为 nums 的长度，U=Σ\limits_{i=0}^{n-1}／nums[i]／。注意 check 的时间复杂度取决于递归中 `cnt++` 的次数，这不超过 k-1。 空间复杂度：O(min(k,n))。空间复杂度取决于递归的栈开销，我们至多递归 min(k,n) 层。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/307/d/README.md
class SolutionV2:
    def kSum(self, nums: List[int], k: int) -> int:
        s = 0
        for i, x in enumerate(nums):
            if x >= 0:
                # 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                s += x
            else:
                nums[i] = -x
        # 2. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()

        def check(sum_limit: int) -> bool:
            cnt = 1  # 空子序列算一个
            def dfs(i: int, s: int) -> None:
                nonlocal cnt
                if cnt == k or i == len(nums) or s + nums[i] > sum_limit:
                    return
                cnt += 1  # s + nums[i] <= sum_limit
                dfs(i + 1, s + nums[i])  # 选
                dfs(i + 1, s)  # 不选
            dfs(0, 0)
            return cnt == k  # 找到 k 个元素和不超过 sum_limit 的子序列
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return s - bisect_left(range(sum(nums)), True, key=check)

Solution = SolutionV1
