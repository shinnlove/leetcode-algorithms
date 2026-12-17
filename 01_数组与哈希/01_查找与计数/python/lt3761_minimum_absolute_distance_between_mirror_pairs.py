# LeetCode 3761 · 镜像对之间最小绝对距离 / Minimum Absolute Distance Between Mirror Pairs · Medium
# 配套笔记  ../LT_3761_数组与哈希_镜像对之间最小绝对距离.md
# 手算样例 1（参数列表 → 参考结果）  [[12,21,45,33,54]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #974
# https://leetcode.cn/problems/minimum-absolute-distance-between-mirror-pairs/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3761.Minimum%20Absolute%20Distance%20Between%20Mirror%20Pairs/README.md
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

# 解法 1 · 哈希表
# 镜像对要求 $reverse(nums[i])=nums[j]$。最近的 $j$ 一定来自该反转值最近一次出现的位置，从左到右扫描并用哈希表记下 $reverse(x)$ 的最后下标即可。 我们可以用一个哈希表 $pos$ 来记录每个反转后的数字最后一次出现的位置。 我们首先初始化答案 $ans = n + 1$，其中 $n$ 是数组 $nums$ 的长度。 接下来，遍历数组 $nums$，对于每个下标 $i$ 和对应的数字 $x = nums[i]$，如果 $pos$ 中存在键 $x$，则说明存在一个下标 $j$ 满足 $nums[j]$ 反转后等于 $x$，此时我们更新答案为 $min(ans, i - pos[x])$。然后，我们将 $pos[reverse(x)]$ 更新为 $i$。继续这个过程直到遍历完整个数组。 最后，如果答案 $ans$ 仍然等于 $n + 1$，则说明不存在镜像对，我们返回 $-1$；否则，返回答案 $ans$。
# 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 是数组 nums 的长度，而 M 是数组中数字的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3761.Minimum%20Absolute%20Distance%20Between%20Mirror%20Pairs/README.md
class SolutionV1:
    def minMirrorPairDistance(self, nums: list[int]) -> int:
        def reverse(x: int) -> int:
            y = 0
            while x:
                # 1. 样例 1 中的一步  x=12 → v=2。
                v = x % 10
                y = y * 10 + v
                x //= 10
            return y

        pos = {}
        ans = inf
        for i, x in enumerate(nums):
            if x in pos:
                # 2. ans 是滚动维护的历史最小值。新候选 i - pos[x] 不能改进时保留原值。
                ans = min(ans, i - pos[x])
            pos[reverse(x)] = i
        return -1 if ans == inf else ans

Solution = SolutionV1



# 解法 2 · 省去反转顺序、递归调用的实现
# 与首解相比，省去反转顺序、递归调用。 完整实现位于本题的 Python 文件。返回处 `return ans if ans < inf else -1` 给出了这一版最终取值的位置。
# 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)。反转一个数字需要 O(log U) 时间。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/478/c/README.md
class SolutionV2:
    def minMirrorPairDistance(self, nums: List[int]) -> int:
        last_index = {}
        ans = inf

        for j, x in enumerate(nums):
            if x in last_index:
                # ans 是滚动维护的历史最小值。新候选 j - last_index[x] 不能改进时保留原值。
                ans = min(ans, j - last_index[x])

            # 计算 reverse(x)，不用字符串
            rev = 0
            while x > 0:
                x, d = divmod(x, 10)
                rev = rev * 10 + d
            last_index[rev] = j

        return ans if ans < inf else -1
