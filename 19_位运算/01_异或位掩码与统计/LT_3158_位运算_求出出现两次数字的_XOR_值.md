# LT_3158_位运算_求出出现两次数字的_XOR_值

[Java（3 解）](<java/LT3158FindTheXorOfNumbersWhichAppearTwice.java>) · [Python（3 解）](<python/lt3158_find_the_xor_of_numbers_which_appear_twice.py>) · [C++（3 解）](<cpp/LT3158FindTheXorOfNumbersWhichAppearTwice.cpp>)

全局 **#1535 / 2000** · **22.01 分** · 简单 · 19_位运算 / 01_异或位掩码与统计

中国站 3158 · 美国站 3158 · Find the XOR of Numbers Which Appear Twice · 位运算、数组、哈希表

[中国站](https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/) · [美国站](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个数组 nums ，数组中的数字 要么 出现一次， 要么 出现两次。

请你返回数组中所有出现两次数字的按位 XOR 值，如果没有数字出现过两次，返回 0 。

1 <= nums.length <= 50
1 <= nums[i] <= 50
nums 中每个数字要么出现过一次，要么出现过两次。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [1,2,1,3]` | `1` |
| 2 | `nums = [1,2,3]` | `0` |

值域很小，计数后筛选即可。

## 03 · 先想一个直接做法

只把出现恰好两次的数异或起来。

## 04 · 找到瓶颈

值域很小，计数后筛选即可。一次遍历统计频次，再把频次为 $2$ 的键异或。

## 05 · 推导算法

<details>
<summary>查看推导 · 计数</summary>

只把出现恰好两次的数异或起来。值域很小，计数后筛选即可。 一次遍历统计频次，再把频次为 $2$ 的键异或。空则得到 $0$。 用 `Counter` 后 `reduce(xor, ...)` 得到答案，时间为线性。

**对照 Java 的关键语句**

1. 相同的比特异或得到 0，对同一个值异或两次会恢复原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [1,2,1,3]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `Counter(nums)` | `nums=[1,2,1,3]` | `{1:2,2:1,3:1}` |
| `cnt = Counter(nums)` | `nums=[1,2,1,3]` | `cnt={1:2,2:1,3:1}` |
| 逐项计算 `x` | `x=1, nums=[1,2,1,3]` | `1` |
| 返回 `reduce(xor, [x for x, v in cnt.items() if v == 2], 0)` | `nums=[1,2,1,3], cnt={1:2,2:1,3:1}` | `1` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

一次遍历统计频次，再把频次为 $2$ 的键异或。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **计数**。

相同的比特异或得到 0，对同一个值异或两次会恢复原值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. cnt、x 满足什么条件才执行下面的操作？
2. 用 x 计算这一轮的贡献

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int[] cnt = new int[51];
        int ans = 0;
        for (int x : nums) {
            if (/* TODO 1 · cnt、x 满足什么条件才执行下面的操作？ */) {
                ans ^= /* TODO 2 · 用 x 计算这一轮的贡献 */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 计数</summary>

```java
class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int[] cnt = new int[51];
        int ans = 0;
        for (int x : nums) {
            if (++cnt[x] == 2) {
                ans ^= x;
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3158FindTheXorOfNumbersWhichAppearTwice`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `duplicateNumbersXOR`。各语言的实现编号见第 11 节。

`python3 run.py --id 3158 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 3158 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `++cnt[x] == 2`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　异或满足 x⊕x=0，但 x 连续异或三次仍是 x。若重复项出现三次，仅靠成对抵消就不够。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 计数 | 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值或数组 nums 不同数字的个数。 |
| Java 2 · Python 2 · C++ 2 | 位运算 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。 |
| Java 3 · Python 3 · C++ 3 | 哈希表 | 时间 O(n)，空间 O(n) |

## 12 · 解法与取舍

先对照 **计数** 与 **位运算**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>计数 · 补充实现</summary>

```python
class Solution:
    def duplicateNumbersXOR(self, nums: list[int]) -> int:
        cnt = Counter(nums)
        return reduce(xor, [x for x, v in cnt.items() if v == 2], 0)
```

</details>

<details>
<summary>位运算</summary>

方法一使用哈希表，在 $1≤ nums[i]≤ 50$ 时空间可再压到常数。 一个 $64$ 位掩码足以标记每个值是否出现过；第二次见到便异或进答案。 遍历时若 $mask$ 第 $x$ 位已立则 $ans\oplus=x$，否则置位。无需额外数组。

</details>

<details>
<summary>哈希表</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「136 只出现一次的数字」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「只出现一次的数字」的位运算，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `duplicateNumbersXOR` using the Python version. With `nums=[1,2,1,3], cnt={1:2,2:1,3:1}`, the expression `reduce(xor, [x for x, v in cnt.items() if v == 2], 0)` returns `1`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [136 只出现一次的数字](<LT_0136_位运算_只出现一次的数字.md>) | 题面列出的相似题。对照「只出现一次的数字」的位运算，观察输入条件与返回值的变化。 |
| [137 只出现一次的数字 II](<LT_0137_位运算_只出现一次的数字_II.md>) | 题面列出的相似题。对照「只出现一次的数字 II」的位运算，观察输入条件与返回值的变化。 |
| [260 只出现一次的数字 III](<LT_0260_位运算_只出现一次的数字_III.md>) | 题面列出的相似题。对照「只出现一次的数字 III」的位运算，观察输入条件与返回值的变化。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/) · [美国站](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/) · [中文官方正文](https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/solutions/qiu-chu-chu-xian-liang-ci-shu-zi-de-xor-ppck7/)

官方正文列出 方法一：模拟。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md) · [Java3](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3158.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-xor-of-numbers-which-appear-twice.cpp)

公司样本命中 Google、Meta。F 频率 4.41，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 5。

</details>
