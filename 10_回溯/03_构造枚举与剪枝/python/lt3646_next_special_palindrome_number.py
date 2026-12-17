# LeetCode 3646 · 下一个特殊回文数 / Next Special Palindrome Number · Hard
# 配套笔记  ../LT_3646_回溯_下一个特殊回文数.md
# 手算样例 1（参数列表 → 参考结果）  [2] → 22
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1995
# https://leetcode.cn/problems/next-special-palindrome-number/
# 合法数字集合与半边排列、枚举全排列、倒序贪心 + 0-1 背包
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-special-palindrome-number.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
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

# 解法 1 · 合法数字集合与半边排列
# 选定出现的数字集合后，每个数字 d 恰好出现 d 次。至多一个奇数计数可放中心，只枚举左半边的多重排列并镜像。
# 枚举 2⁹ 个数字集合并生成 P 个可行半边排列。设 L≤16，Java 单次 O(2⁹·9 + PL)，栈 O(L)。Python/C++ 预处理 O(PL + P log P)，查询 O(log P)，表 O(P)。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-special-palindrome-number.cpp
# Time:  precomputeV1: O(9 * 2^9 + 16 * p + plogp), p = len(PALINDROMESV1)
#        runtime:    O(logp)
# Space: O(p)

import bisect


# precomputeV1, bitmasks, sort, binary search
def next_permutationV1(nums, begin, end):
    def reverse(nums, begin, end):
        left, right = begin, end-1
        while left < right:
            nums[left], nums[right] = nums[right], nums[left]
            left += 1
            right -= 1

    k, l = begin-1, begin
    for i in reversed(range(begin, end-1)):
        if nums[i] < nums[i+1]:
            k = i
            break
    else:
        reverse(nums, begin, end)
        return False
    for i in reversed(range(k+1, end)):
        if nums[i] > nums[k]:
            l = i
            break
    nums[k], nums[l] = nums[l], nums[k]
    reverse(nums, k+1, end)
    return True


def precomputeV1():
    def f(mask):
        result = []
        mid = ""
        for i in range(9):
            if mask&(1<<i) == 0:
                continue
            if (i+1)%2:
                if mid:
                    return result, mid, False
                mid = str(i+1)
            result.extend([str(i+1)]*((i+1)//2))
        return result, mid, True

    result = []
    for mask in range(1, 1<<9):
        left, mid, ok = f(mask)
        if not ok:
            continue
        while True:
            s = "".join(left)
            p = s+mid+s[::-1]
            if len(p) > MAX_LENV1:
                break
            result.append(int(p))
            if not next_permutationV1(left, 0, len(left)):
                break
    # 直接重排 result 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    result.sort()
    return result


MAX_LENV1 = 16
PALINDROMESV1 = precomputeV1()
class SolutionV1(object):
    def specialPalindrome(self, n):
        """
        :type n: int
        :rtype: int
        """
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return PALINDROMESV1[bisect.bisect_right(PALINDROMESV1, n)]

# 解法 2 · 枚举全排列
# 由于 $0$ 出现 $0$ 次，不算，所以回文数由 $1$ 到 $9$ 中的数字组成。 如果回文数包含奇数，那么奇数出现奇数次，必须在回文中心放一个奇数。如果有多个奇数，无法对称放置，所以至多有一个奇数。 所以回文数由 $\{2,4,6,8\}$ 加上至多一个奇数组成，有 $2^4· 6 - 1 = 95$ 种非空组合。其中 $6$ 表示从 $5$ 种奇数中选一个，或者不选奇数。这就很少了，考虑暴力枚举。 枚举集合 $\{1,2,3,\dots,9\}$ 的至多包含一个奇数的非空子集。 对于每个子集，枚举回文数左半边的所有排列。比如子集 $\{2,3,4\}$ 生成的最小回文数是 $234434432$，保留左半边（奇数长度不含回文中心）的序列是 $[2,3,4,4]$。枚举这个序列的 47. 全排列 II，就枚举了子集 $\{2,3,4\}$ 生成的所有回文数。
# 时间复杂度：O(K· (m/2)!· m)，其中 K=10，m=log n。至多有 K 个子集，能生成长度恰好为 m 的回文串。每个子集需要 O((m/2)!) 的时间枚举排列。对于长度等于 m+1 的子集，算出最小的回文数后，就立刻结束了。最后，对于每个回文数，需要 O(m) 的时间计算（反转左半）。注：如果在回溯过程中同时计算反转后的结果，可以把 O(m) 优化为 O(1)。 空间复杂度：O(m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
ODD_MASKV2 = 0x155
DV2 = 9

# 预处理 sizeV2 数组，详细解释见视频讲解
sizeV2 = [0] * (1 << DV2)
for mask in range(1, 1 << DV2):
    t = mask & ODD_MASKV2
    if t & (t - 1):  # 至少有两个奇数
        continue
    for i in range(DV2):
        if mask >> i & 1:
            sizeV2[mask] += i + 1

class SolutionV2:
    def specialPalindrome(self, num: int) -> int:
        target_size = len(str(num))
        ans = inf
        for mask, sz in enumerate(sizeV2):
            if sz != target_size and sz != target_size + 1:
                continue

            # 构造排列 perm
            perm = []
            odd = 0
            for x in range(1, DV2 + 1):
                if mask >> (x - 1) & 1:
                    perm.extend([x] * (x // 2))
                    if x % 2:
                        odd = x

            # 枚举 perm 的所有排列 p，生成对应的回文数
            for p in permutations(perm):
                pal = 0
                for v in p:
                    pal = pal * 10 + v
                v = pal
                if odd:
                    pal = pal * 10 + odd
                # 反转 pal 的左半，拼在 pal 后面
                while v:
                    v, d = divmod(v, 10)
                    pal = pal * 10 + d
                if pal >= ans:  # 最优性剪枝：答案不可能变小
                    break
                if pal > num:  # 满足要求
                    ans = pal
                    break
        return ans

# 解法 3 · 倒序贪心 + 0-1 背包
# 不计入预处理的时间和空间。 - 时间复杂度：$O(log N)$，其中 $N=2296$。 - 空间复杂度：$O(1)$。 做法同 2048. 下一个更大的数值平衡数，我的题解。那题是从最右边开始遍历，本题是从中间开始往左遍历。 当字符串是奇数长度时，可以枚举正中间填的数字，这样逻辑就和 2048 题一样了。
# 时间复杂度：O(D^3log^2 n)，其中 D=10，log n 是 n 的十进制长度。枚举 O(Dlog n) 种把 s[i] 增大的情况，枚举 O(D) 种修改正中间数字的情况，每次需要 O(Dlog n) 的时间计算 0-1 背包。 空间复杂度：O(Dlog n)。0-1 背包需要的空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
class SolutionV3:
    # 从 a 中选一个字典序最小的、元素和等于 target 的子序列
    # a 已经从小到大排序
    # 无解返回 None
    def zeroOneKnapsack(self, a: List[int], target: int) -> Optional[List[int]]:
        n = len(a)
        f = [[False] * (target + 1) for _ in range(n + 1)]
        f[n][0] = True

        # 倒着 DP，这样后面可以正着（从小到大）选
        for i in range(n - 1, -1, -1):
            v = a[i]
            for j in range(target + 1):
                if j < v:
                    f[i][j] = f[i + 1][j]
                else:
                    f[i][j] = f[i + 1][j] or f[i + 1][j - v]

        if not f[0][target]:
            return None

        ans = []
        j = target
        for i, v in enumerate(a):
            if j >= v and f[i + 1][j - v]:
                ans.append(v)
                j -= v
        return ans

    def specialPalindrome(self, num: int) -> int:
        s_num = str(num)
        s = list(map(int, s_num))
        m = len(s)
        mid = (m - 1) // 2

        MX = 10
        cnt = [0] * MX
        for d in s[:mid + 1]:
            cnt[d] += 2

        def valid() -> bool:
            return all(c == 0 or c == i for i, c in enumerate(cnt))

        # 首先，单独处理中间位置
        left = s_num[:mid + 1]
        pal = int(left + left[::-1][m % 2:]) if left else num
        if m % 2 == 0:
            # 不修改
            if pal > num and valid():
                return pal
        else:
            # 修改正中间
            cnt[s[mid]] -= 2
            base = 10 ** (m // 2)
            for j in range(s[mid], MX):
                cnt[j] += 1
                if pal > num and valid():
                    return pal
                cnt[j] -= 1
                pal += base

        # 下标 i 填 j，正中间填 mid_d（如果 m 是偶数则 mid_d 是 0）
        def solve(i: int, j: int, mid_d: int) -> int:
            # 中间 [i+1, m-2-i] 需要补满 0 < cnt[k] < k 的数字 k，然后左半剩余数位可以随便填
            free = m // 2 - 1 - i  # 统计左半（不含正中间）可以随便填的数位个数
            odd = 0
            for k, c in enumerate(cnt):
                if k < c:  # 不合法
                    free = -1
                    break
                if c > 0:
                    odd += k % 2
                    free -= (k - c) // 2
            if free < 0 or odd > m % 2:
                return -1

            # 对于可以随便填的数位，计算字典序最小的填法
            # 左半需要填 k/2 个数
            a = [k // 2 for k in range(2, MX, 2) if cnt[k] == 0]
            missing = self.zeroOneKnapsack(a, free)
            if missing is None:
                return -1

            for v in missing:
                cnt[v * 2] = -v * 2  # 用负数表示可以随便填的数

            t = s[:i + 1]
            t[i] = j

            for k, c in enumerate(cnt):
                if c > 0:
                    c = k - c
                else:
                    c = -c
                    cnt[k] = 0  # 还原
                t += [k] * (c // 2)  # 只考虑左半

            right = t[::-1]
            if mid_d:
                t.append(mid_d)
            t += right
 
            return int(''.join(map(str, t)))

        # 从右往左尝试
        for i in range(m // 2 - 1, -1, -1):
            cnt[s[i]] -= 2  # 撤销

            # 增大 s[i] 为 j
            for j in range(s[i] + 1, MX):
                cnt[j] += 2
                if m % 2 == 0:
                    ans = solve(i, j, 0)
                    if ans != -1:
                        return ans
                else:
                    ans = inf
                    # 枚举正中间填 d
                    for d in range(1, MX, 2):
                        cnt[d] += 1
                        res = solve(i, j, d)
                        if res != -1:
                            # ans 是滚动维护的历史最小值。新候选 res 不能改进时保留原值。
                            ans = min(ans, res)
                        cnt[d] -= 1
                    if ans != inf:
                        return ans
                cnt[j] -= 2

        # 没找到，返回长为 m+1 的最小回文数
        return self.specialPalindrome(10 ** m)

Solution = SolutionV1
