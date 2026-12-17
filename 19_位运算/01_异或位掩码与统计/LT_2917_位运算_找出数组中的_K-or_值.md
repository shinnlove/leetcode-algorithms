# LT_2917_位运算_找出数组中的_K-or_值

[Java（3 解）](<java/LT2917FindTheKOrOfAnArray.java>) · [Python（2 解）](<python/lt2917_find_the_k_or_of_an_array.py>) · [C++（2 解）](<cpp/LT2917FindTheKOrOfAnArray.cpp>)

全局 **#1905 / 2000** · **19.04 分** · 简单 · 19_位运算 / 01_异或位掩码与统计

中国站 2917 · 美国站 2917 · Find the K-or of an Array · 位运算、数组

[中国站](https://leetcode.cn/problems/find-the-k-or-of-an-array/) · [美国站](https://leetcode.com/problems/find-the-k-or-of-an-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 nums 和一个整数 k 。让我们通过扩展标准的按位或来介绍 K-or 操作。在 K-or 操作中，如果在 nums 中，至少存在 k 个元素的第 i 位值为 1 ，那么 K-or 中的第 i 位的值是 1 。

返回 nums 的 K-or 值。

1 <= nums.length <= 50
0 <= nums[i] < 2^(31)
1 <= k <= nums.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [7,12,9,8,9,15], k = 4` | `9` |
| 2 | `nums = [2,12,1,11,4,5], k = 6` | `0` |

对每一位统计 $1$ 的个数，达到 $k$ 则把该位置入答案。

## 03 · 先想一个直接做法

K-or 在第 $i$ 位为 $1$ 当且仅当至少 $k$ 个数该位为 $1$，各位独立。

## 04 · 找到瓶颈

$nums[i] < 2^{31}$，枚举 $32$ 位即可。

## 05 · 推导算法

<details>
<summary>查看推导 · 枚举</summary>

K-or 在第 $i$ 位为 $1$ 当且仅当至少 $k$ 个数该位为 $1$，各位独立。 $nums[i] < 2^{31}$，枚举 $32$ 位即可。 对每一位统计 $1$ 的个数，达到 $k$ 则把该位置入答案。 $n ≤ 50$，无需位运算加速以外的结构。

**对照 Java 的关键语句**

1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [7,12,9,8,9,15], k = 4`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = 0` | — | `ans=0` |
| `cnt = sum((x >> i & 1 for x in nums))` | `i=0, nums=[7,12,9,8,9,15]` | `cnt=4` |
| `ans \|= 1 << i` | `ans=0, i=0` | `ans=1` |
| 判断 `cnt >= k` | `cnt=5, k=4, nums=[7,12,9,8,9,15]` | `True` |
| `ans \|= 1 << i` | `ans=1, i=3` | `ans=9` |
| 取一项 | `nums=[7,12,9,8,9,15], k=4` | `i=10` |
| 判断 `cnt >= k` | `cnt=0, k=4, nums=[7,12,9,8,9,15]` | `False` |
| 返回 `ans` | `nums=[7,12,9,8,9,15], k=4, ans=9` | `9` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

$n ≤ 50$，无需位运算加速以外的结构。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **枚举**。

把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 x、i 构造位运算表达式
2. 用 i 构造位运算表达式

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int findKOr(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < 32; ++i) {
            int cnt = 0;
            for (int x : nums) {
                cnt += /* TODO 1 · 用 x、i 构造位运算表达式 */;
            }
            if (cnt >= k) {
                ans |= /* TODO 2 · 用 i 构造位运算表达式 */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 枚举</summary>

```java
class Solution {
    public int findKOr(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < 32; ++i) {
            int cnt = 0;
            for (int x : nums) {
                cnt += (x >> i & 1);
            }
            if (cnt >= k) {
                ans |= 1 << i;
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2917FindTheKOrOfAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `findKOr`。各语言的实现编号见第 11 节。

`python3 run.py --id 2917 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 2917 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `cnt >= k` 改为 `cnt > k`，两边相等时这个条件会从真变假。本地样例 1 的参数为 `[[7,12,9,8,9,15],4]`，修改后得到 `8`，参考结果为 `9`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 枚举 | 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度以及 nums 的最大值。 |
| Java 2 · Python 2 | 位运算 | 时间 O(30n) = O(n)，空间 O(n) |
| Java 3 | 位掩码、动态规划 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| C++ 2 | 按置位稀疏累加频次 | 时间 O(n+Σ popcount(x))，辅助 O(32)。 |

## 12 · 解法与取舍

先对照 **枚举** 与 **位运算**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>枚举 · 补充实现</summary>

```python
class Solution:
    def findKOr(self, nums: list[int], k: int) -> int:
        ans = 0
        for i in range(32):
            cnt = sum(x >> i & 1 for x in nums)
            if cnt >= k:
                ans |= 1 << i
        return ans
```

</details>

<details>
<summary>位运算</summary>

完整实现位于本题的 Python 文件。返回处 `return sum(2i` 给出了这一版最终取值的位置。

</details>

<details>
<summary>位掩码、动态规划</summary>

完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。

</details>

<details>
<summary>按置位稀疏累加频次</summary>

适合二进制表示较稀疏的输入。

</details>

## 13 · 面试追问

**把条件换成「338 比特位计数」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「比特位计数」的位运算，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `findKOr` using the Python version. With `cnt=5, k=4, nums=[7,12,9,8,9,15]`, the condition `cnt >= k` evaluates to `True`.

> I define the candidate set first and verify each candidate against the constraints. I check that each valid choice is counted the required number of times.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [338 比特位计数](<../../11_动态规划/01_线性递推/LT_0338_动态规划_比特位计数.md>) | 题面列出的相似题。对照「比特位计数」的位运算，观察输入条件与返回值的变化。 |
| [136 只出现一次的数字](<LT_0136_位运算_只出现一次的数字.md>) | 同一专题。比较「只出现一次的数字」的位运算与本题的枚举各自维护什么状态。 |
| [137 只出现一次的数字 II](<LT_0137_位运算_只出现一次的数字_II.md>) | 同一专题。比较「只出现一次的数字 II」的位运算与本题的枚举各自维护什么状态。 |
| [268 丢失的数字](<LT_0268_位运算_丢失的数字.md>) | 同一专题。比较「丢失的数字」的位运算与本题的枚举各自维护什么状态。 |
| [645 错误的集合](<LT_0645_位运算_错误的集合.md>) | 同一专题。比较「错误的集合」的数学与本题的枚举各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-the-k-or-of-an-array/) · [美国站](https://leetcode.com/problems/find-the-k-or-of-an-array/) · [中文官方正文](https://leetcode.cn/problems/find-the-k-or-of-an-array/solutions/zhao-chu-shu-zu-zhong-de-k-or-zhi-by-lee-kxjc/)

官方正文列出 方法一：枚举每一个二进制位。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2917.Find%20the%20K-or%20of%20an%20Array/README.md) · [Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2917.%20Find%20the%20K-or%20of%20an%20Array) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2917_find_the_k_or_of_an_array/Solution.java)

公司样本命中 Amazon。F 频率 4.74，B 覆盖 3.30，C 官方清单 0，T 迁移 6，E 学习成本 5。

</details>
