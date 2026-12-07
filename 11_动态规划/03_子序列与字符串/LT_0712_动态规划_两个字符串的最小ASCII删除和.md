# LT_0712_动态规划_两个字符串的最小ASCII删除和

[Java（1 解）](<LT0712MinimumAsciiDeleteSumForTwoStrings.java>) · [Python（2 解）](<lt0712_minimum_ascii_delete_sum_for_two_strings.py>) · [C++（2 解）](<LT0712MinimumAsciiDeleteSumForTwoStrings.cpp>)

全局 **#1691 / 2000** · **20.95 分** · 中等 · 11_动态规划 / 03_子序列与字符串

中国站 712 · 美国站 712 · Minimum ASCII Delete Sum for Two Strings · 字符串、动态规划、最长公共子序列

## 题意与边界

给定两个字符串 s1 和 s2 ，返回 使两个字符串相等所需删除字符的 ASCII 值的最小和 。

1 <= s1.length, s2.length <= 1000 
 s1 和 s2 由小写英文字母组成

输入 `["sea","eat"]` → `231`

输入 `["delete","leet"]` → `403`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 动态规划 | 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 s_1 和 s_2 的长度。 |
| Python 2 · C++ 2 | 动态规划 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |

### 动态规划

要使两串相等，只能删除字符，代价为被删字符的 ASCII 之和。长度至多 $1000$，若对每个对齐位置递归删除，子问题会大量重叠。 这与编辑距离同类：若末字符相同则不必删；否则必须删掉其中一侧的末字符，并累加其码值。空串对另一串的代价是该串全部码值之和。 令 $f[i][j]$ 为前缀 $s_1[:i]$ 与 $s_2[:j]$ 的最小删除和，按上述转移填表，答案为 $f[m][n]$。时间与空间均为 $O(mn)$。

```python
class Solution:
    def minimumDeleteSum(self, s1: str, s2: str) -> int:
        m, n = len(s1), len(s2)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(1, m + 1):
            f[i][0] = f[i - 1][0] + ord(s1[i - 1])
        for j in range(1, n + 1):
            f[0][j] = f[0][j - 1] + ord(s2[j - 1])
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if s1[i - 1] == s2[j - 1]:
                    f[i][j] = f[i - 1][j - 1]
                else:
                    f[i][j] = min(
                        f[i - 1][j] + ord(s1[i - 1]), f[i][j - 1] + ord(s2[j - 1])
                    )
        return f[m][n]
```

### 动态规划

看到玩字符串+最优问题，一定是DP没错了。我们已经做过了求LCS的问题，当时的dp的结果是个数。这个题改成ASCII就好。思路和我们[583. Delete Operation for Two Strings][1]基本一致。

583这个题的做法是求个数，所以每个位置如果相等的话，就+1，而这个题求ASCII，所以相等的话加上ASCII。

对于 DP 的问题，最重要的是找到合适的状态和状态转移方程。其实直接使用LCS的ASCII之和作为状态就行了。 

题目所求为使得两个字符串 ascii 和相同的最小删除字符 ascii 和，所以我们设 dp[i][j] 为 s1 前 i 个字符与 s2 前 j 个字符得到LCS所需的ASCII和。 

那么我们开始构造转移方程： 

对于 s1[0...i−1] 和 s2[0...j−1] 的 LCS的ASCII的和应该是这样的：

1. 若 s1[i−1]==s2[j−1] ，则 dp[i][j]=C[i−1][j−1] + ord(s1[i-1])
1. 若不相等，则 s1[i−1], s2[j−1] 选择删除一个，
dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])

这里应该还是比较容易理解的，即LCS的字符数不变。


## 三语源码与本地验证

Java 类 `LT0712MinimumAsciiDeleteSumForTwoStrings`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.sequence`。题目入口 `minimumDeleteSum`。每种语言的编号与上表一致。

`python3 run.py --id 712 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [72 编辑距离](<LT_0072_动态规划_编辑距离.md>) | 题面列出的相似题。对照「编辑距离」的动态规划，观察输入条件与返回值的变化。 |
| [300 最长递增子序列](<LT_0300_动态规划_最长递增子序列.md>) | 题面列出的相似题。对照「最长递增子序列」的贪心维护最小末尾 + 二分，观察输入条件与返回值的变化。 |
| [583 两个字符串的删除操作](<LT_0583_动态规划_两个字符串的删除操作.md>) | 题面列出的相似题。对照「两个字符串的删除操作」的动态规划，观察输入条件与返回值的变化。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-ascii-delete-sum-for-two-strings/) · [美国站](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/) · [中文官方正文](https://leetcode.cn/problems/minimum-ascii-delete-sum-for-two-strings/solutions/liang-ge-zi-fu-chuan-de-zui-xiao-asciish-xllf/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0712.Minimum%20ASCII%20Delete%20Sum%20for%20Two%20Strings/README.md) · [C++2 / Python2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/712.%20Minimum%20ASCII%20Delete%20Sum%20for%20Two%20Strings%20%E4%B8%A4%E4%B8%AA%E5%AD%97%E7%AC%A6%E4%B8%B2%E7%9A%84%E6%9C%80%E5%B0%8FASCII%E5%88%A0%E9%99%A4%E5%92%8C.md)

公司样本命中 Google、Meta。F 频率 4.35，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
