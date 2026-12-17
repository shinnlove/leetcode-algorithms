# LeetCode 2081 · k 镜像数字的和 / Sum of k-Mirror Numbers · Hard
# 配套笔记  ../LT_2081_数学与数论_k_镜像数字的和.md
# 手算样例 1（参数列表 → 参考结果）  [2,5] → 25
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1598
# https://leetcode.cn/problems/sum-of-k-mirror-numbers/
# 折半枚举 + 数学、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2081.Sum%20of%20k-Mirror%20Numbers/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/268/d/2081.md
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

# 解法 1 · 折半枚举 + 数学
# $n ≤ 30$，但 $k$ 镜像数随长度稀疏，不能从 $1$ 扫到很大。十进制回文可由前半段唯一确定，枚举量小得多。 按长度折半枚举前半，镜像生成十进制回文，再检验 $k$ 进制是否回文。凑满 $n$ 个后求和。
# 时间复杂度主要取决于枚举的长度和前半部分的范围。由于 n 的最大值为 30，因此在实际操作中，枚举的次数是有限的。空间复杂度 O(1)，因为我们只使用了常数级别的额外空间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2081.Sum%20of%20k-Mirror%20Numbers/README.md
class SolutionV1:
    def kMirror(self, k: int, n: int) -> int:
        def check(x: int, k: int) -> bool:
            s = []
            while x:
                s.append(x % k)
                x //= k
            return s == s[::-1]

        ans = 0
        for l in count(1):
            # 1. 样例 1 中的一步  l=1 → x=1。
            x = 10 ** ((l - 1) // 2)
            y = 10 ** ((l + 1) // 2)
            for i in range(x, y):
                v = i
                j = i if l % 2 == 0 else i // 10
                while j > 0:
                    # 2. v 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    v = v * 10 + j % 10
                    j //= 10
                if check(v, k):
                    # 3. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += v
                    n -= 1
                    if n == 0:
                        return ans

# 解法 2 · 前缀和
# 由于数据范围很小，可以直接把 $k$ 在 $[2,9]$，$n$ 在 $[1,30]$ 中的所有答案预处理出来，这一共有 $8· 30=240$ 个。 从小到大枚举回文数，构造方法如下： - 枚举 $base=10^0,10^1,10^2,…$ - 枚举回文数的左半边。 - 对于 $[base,10· base)$ 范围内的每个数，将除了末尾数位的其余部分反转，拼到原数字末尾，这样可以生成奇数长度回文数。例如 $base=10$，可以生成在 $[101,999]$ 中的所有回文数。 - 对于 $[base,10· base)$ 范围内的每个数，将所有数位反转，拼到原数字末尾，这样可以生成偶数长度回文数。例如 $base=10$，可以生成在 $[1001,9999]$ 中的所有回文数。 对每个回文数，判断其是否为 $k=2,3,\ldots,9$ 镜像数字。做法见 9. 回文数，我的题解。也可以转成字符串再判断。
# 时间复杂度：O(1)。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/268/d/2081.md
MAX_NV2 = 30
ansV2 = [[] for _ in range(10)]

# 力扣 9. 回文数
def is_k_palindromeV2(x: int, k: int) -> bool:
    if x % k == 0:
        return False
    rev = 0
    while rev < x // k:
        rev = rev * k + x % k
        x //= k
    return rev == x or rev == x // k

def do_palindromeV2(x: int) -> bool:
    done = True
    for k in range(2, 10):
        if len(ansV2[k]) < MAX_NV2 and is_k_palindromeV2(x, k):
            ansV2[k].append(x)
        if len(ansV2[k]) < MAX_NV2:
            done = False
    if not done:
        return False
    for k in range(2, 10):
        ansV2[k] = list(accumulate(ansV2[k]))
    return True

def initV2() -> None:
    base = 1
    while True:
        # 生成奇数长度回文数，例如 base = 10，生成的范围是 101 ~ 999
        for i in range(base, base * 10):
            s = str(i)
            x = int(s + s[::-1][1:])
            if do_palindromeV2(x):
                return
        # 生成偶数长度回文数，例如 base = 10，生成的范围是 1001 ~ 9999
        for i in range(base, base * 10):
            s = str(i)
            x = int(s + s[::-1])
            if do_palindromeV2(x):
                return
        base *= 10
initV2()

class SolutionV2:
    def kMirror(self, k: int, n: int) -> int:
        return ansV2[k][n - 1]

Solution = SolutionV1
