# LeetCode 409 · 最长回文串 / Longest Palindrome · Easy
# 配套笔记  ../LT_0409_数组与哈希_最长回文串.md
# 从字符计数构造最长回文长度。
# 手算样例 1（参数列表 → 参考结果）  ["abccccdd"] → 7
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #392
# https://leetcode.cn/problems/longest-palindrome/
# 计数、位运算 + 计数、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0409.Longest%20Palindrome/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindrome.md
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

# 解法 1 · 计数
# 回文至多一个出现奇数次的字符，其余必须成对。不必枚举排列，只需看每个字符能贡献多少对。 统计频次后，每个次数 $v$ 取 $v//2× 2$ 累加；若总和仍小于 $|s|$，还可以再放一个字符到中心。 先取偶数对、再决定中心，保证长度最大且构造存在。 一个合法的回文字符串，最多存在一个出现奇数次数的字符，其余字符出现次数均为偶数。 因此，我们可以先遍历字符串 $s$，统计每个字符出现的次数，记录在数组或哈希表 $cnt$ 中。 然后，我们遍历 $cnt$，对于每个次数 $v$，将 $v$ 除以 2 取整，再乘以 2，累加到答案 $ans$ 中。 最后，如果答案小于字符串 $s$ 的长度，则将答案加一，返回 $ans$。
# 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小，在本题中 ／\Sigma／ = 128。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0409.Longest%20Palindrome/README.md
class SolutionV1:
    def longestPalindrome(self, s: str) -> int:
        # 样例 1 中的一步  s="abccccdd" → cnt={"a":1,"b":1,"c":4,"d":2}。
        cnt = Counter(s)
        ans = sum(v // 2 * 2 for v in cnt.values())
        ans += int(ans < len(s))
        return ans

# 解法 2 · 位运算 + 计数
# 方法一先完整计数再求和。也可以边扫边用异或标记每个字符的奇偶，并维护奇数种类数 $cnt$：答案为 $n-cnt+1$（留一个中心）或 $n$。 少一次对频次数组的二次遍历，空间仍是字符集大小。 我们可以使用一个数组或哈希表 $odd$ 记录字符串 $s$ 中每个字符是否出现奇数次，用一个整型变量 $cnt$ 记录出现奇数次的字符个数。 遍历字符串 $s$，对于每个字符 $c$，将 $odd[c]$ 取反，即 $0 \rightarrow 1$, $1 \rightarrow 0$。如果 $odd[c]$ 由 $0$ 变为 $1$，则 $cnt$ 加一；如果 $odd[c]$ 由 $1$ 变为 $0$，则 $cnt$ 减一。 最后，如果 $cnt$ 大于 $0$，答案为 $n - cnt + 1$，否则答案为 $n$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小，在本题中 ／\Sigma／ = 128。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0409.Longest%20Palindrome/README.md
class SolutionV2:
    def longestPalindrome(self, s: str) -> int:
        odd = defaultdict(int)
        cnt = 0
        for c in s:
            odd[c] ^= 1
            # 本轮对 cnt 的贡献是 1 if odd[c] else -1。手推时保留累加前后的两个值，检查是否多算了一次。
            cnt += 1 if odd[c] else -1
        return len(s) - cnt + 1 if cnt else len(s)

# 解法 3 · 哈希集合
# Instead of counting exact frequencies, we only need to know if a character has been seen an odd number of times. A set works perfectly: add a character when first seen, remove it when seen again (forming a pair). Each removal represents a pair. At the end, if the set is non-empty, we can use one character as the center.
# 时间: O(n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindrome.md
class SolutionV3:
    def longestPalindrome(self, s: str) -> int:
        seen = set()
        res = 0

        for c in s:
            if c in seen:
                seen.remove(c)
                # 本轮对 res 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 2
            else:
                seen.add(c)

        return res + 1 if seen else res

Solution = SolutionV1
