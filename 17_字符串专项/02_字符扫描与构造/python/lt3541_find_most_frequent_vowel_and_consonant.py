# LeetCode 3541 · 找到频率最高的元音和辅音 / Find Most Frequent Vowel and Consonant · Easy
# 配套笔记  ../LT_3541_字符串专项_找到频率最高的元音和辅音.md
# 手算样例 1（参数列表 → 参考结果）  ["successes"] → 6
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1062
# https://leetcode.cn/problems/find-most-frequent-vowel-and-consonant/
# 计数、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3541.Find%20Most%20Frequent%20Vowel%20and%20Consonant/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/156/a/README.md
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
# 所求为出现次数最多的元音频次与最多的辅音频次之和，与具体字母无关。一次计数后分组取最大即可。 空类的最大频次视为 $0$，相加即答案。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字母表的大小，这里是 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3541.Find%20Most%20Frequent%20Vowel%20and%20Consonant/README.md
class SolutionV1:
    def maxFreqSum(self, s: str) -> int:
        # 1. 样例 1 中的一步  s="successes" → cnt={"s":4,"u":1,"c":2,"e":2}。
        cnt = Counter(s)
        a = b = 0
        for c, v in cnt.items():
            if c in "aeiou":
                # 2. a 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                a = max(a, v)
            else:
                # 3. b 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                b = max(b, v)
        return a + b

# 解法 2 · 位运算
# - 时间复杂度：$O(n)$ 或 $O(n + |\Sigma|)$，其中 $n$ 是 $s$ 的长度，$|\Sigma|=26$ 是字符集合的大小。 - 空间复杂度：$O(|\Sigma|)$。 根据 从集合论到位运算，我们可以把元音集合 $$ \{a,e,i,o,u\} $$ 视作数字 $$ 2^0 + 2^4 + 2^8 + 2^{14} + 2^{20} = 1065233 $$ 即十六进制的 $0x104111$。 可以用位运算快速判断字母是否在元音集合中。
# 时间复杂度：O(n)，其中 n 是 s 的长度。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/156/a/README.md
class SolutionV2:
    def maxFreqSum(self, s: str) -> int:
        VOWEL_MASK = 0x104111
        cnt = [0] * 26
        max_cnt = [0] * 2
        for ch in s:
            ch = ord(ch) - ord('a')
            bit = VOWEL_MASK >> ch & 1
            # cnt 以 ch 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ch] += 1
            max_cnt[bit] = max(max_cnt[bit], cnt[ch])
        return sum(max_cnt)

Solution = SolutionV1
