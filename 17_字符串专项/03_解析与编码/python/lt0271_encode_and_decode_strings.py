# LeetCode 271 · 字符串的编码与解码 / Encode and Decode Strings · Medium
# 配套笔记  ../LT_0271_字符串专项_字符串的编码与解码.md
# 编码需要可逆的边界协议，普通分隔符会与内容冲突。
# 手算样例 1（参数列表 → 参考结果）  [["Hello","World"]] → ["Hello","World"]
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #422
# https://leetcode.cn/problems/encode-and-decode-strings/
# 编码字符串长度
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0271.Encode%20and%20Decode%20Strings/README.md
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

# 解法 1 · 编码字符串长度
# 直接用分隔符拼接会与串内相同字符冲突。先写入定长的长度信息，再跟原文，即可无歧义切开。 编码时把长度格式化为 $4$ 位再拼接；解码时读 $4$ 位得到长度并截取。 编码时，将字符串的长度转成固定 $4$ 位的字符串，加上字符串本身，依次拼接到结果字符串。 解码时，先取前四位字符串，得到长度，再通过长度截取后面的字符串。依次截取，最终得到字符串列表。
# 时间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0271.Encode%20and%20Decode%20Strings/README.md
class CodecV1:
    def encode(self, strs: list[str]) -> str:
        """Encodes a list of strings to a single string."""
        ans = []
        for s in strs:
            ans.append("{:4}".format(len(s)) + s)
        return "".join(ans)

    def decode(self, s: str) -> list[str]:
        """Decodes a single string to a list of strings."""
        ans = []
        i, n = 0, len(s)
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            size = int(s[i : i + 4])
            # 2. 样例 1 中的一步  i=0 → i=4。
            i += 4
            ans.append(s[i : i + size])
            i += size
        return ans


# Your CodecV1 object will be instantiated and called as such:
# codec = CodecV1()
# codec.decode(codec.encode(strs))

Codec = CodecV1
