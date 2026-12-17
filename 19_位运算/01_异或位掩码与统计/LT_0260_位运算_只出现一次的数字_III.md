# LT_0260_位运算_只出现一次的数字_III

[Java（3 解）](<java/LT0260SingleNumberIII.java>) · [Python（3 解）](<python/lt0260_single_number_iii.py>) · [C++（3 解）](<cpp/LT0260SingleNumberIII.cpp>)

全局 **#0834 / 2000** · **33.22 分** · 中等 · 19_位运算 / 01_异或位掩码与统计

中国站 260 · 美国站 260 · Single Number III · 位运算、数组

[中国站](https://leetcode.cn/problems/single-number-iii/) · [美国站](https://leetcode.com/problems/single-number-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 nums ，其中恰好有两个元素只出现一次，其余所有元素均出现两次。 找出只出现一次的那两个元素。你可以按 任意顺序 返回答案。

你必须设计并实现线性时间复杂度的算法且仅使用常量额外空间来解决此问题。

2 <= nums.length <= 3 * 10^(4)
-2^(31) <= nums[i] <= 2^(31) - 1
除两个只出现一次的整数外， nums 中的其他数字都出现两次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [1,2,1,3,2,5]` | `[3,5]` |
| 2 | `nums = [-1,0]` | `[-1,0]` |

取 $xs$ 的 $lowbit$ 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 $a$，则 $b=xs\oplus a$。

## 03 · 先想一个直接做法

除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 $xs$。

## 04 · 找到瓶颈

二者不等，故 $xs$ 至少有一位为 $1$。

## 05 · 推导算法

<details>
<summary>查看推导 · 位运算</summary>

除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 $xs$。二者不等，故 $xs$ 至少有一位为 $1$。
取 $xs$ 的 $lowbit$ 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 $a$，则 $b=xs\oplus a$。

异或运算有以下性质：

- 任何数和 $0$ 做异或运算，结果仍然是原来的数，即 $x \oplus 0 = x$；
- 任何数和其自身做异或运算，结果是 $0$，即 $x \oplus x = 0$；

由于数组中除了两个数字之外，其他数字都出现了两次，因此我们对数组中的所有数字进行异或运算，得到的结果即为两个只出现一次的数字的异或结果。

而由于这两个数字不相等，因此异或结果中至少存在一位为 $1$。我们可以通过 $lowbit$ 运算找到异或结果中最低位的 $1$，并将数组中的所有数字按照该位是否为 $1$ 分为两组，这样两个只出现一次的数字就被分到了不同的组中。

对两个组分别进行异或运算，即可得到两个只出现一次的数字 $a$ 和 $b$。

**对照 Java 的关键语句**

1. 除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 xs。二者不等，故 xs 至少有一位为 1。 取 xs 的 lowbit 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 a，则 b=xs\oplus a。
2. 相同的比特异或得到 0，对同一个值异或两次会恢复原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [1,2,1,3,2,5]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `xs = reduce(xor, nums)` | `nums=[1,2,1,3,2,5]` | `xs=6` |
| `a = 0` | — | `a=0` |
| `lb = xs & -xs` | `xs=6` | `lb=2` |
| 取一项 | `nums=[1,2,1,3,2,5]` | `x=1` |
| `a ^= x` | `a=0, x=2` | `a=2` |
| `a ^= x` | `a=2, x=3` | `a=1` |
| `b = xs ^ a` | `xs=6, a=3` | `b=5` |
| 返回 `[a, b]` | `nums=[1,2,1,3,2,5], a=3, b=5` | `[3,5]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

所有数异或后，重复的数都消掉了。结果里某一位为 1，说明那两个只出现一次的数有何区别？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **位运算**。

除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 xs。二者不等，故 xs 至少有一位为 1。 取 xs 的 lowbit 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 a，则 b=xs\oplus a。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 x 计算这一轮的贡献
2. x、lb 要检测哪些二进制位？
3. 按题目规定的顺序构造结果数组

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] singleNumber(int[] nums) {
        int xs = 0;
        for (int x : nums) {
            xs ^= /* TODO 1 · 用 x 计算这一轮的贡献 */;
        }
        int lb = xs & -xs;
        int a = 0;
        for (int x : nums) {
            if (/* TODO 2 · x、lb 要检测哪些二进制位？ */) {
                a ^= x;
            }
        }
        int b = xs ^ a;
        return /* TODO 3 · 按题目规定的顺序构造结果数组 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 位运算</summary>

```java
class Solution {
    public int[] singleNumber(int[] nums) {
        int xs = 0;
        for (int x : nums) {
            xs ^= x;
        }
        int lb = xs & -xs;
        int a = 0;
        for (int x : nums) {
            if ((x & lb) != 0) {
                a ^= x;
            }
        }
        int b = xs ^ a;
        return new int[] {a, b};
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0260SingleNumberIII`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `singleNumber`。各语言的实现编号见第 11 节。

`python3 run.py --id 260 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 260 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 位运算：除两个数各出现一次外其余均出现两次，全部异或得到的是这两个数之异或 xs。二者不等，故 xs 至少有一位为 1。   取 xs 的 lowbit 按该位分组，两个目标数落入不同组；对含该位的一组再异或得到 a，则 b=xs\oplus a。

**改错一处会怎样？** 在 Python 解法 1 中，把 `a = 0` 改为 `a = 1`，这一个初值或标记值会影响后续处理。本地样例 2 的参数为 `[[-1,0]]`，修改后得到 `[-2,1]`，参考结果为 `[-1,0]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 位运算 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。 |
| Java 2 · Python 2 · C++ 2 | 哈希集合 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 排序 | 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm. |

## 12 · 解法与取舍

先对照 **位运算** 与 **哈希集合**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>位运算 · 补充实现</summary>

```python
class Solution:
    def singleNumber(self, nums: list[int]) -> list[int]:
        xs = reduce(xor, nums)
        a = 0
        lb = xs & -xs
        for x in nums:
            if x & lb:
                a ^= x
        b = xs ^ a
        return [a, b]
```

</details>

<details>
<summary>哈希集合</summary>

A hash set can track numbers we have seen. When we encounter a number for the first time, we add it. When we see it again, we remove it. After processing all numbers, only the two unique elements remain in the set.

</details>

<details>
<summary>排序</summary>

Sorting the array groups duplicate numbers together. After sorting, each element should equal either its left or right neighbor if it has a duplicate. Elements that differ from both neighbors are the unique numbers we seek.

</details>

## 13 · 面试追问

**把条件换成「137 只出现一次的数字 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

其余每个数出现三次，按位模三或有限状态机

</details>

## 14 · 英文回答

> I’ll walk through one step of `singleNumber` using the Python version. With `nums=[1,2,1,3,2,5], a=3, b=5`, the expression `[a, b]` returns `[3,5]`.

> I trace one bit at a time, then check how each operation affects the other positions. The width of the integer matters for shifts.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [137 只出现一次的数字 II](<LT_0137_位运算_只出现一次的数字_II.md>) | 其余每个数出现三次，按位模三或有限状态机 |
| [136 只出现一次的数字](<LT_0136_位运算_只出现一次的数字.md>) | 其余每个数出现两次，异或抵消 |
| [371 两整数之和](<LT_0371_位运算_两整数之和.md>) | 位运算：不用加减号求两整数之和。按位：无进位和为异或，进位为与再左移。重复直到进位为零。   Python 整数无限长，先与 `0xFFFFFFFF` 截到 32 位；循环中同样掩码。结果若符号位为 1 则按补码还原为负 |
| [461 汉明距离](<LT_0461_位运算_汉明距离.md>) | 位运算：汉明距离是二进制不同位的个数。逐位比较需要循环 32 次。   x\oplus y 的 1 位恰是不同位，对其做 bit\_count 即可。   异或把比较收成一次字运算，再数 1 的硬件指令或循环均可 |
| [342 4的幂](<LT_0342_位运算_4的幂.md>) | 位运算：判断是否为 4 的幂。循环除以 4 可行，但有位运算闭式。 4^x=2^{2x}，故须为正、恰一个 1，且该 1 落在偶数位。   n\& (n-1)=0 保证是 2 的幂； n\& \texttt{0xAAAAAAAA}=0 排除奇数位上的那一个 1 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/single-number-iii/) · [美国站](https://leetcode.com/problems/single-number-iii/) · [中文官方正文](https://leetcode.cn/problems/single-number-iii/solutions/zhi-chu-xian-yi-ci-de-shu-zi-iii-by-leet-4i8e/)

官方正文列出 方法一：哈希表、方法二：位运算。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0260.Single%20Number%20III/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number-iii.md)

公司样本命中 Google、Amazon。F 频率 10.62，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
