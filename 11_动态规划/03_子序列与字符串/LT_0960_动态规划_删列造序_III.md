# LT_0960_动态规划_删列造序_III

[Java（2 解）](<LT0960DeleteColumnsToMakeSortedIii.java>) · [Python（1 解）](<lt0960_delete_columns_to_make_sorted_iii.py>) · [C++（1 解）](<LT0960DeleteColumnsToMakeSortedIii.cpp>)

全局 **#1748 / 2000** · **20.53 分** · 困难 · 11_动态规划 / 03_子序列与字符串

中国站 960 · 美国站 960 · Delete Columns to Make Sorted III · 数组、字符串、动态规划

## 题意与边界

给定由<meta charset="UTF-8" /> n 个小写字母字符串组成的数组<meta charset="UTF-8" /> strs ，其中每个字符串长度相等。 

 选取一个删除索引序列，对于<meta charset="UTF-8" /> strs 中的每个字符串，删除对应每个索引处的字符。 

 比如，有<meta charset="UTF-8" /> strs = ["abcdef","uvwxyz"] ，删除索引序列<meta charset="UTF-8" /> {0, 2, 3} ，删除后为<meta charset="UTF-8" /> ["bef", "vyz"] 。 

 假设，我们选择了一组删除索引<meta charset="UTF-8" /> answer ，那么在执行删除操作之后，最终得到的数组的行中的 每个元素 都是按 字典序 排列的（即 (strs[0][0] <= strs[0][1] <= ... <= strs[0][strs[0].length - 1]) 和 (strs[1][0] <= strs[1][1] <= ... <= strs[1][strs[1].length - 1]) ，依此类推）。 

 请返回<meta charset="UTF-8" /> answer.length 的最小可能值 。

<meta charset="UTF-8" />

 
 n == strs.length 
 1 <= n <= 100 
 1 <= strs[i].length <= 100 
 strs[i] 由小写英文字母组成

输入 `[["babca","bbazb"]]` → `3`

输入 `[["edcba"]]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 动态规划 | 时间复杂度 O(n^2m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 strs 每个字符串的长度和数组的长度。 |
| Java 2 | 递归调用实现 | 时间复杂度：O(nm^2)，其中 n 是 strs 的长度，m 是 strs[i] 的长度。 空间复杂度：O(m)。 |

### 动态规划

可删任意列，使留下的列对每一行都非降，求最少删除。等价于在列下标上求最长“对所有行都非降”的子序列，删除数为 $n$ 减该长度。 $f[i]$ 以第 $i$ 列结尾，枚举 $j<i$ 且所有行 $s[j]≤ s[i]$ 时转移。

```python
class Solution:
    def minDeletionSize(self, strs: list[str]) -> int:
        n = len(strs[0])
        f = [1] * n
        for i in range(n):
            for j in range(i):
                if all(s[j] <= s[i] for s in strs):
                    f[i] = max(f[i], f[j] + 1)
        return n - max(f)
```

### 递归调用实现

考虑最多保留多少列。

如果 $n>1$ 呢？能不能用同样的套路（枚举选哪个）解决？学习一下 300 题，动手试一试吧！

定义 $f[i]$ 表示每个子序列都以 $i$ 列结尾时，最多保留的列数。

枚举子序列的倒数第二列是 $j$。如果对于每一行，$j$ 列的字母都不超过 $i$ 列的字母，那么和 300 题一样，用 $f[j] + 1$ 更新 $f[i]$ 的最大值。（代码先用 $f[j]$ 更新 $f[i]$ 的最大值，循环结束后再加一。）

注意 $i$ 列也可以单独形成一个长为 $1$ 的子序列。

答案为 $m - max(f)$。其中 $m$ 是 $strs[i]$ 的长度。

## 三语源码与本地验证

Java 类 `LT0960DeleteColumnsToMakeSortedIii`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.sequence`。题目入口 `minDeletionSize`。每种语言的编号与上表一致。

`python3 run.py --id 960 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [139 单词拆分](<LT_0139_动态规划_单词拆分.md>) | 同一专题。比较「单词拆分」的哈希表 + 动态规划与本题的动态规划各自维护什么状态。 |
| [140 单词拆分 II](<LT_0140_动态规划_单词拆分_II.md>) | 同一专题。比较「单词拆分 II」的回溯与本题的动态规划各自维护什么状态。 |
| [1048 最长字符串链](<LT_1048_动态规划_最长字符串链.md>) | 同一专题。比较「最长字符串链」的动态规划与本题的动态规划各自维护什么状态。 |
| [1639 通过给定词典构造目标字符串的方案数](<LT_1639_动态规划_通过给定词典构造目标字符串的方案数.md>) | 同一专题。比较「通过给定词典构造目标字符串的方案数」的预处理 + 记忆化搜索与本题的动态规划各自维护什么状态。 |
| [2707 字符串中的额外字符](<LT_2707_动态规划_字符串中的额外字符.md>) | 同一专题。比较「字符串中的额外字符」的哈希表 + 动态规划与本题的动态规划各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/) · [美国站](https://leetcode.com/problems/delete-columns-to-make-sorted-iii/) · [中文官方正文](https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/solutions/shan-lie-zao-xu-iii-by-leetcode-solution-4id0/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0960.Delete%20Columns%20to%20Make%20Sorted%20III/README.md) · [Java2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/115/d/960.md)

公司样本命中 Google、Amazon。F 频率 5.93，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。
