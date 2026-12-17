# LeetCode 2593 · 标记所有元素后数组的分数 / Find Score of an Array After Marking All Elements · Medium
# 配套笔记  ../LT_2593_堆与TopK_标记所有元素后数组的分数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3,4,5,2]] → 7
# 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
# 09_堆与TopK / 05_优先队列模拟 · 全局 #988
# https://leetcode.cn/problems/find-score-of-an-array-after-marking-all-elements/
# 优先队列（小根堆）、排序、转换 + 分组循环
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/c/README.md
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
# 反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。 小根堆按 $(\text{值},\text{下标})$ 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次。 我们用一个优先队列维护数组中未被标记的元素，队列中每一项为一个二元组 $(x, i)$，其中 $x$ 和 $i$ 分别表示数组中的元素值和下标，用一个数组 $vis$ 记录数组中的元素是否被标记。 每次从队列中取出最小的元素 $(x, i)$，我们将 $x$ 加入答案，然后标记 $i$ 位置的元素，以及 $i$ 位置的左右相邻元素，即 $i - 1$ 和 $i + 1$ 位置的元素。接下来判断堆顶元素是否被标记，如果被标记则弹出堆顶元素，直到堆顶元素未被标记，或者堆为空。 最后返回答案即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md
class SolutionV1:
    def findScore(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=6 → vis=[False,False,False,False,False,False]。
        vis = [False] * n
        q = [(x, i) for i, x in enumerate(nums)]
        heapify(q)
        ans = 0
        while q:
            x, i = heappop(q)
            # 2. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += x
            vis[i] = True
            for j in (i - 1, i + 1):
                if 0 <= j < n:
                    vis[j] = True
            while q and vis[q[0][1]]:
                heappop(q)
        return ans

# 解法 2 · 排序
# 方法一用堆动态取最小。操作顺序其实就是按 $(\text{值},\text{下标})$ 的静态序，事先排序后依次检查：未被邻域波及则计入并标记左右。避免堆的弹出循环。 我们可以创建一个下标数组 $idx$，其中 $idx[i]=i$，然后我们对数组 $idx$ 按照数组 $nums$ 中的元素值进行排序，如果元素值相同，则按照下标值进行排序。 接下来创建一个长度为 $n+2$ 的数组 $vis$，其中 $vis[i]=false$，表示数组中的元素是否被标记。 我们遍历下标数组 $idx$，对于数组中的每一个下标 $i$，如果 $vis[i + 1]$ 为 $false$，则表示 $i$ 位置的元素未被标记，我们将 $nums[i]$ 加入答案，然后标记 $i$ 位置的元素，以及 $i$ 位置的左右相邻元素，即 $i - 1$ 和 $i + 1$ 位置的元素。继续遍历下标数组 $idx$，直到遍历结束。 最后返回答案即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2593.Find%20Score%20of%20an%20Array%20After%20Marking%20All%20Elements/README.md
class SolutionV2:
    def findScore(self, nums: list[int]) -> int:
        n = len(nums)
        vis = [False] * (n + 2)
        idx = sorted(range(n), key=lambda i: (nums[i], i))
        ans = 0
        for i in idx:
            if not vis[i + 1]:
                # 本轮对 ans 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += nums[i]
                vis[i] = vis[i + 2] = True
        return ans

# 解法 3 · 转换 + 分组循环
# - 时间复杂度：$O(nlog n)$，其中 $n$ 为 $nums$ 的长度。 - 空间复杂度：$O(n)$。 把 $nums$ 视作由若干严格递减子段组成的数组。 例如示例 1 可以看成 $[2,1]+[3]+[4]+[5,2]$，示例 2 可以看成 $[2]+[3]+[5,1]+[3,2]$。 从左到右遍历 $nums$，严格递减子段的最小值 $nums[i]$ 一定可以选，因为它比 $nums[i-1]$ 小，且不会超过 $nums[i+1]$。如果等于 $nums[i+1]$，由于我们是从左到右遍历的，下标也是最小的。 $nums[i]$ 选了，那么这一段左侧的 $nums[i-2],nums[i-4],…$ 就可以一起选了（因为不能选相邻的），且 $nums[i+1]$ 不能选。 于是遍历 $nums$ 就可以算出答案了。
# 时间复杂度：O(n)，其中 n 为 nums 的长度。注意代码中的 i 只增不减，所以整个二重循环是 O(n) 的。 空间复杂度：O(1)。仅用到若干额外变量。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/100/c/README.md
class SolutionV3:
    def findScore(self, nums: List[int]) -> int:
        ans = 0
        i, n = 0, len(nums)
        while i < n:
            i0 = i
            while i + 1 < n and nums[i] > nums[i + 1]:  # 找到下坡的坡底
                i += 1
            for j in range(i, i0 - 1, -2):  # 从坡底 i 到坡顶 i0，每隔一个累加
                # 本轮对 ans 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += nums[j]
            i += 2  # i 选了 i+1 不能选
        return ans

Solution = SolutionV1
