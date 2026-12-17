# LT_3513_位运算_不同_XOR_三元组的数目_I

[Java（2 解）](<java/LT3513NumberOfUniqueXorTripletsI.java>) · [Python（1 解）](<python/lt3513_number_of_unique_xor_triplets_i.py>) · [C++（1 解）](<cpp/LT3513NumberOfUniqueXorTripletsI.cpp>)

全局 **#1613 / 2000** · **21.43 分** · 中等 · 19_位运算 / 01_异或位掩码与统计

中国站 3513 · 美国站 3513 · Number of Unique XOR Triplets I · 位运算、数组、数学

[中国站](https://leetcode.cn/problems/number-of-unique-xor-triplets-i/) · [美国站](https://leetcode.com/problems/number-of-unique-xor-triplets-i/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个长度为 n 的整数数组 nums ，其中 nums 是范围 [1, n] 内所有数的 排列 。

XOR 三元组 定义为三个元素的异或值 nums[i] XOR nums[j] XOR nums[k] ，其中 i <= j <= k 。

返回所有可能三元组 (i, j, k) 中 不同 的 XOR 值的数量。

排列 是一个集合中所有元素的重新排列。

1 <= n == nums.length <= 10^(5)
1 <= nums[i] <= n
nums 是从 1 到 n 的整数的一个排列。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [1,2]` | `2` |
| 2 | `nums = [3,1,2]` | `4` |

$n ≥ 3$ 时三个数的异或恰好铺满 $[0, 2^{⌊ log_2 n ⌋ + 1} - 1]$，因此答案为 $1 \ll bitLength(n)$。

## 03 · 先想一个直接做法

$nums$ 是 $[1,n]$ 的排列，下标可重复，三元组异或的取值集合固定。暴力枚举为 $O(n^3)$，与 $n$ 的规模不符。

## 04 · 找到瓶颈

$n ≤ 2$ 时结果即为 $n$。$n ≥ 3$ 时三个数的异或恰好铺满 $[0, 2^{⌊ log_2 n ⌋ + 1} - 1]$，因此答案为 $1 \ll bitLength(n)$。

## 05 · 推导算法

<details>
<summary>查看推导 · 位运算</summary>

$nums$ 是 $[1,n]$ 的排列，下标可重复，三元组异或的取值集合固定。暴力枚举为 $O(n^3)$，与 $n$ 的规模不符。 $n ≤ 2$ 时结果即为 $n$。 $n ≥ 3$ 时三个数的异或恰好铺满 $[0, 2^{⌊ log_2 n ⌋ + 1} - 1]$，因此答案为 $1 \ll bitLength(n)$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 2 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `nums = [3,1,2]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `len(nums)` | `nums=[3,1,2]` | `3` |
| `n = len(nums)` | `nums=[3,1,2]` | `n=3` |
| 计算 `n.bit_length()` | `n=3, nums=[3,1,2]` | `2` |
| 计算 `1 << n.bit_length()` | `n=3, nums=[3,1,2]` | `4` |
| 返回 `n if n <= 2 else 1 << n.bit_length()` | `nums=[3,1,2], n=3` | `4` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

分别列出 n 为 3 和 4 时能得到的异或值。数字 4 新增的最高位让结果范围发生了什么变化？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **位运算**。

$n ≥ 3$ 时三个数的异或恰好铺满 $[0, 2^{⌊ log_2 n ⌋ + 1} - 1]$，因此答案为 $1 \ll bitLength(n)$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 先处理 n 很小的特例，再用最高置位限制异或结果

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        return /* TODO 1 · 先处理 n 很小的特例，再用最高置位限制异或结果 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 位运算</summary>

```java
class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        return n <= 2 ? n : 1 << (32 - Integer.numberOfLeadingZeros(n));
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3513NumberOfUniqueXorTripletsI`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `uniqueXorTriplets`。各语言的实现编号见第 11 节。

`python3 run.py --id 3513 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3513 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `n <= 2` 改为 `n < 2`，两边相等时这个条件会从真变假。本地样例 1 的参数为 `[[1,2]]`，修改后得到 `4`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 位运算 | 时间复杂度 O(1)，空间复杂度 O(1)。 |
| Java 2 | 位运算 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |

## 12 · 解法与取舍

先对照 **位运算** 与 **位运算**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>位运算 · 补充实现</summary>

```python
class Solution:
    def uniqueXorTriplets(self, nums: list[int]) -> int:
        n = len(nums)
        return n if n <= 2 else 1 << n.bit_length()
```

</details>

<details>
<summary>位运算</summary>

完整实现位于本题的 Java 文件。返回处 `return n < 3 ? n : Integer.highestOneBit(n) << 1` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**Java 右移负数时，为什么要区分 >> 和 >>>？**

<details>
<summary>展开参考思路</summary>

前者在高位补符号位，后者补零。若要逐位处理整个二进制表示直到变成 0，无符号右移才能保证负数最终归零。

</details>

## 14 · 英文回答

> I’ll walk through one step of `uniqueXorTriplets` using the Python version. With `nums=[3,1,2], n=3`, the expression `n if n <= 2 else 1 << n.bit_length()` returns `4`.

> I trace one bit at a time, then check how each operation affects the other positions. The width of the integer matters for shifts.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [268 丢失的数字](<LT_0268_位运算_丢失的数字.md>) | 同一专题。比较「丢失的数字」的位运算与本题的位运算各自维护什么状态。 |
| [1863 找出所有子集的异或总和再求和](<LT_1863_位运算_找出所有子集的异或总和再求和.md>) | 同一专题。比较「找出所有子集的异或总和再求和」的二进制枚举与本题的位运算各自维护什么状态。 |
| [805 数组的均值分割](<LT_0805_位运算_数组的均值分割.md>) | 同一专题。比较「数组的均值分割」的折半查找 + 二进制枚举与本题的位运算各自维护什么状态。 |
| [477 汉明距离总和](<LT_0477_位运算_汉明距离总和.md>) | 同一专题。比较「汉明距离总和」的位运算与本题的位运算各自维护什么状态。 |
| [136 只出现一次的数字](<LT_0136_位运算_只出现一次的数字.md>) | 同一专题。比较「只出现一次的数字」的位运算与本题的位运算各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/number-of-unique-xor-triplets-i/) · [美国站](https://leetcode.com/problems/number-of-unique-xor-triplets-i/) · [中文官方正文](https://leetcode.cn/problems/number-of-unique-xor-triplets-i/solutions/bu-tong-xor-san-yuan-zu-de-shu-mu-i-by-l-7psy/)

官方正文列出 方法一：找规律。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3513.Number%20of%20Unique%20XOR%20Triplets%20I/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3513_number_of_unique_xor_triplets_i/Solution.java)

公司样本命中 Google、Amazon。F 频率 4.83，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
