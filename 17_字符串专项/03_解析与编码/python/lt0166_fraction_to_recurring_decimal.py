# LeetCode 166 · 分数到小数 / Fraction to Recurring Decimal · Medium
# 配套笔记  ../LT_0166_字符串专项_分数到小数.md
# 余数重复意味着循环节，记录首次出现位置。
# 手算样例 1（参数列表 → 参考结果）  [1,2] → "0.5"
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #501
# https://leetcode.cn/problems/fraction-to-recurring-decimal/
# 数学 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0166.Fraction%20to%20Recurring%20Decimal/README.md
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

# 解法 1 · 数学 + 哈希表
# 把分数转成小数，循环节要加括号。长除法产生循环，当且仅当余数重复。先处理符号与整数部分；小数阶段用哈希表记下每个余数第一次出现的位置，余数再现则在该位置插入括号。余数为 $0$ 则是有限小数。 我们首先判断 $numerator$ 是否为 $0$，如果是，则直接返回 `"0"`。 接着我们判断 $numerator$ 和 $denominator$ 是否异号，如果是，则结果为负数，我们将结果的第一个字符设为 `"-"`。 然后我们将 $numerator$ 和 $denominator$ 取绝对值，分别记为 $a$ 和 $b$。由于分子和分母的范围为 $[-2^{31}, 2^{31} - 1]$，直接取绝对值可能会溢出，因此我们将 $a$ 和 $b$ 都转换为长整型。 接着我们计算整数部分，即 $a$ 除以 $b$ 的整数部分，将其转换为字符串并添加到结果中。然后我们将 $a$ 取余 $b$，记为 $a$。
# 时间复杂度 O(l)，空间复杂度 O(l)。其中 l 为结果的长度，本题中 l < 10^4。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0166.Fraction%20to%20Recurring%20Decimal/README.md
class SolutionV1:
    def fractionToDecimal(self, numerator: int, denominator: int) -> str:
        if numerator == 0:
            return "0"
        ans = []
        # 样例 1 中的一步  numerator=1, denominator=2 → neg=False。
        neg = (numerator > 0) ^ (denominator > 0)
        if neg:
            ans.append("-")
        a, b = abs(numerator), abs(denominator)
        ans.append(str(a // b))
        a %= b
        if a == 0:
            return "".join(ans)
        ans.append(".")
        d = {}
        while a:
            d[a] = len(ans)
            a *= 10
            ans.append(str(a // b))
            a %= b
            if a in d:
                ans.insert(d[a], "(")
                ans.append(")")
                break
        return "".join(ans)

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(logn), 其中 logn is the length of result strings，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/fraction-to-recurring-decimal.cpp
# Time:  O(logn), where logn is the length of result strings
# Space: O(1)

class SolutionV2(object):
    def fractionToDecimal(self, numerator, denominator):
        """
        :type numerator: int
        :type denominator: int
        :rtype: str
        """
        result = ""
        if (numerator > 0 and denominator < 0) or (numerator < 0 and denominator > 0):
            result = "-"

        dvd, dvs = abs(numerator), abs(denominator)
        result += str(dvd // dvs)
        dvd %= dvs

        # 边界自测  令 dvd 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if dvd > 0:
            result += "."

        lookup = {}
        while dvd and dvd not in lookup:
            lookup[dvd] = len(result)
            dvd *= 10
            result += str(dvd // dvs)
            dvd %= dvs

        if dvd in lookup:
            result = result[:lookup[dvd]] + "(" + result[lookup[dvd]:] + ")"

        return result





# 解法 3 · 哈希计数
# 复习一下整数除法，用长除式的时候，不断地得到当前除法的商和余数，然后给余数部分补零继续做除法。当我们遇到了一个余数，而且这个余数在前面已经出现过了，那么就是出现了循环了。 所以，我们需要一个dict来保存出现过的余数，以及得出这个余数时候，结果出现的位置。所以再次得到这个余数的时候，就查出来了上次出现了的位置，中间这一段就是循环小数部分。 另外特别注意的是，这个题目支持负数除法，所以最好的方法全部转化为正整数的除法，先判断结果的符号，然后把结果变成正数。 代码如下：
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/100-199/166.%20Fraction%20to%20Recurring%20Decimal%20%E5%88%86%E6%95%B0%E5%88%B0%E5%B0%8F%E6%95%B0.md
class SolutionV3:
    def fractionToDecimal(self, numerator, denominator):
        """
        :type numerator: int
        :type denominator: int
        :rtype: str
        """
        d = dict()
        div, mod = self.divmod(numerator, denominator)
        if mod == 0:
            return str(div)
        ans = "-" if ((numerator > 0) ^ (denominator > 0)) else ""
        div, mod, denominator = abs(div), abs(mod), abs(denominator)
        ans += str(div) + "."
        d[mod] = len(ans)
        while mod:
            mod *= 10
            div, mod = self.divmod(mod, denominator)
            ans += str(div)
            if mod in d:
                index = d[mod]
                ans = ans[:index] + "(" + ans[index:] + ")"
                break
            else:
                d[mod] = len(ans)
        return ans

    def divmod(self, a, b):
        q = int(a / b)   # I'm using 3.x
        r = a - b * q
        return (q, r)
