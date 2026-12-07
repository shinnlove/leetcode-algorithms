# LT_0556_双指针_下一个更大元素_III

[Java（1 解）](<LT0556NextGreaterElementIII.java>) · [Python（2 解）](<lt0556_next_greater_element_iii.py>) · [C++（3 解）](<LT0556NextGreaterElementIII.cpp>)

全局 **#0443 / 2000** · **43.63 分** · 中等 · 02_双指针 / 01_相向与同向指针

中国站 556 · 美国站 556 · Next Greater Element III · 数学、双指针、字符串

## 题意与边界

给你一个正整数 n ，请你找出符合条件的最小整数，其由重新排列 n 中存在的每位数字组成，并且其值大于 n 。如果不存在这样的正整数，则返回 -1 。 

 注意 ，返回的整数应当是一个 32 位整数 ，如果存在满足题意的答案，但不是 32 位整数 ，同样返回 -1 。

1 <= n <= 2^(31) - 1

输入 `[12]` → `21`

输入 `[21]` → `-1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 双指针 | 时间 O(d)，辅助空间 O(d)，d 为十进制位数。 |
| Python 2 | 位运算 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| C++ 2 | 有穷排列枚举实现 | 时间 O(n)，空间 O(n) |
| C++ 3 | 递归调用实现 | 时间 O(logn) = O(1)，空间 O(logn) = O(1) |

### 双指针

要找比 $n$ 大的最小整数，且所用数字是 $n$ 的一个排列。下一个排列算法正好做这件事。
从右找第一个下降位置 $i$（ $cs[i] < cs[i+1]$），再从右找刚好比 $cs[i]$ 大的 $j$，交换后把 $i$ 右侧反转成升序。若不存在下降位置则已是最大排列，返回 $-1$。结果超出 $32$ 位整数也返回 $-1$。

从右找到首次上升位置，与右侧最小更大数字交换，然后反转后缀取得最小尾部。没有上升位置则不存在更大排列；结果超过 int 最大值也返回负一。

Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。

```python
class Solution:
    def nextGreaterElement(self, n: int) -> int:
        cs = list(str(n))
        n = len(cs)
        i, j = n - 2, n - 1
        while i >= 0 and cs[i] >= cs[i + 1]:
            i -= 1
        if i < 0:
            return -1
        while cs[i] >= cs[j]:
            j -= 1
        cs[i], cs[j] = cs[j], cs[i]
        cs[i + 1 :] = cs[i + 1 :][::-1]
        ans = int(''.join(cs))
        return -1 if ans > 2**31 - 1 else ans
```

### 位运算

和[31. Next Permutation][1]解题方式基本一模一样，先找到从后向前数，第一个降序的位置，把此位置后面的翻转。再把这个降序数字和后面第一个比它大的位置交换即可。

> 如果从第n个数字到最后都是递减的并且第n-1个数字小于第n个，说明从第n个数字开始的这段序列是字典序组合的最后一个，在下一个组合中他们要倒序变为字典序第一个，然后从这段序列中找出第一个大于第n-1个数字的数和第n-1个数字交换就可以了。
> 
> 举个栗子，当前组合为12431，可以看出431是递减的，同时4>2，这样我们把431倒序，组合就变为12134，然后从134中找出第一个大于2的数字和2交换，这样就得到了下一个组合13124。对于完全递减的组合例如4321在倒序之后就可以结束了。

大体和Leetcode的这个解答方式类似：

![此处输入图片的描述][2]

十分需要注意的是，找到了下一个更大的数字，有可能超出了题目中所说的32位的正数。需要额外注意。

代码如下：

### 有穷排列枚举实现

代码使用有穷排列枚举。与首解相比，省去反转顺序。 完整实现位于本题的 C++ 文件。返回处 `return ans > INT_MAX || ans <= n ? -1 : ans` 给出了这一版最终取值的位置。

### 递归调用实现

代码使用递归调用。 完整实现位于本题的 C++ 文件。返回处 `return is_greater` 给出了这一版最终取值的位置。

## 手写时容易漏掉

- 同一下一个排列思路，加上整数溢出检查。

## 三语源码与本地验证

Java 类 `LT0556NextGreaterElementIII`，包名 `com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite`。题目入口 `nextGreaterElement`。每种语言的编号与上表一致。

`python3 run.py --id 556 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [31 下一个排列](<LT_0031_双指针_下一个排列.md>) | 找最后一个上升位置，交换后逆序后缀 |
| [670 最大交换](<../../20_数学与数论/01_整数数论与组合/LT_0670_数学与数论_最大交换.md>) | 允许任意交换一次，优先改进最靠左位置 |
| [1498 满足条件的子序列数目](<LT_1498_双指针_满足条件的子序列数目.md>) | 排序后固定最小值，右边可选元素数形成二的幂 |
| [408 有效单词缩写](<LT_0408_双指针_有效单词缩写.md>) | 缩写中的数字表示跳过长度，禁止前导零 |
| [189 轮转数组](<LT_0189_双指针_轮转数组.md>) | 旋转可用三次反转，先对 k 取模 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/next-greater-element-iii/) · [美国站](https://leetcode.com/problems/next-greater-element-iii/) · [中文官方正文](https://leetcode.cn/problems/next-greater-element-iii/solutions/xia-yi-ge-geng-da-yuan-su-iii-by-leetcod-mqf1/)

官方正文列出 方法一：下一个排列、方法二：数学。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md) · [Python2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/556.%20Next%20Greater%20Element%20III%20%E4%B8%8B%E4%B8%80%E4%B8%AA%E6%9B%B4%E5%A4%A7%E5%85%83%E7%B4%A0%20III.md) · [C++2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/556.%20Next%20Greater%20Element%20III) · [C++3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-greater-element-iii.cpp)

公司样本命中 Google、Amazon、Meta、eBay。F 频率 18.93，B 覆盖 11.70，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。
