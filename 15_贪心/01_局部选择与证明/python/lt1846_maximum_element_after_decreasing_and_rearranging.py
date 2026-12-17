# LeetCode 1846 · 减小和重新排列数组后的最大元素 / Maximum Element After Decreasing and Rearranging · Medium
# 配套笔记  ../LT_1846_贪心_减小和重新排列数组后的最大元素.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,1,2,1]] → 2
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1023
# https://leetcode.cn/problems/maximum-element-after-decreasing-and-rearranging/
# 排序 + 贪心、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1846.Maximum%20Element%20After%20Decreasing%20and%20Rearranging/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/51/c/1846.md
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

# 解法 1 · 排序 + 贪心
# 可任意重排并把元素减小（不可增大），要求首项为 $1$ 且相邻差的绝对值不超过 $1$，同时最大化最大值。增大被禁止，故应尽量少减。 排序后令首项为 $1$，其后每一项至多比前一项大 $1$，超过则削到 $arr[i-1]+1$。这样在满足约束的前提下保留了尽可能大的递增序列，末项即为答案。 我们先对数组进行排序，然后将数组的第一个元素设置为 $1$。 接下来，我们从第二个元素开始遍历数组，如果当前元素与前一个元素的差值大于 $1$，我们就贪心地将当前元素减小为前一个元素加 $1$。 最后，我们返回数组中最后一个元素的值。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1846.Maximum%20Element%20After%20Decreasing%20and%20Rearranging/README.md
class SolutionV1:
    def maximumElementAfterDecrementingAndRearranging(self, arr: list[int]) -> int:
        # 1. 先确定 arr 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        arr.sort()
        arr[0] = 1
        for i in range(1, len(arr)):
            # 2. 样例 1 中的一步  i=1, arr[1]=1, arr[0]=1 → arr[1]=1。
            arr[i] = min(arr[i], arr[i - 1] + 1)
        return arr[-1]

# 解法 2 · 逐项维护状态
# - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $arr$ 的长度。瓶颈在排序上。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 对于最终序列，从左到右看，从 $1$ 开始，每次至多增加 $1$，所以答案至多为 $n$。 这意味着，原数组 $arr$ 中的大于 $n$ 的数都要减小到 $≤ n$。所以 $≥ n$ 的数可以视作 $n$。这样我们就可以用 $O(n)$ 的计数排序了。 设 $cnt[x]$ 为 $arr$ 中的 $x$ 的个数。 和写法一一样，从小到大遍历。例如现在遍历完了所有 $≤ 4$ 的数，得到的最大值为 $2$。继续遍历： - 如果 $cnt[5] = 2$，新的最大值是多少？第一个 $5$ 减小为 $3$，第二个 $5$ 减小为 $4$，所以新的最大值为 $4$。
# 时间复杂度：O(n)，其中 n 是 arr 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/51/c/1846.md
class SolutionV2:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:
        n = len(arr)
        cnt = [0] * (n + 1)
        for x in arr:
            # cnt 以 min(x, n) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[min(x, n)] += 1

        ans = 0
        for x in range(1, n + 1):
            ans = min(ans + cnt[x], x)
        return ans

Solution = SolutionV1
