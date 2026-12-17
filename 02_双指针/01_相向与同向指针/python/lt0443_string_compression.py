# LeetCode 443 · 压缩字符串 / String Compression · Medium
# 配套笔记  ../LT_0443_双指针_压缩字符串.md
# 读写分离，对连续段写字符与计数。
# 手算样例 1（参数列表 → 参考结果）  [["a","a","b","b","c","c","c"]] → 6
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #87
# https://leetcode.cn/problems/string-compression/
# 原地覆盖，逐组编码字符和组长、把计数逐位倒写再局部翻转、独立游程缓冲，再复制有效前缀
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0443.String%20Compression/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 原地覆盖，逐组编码字符和组长
# 连续相同字符要写成字符加次数（次数大于 $1$ 时），且必须原地写回。另开字符串再拷贝违反空间要求。 读指针 $i$ 找一段相同字符，写指针 $k$ 先写字符，长度大于 $1$ 再写十进制各位。 $i$ 跳到下一段。 写指针不超越读指针：压缩后长度不超过原长，从左覆盖是安全的。返回 $k$ 作为新长度。
# 分组扫描与写指针共 O(n) 时间。原数组内覆盖；把组长转为字符串时暂用 O(log n) 位，逐位写入可做到 O(1) 工作空间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0443.String%20Compression/README.md
class SolutionV1:
    def compress(self, chars: list[str]) -> int:
        i, k, n = 0, 0, len(chars)
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            j = i + 1
            while j < n and chars[j] == chars[i]:
                # 2. 样例 1 中的一步  j=1 → j=2。
                j += 1
            chars[k] = chars[i]
            k += 1
            if j - i > 1:
                cnt = str(j - i)
                for c in cnt:
                    chars[k] = c
                    k += 1
            i = j
        return k

# 解法 2 · 把计数逐位倒写再局部翻转
# 写入字符后，直接用除 10 和取余依次写入最低位。写出的数字方向相反，只需翻转计数的这一小段，避免为长游程额外分配十进制字符串。
# 时间 O(n)，除若干下标外 O(1) 辅助空间。
# 本版依据题面独立实现
class SolutionV2:
    def compress(self,chars):
        w=i=0
        while i<len(chars):
            j=i+1
            while j<len(chars) and chars[j]==chars[i]:j+=1
            chars[w]=chars[i];w+=1;count=j-i
            # 边界自测  令 count 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if count>1:
                left=w
                while count:
                    count,d=divmod(count,10);chars[w]=chr(48+d);w+=1
                right=w-1
                while left<right:
                    chars[left],chars[right]=chars[right],chars[left];left+=1;right-=1
            i=j
        return w

# 解法 3 · 独立游程缓冲，再复制有效前缀
# 先把每段完整地编码到独立缓冲，再复制回调用方的数组，返回有效长度。它使读写彻底分开，便于验证原地版本的写指针是否提前覆盖输入。
# 时间 O(n)，额外 O(n)。本题要求原地的常数额外空间，此法用于对拍。
# 本版依据题面独立实现
class SolutionV3:
    def compress(self,chars):
        out=[]
        for c,run in itertools.groupby(chars):
            length=sum(1 for _ in run);out.append(c)
            if length>1:out.extend(str(length))
        chars[:len(out)]=out
        return len(out)

Solution = SolutionV1
