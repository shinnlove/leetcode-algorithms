# LT_0960_动态规划_删列造序_III

[Java（2 解）](<java/LT0960DeleteColumnsToMakeSortedIii.java>) · [Python（1 解）](<python/lt0960_delete_columns_to_make_sorted_iii.py>) · [C++（1 解）](<cpp/LT0960DeleteColumnsToMakeSortedIii.cpp>)

全局 **#1748 / 2000** · **20.53 分** · 困难 · 11_动态规划 / 03_子序列与字符串

中国站 960 · 美国站 960 · Delete Columns to Make Sorted III · 数组、字符串、动态规划

[中国站](https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/) · [美国站](https://leetcode.com/problems/delete-columns-to-make-sorted-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定由 n 个小写字母字符串组成的数组 strs ，其中每个字符串长度相等。

选取一个删除索引序列，对于 strs 中的每个字符串，删除对应每个索引处的字符。

比如，有 strs = ["abcdef","uvwxyz"] ，删除索引序列 {0, 2, 3} ，删除后为 ["bef", "vyz"] 。

假设，我们选择了一组删除索引 answer ，那么在执行删除操作之后，最终得到的数组的行中的 每个元素 都是按 字典序 排列的（即 (strs[0][0] <= strs[0][1] <= ... <= strs[0][strs[0].length - 1]) 和 (strs[1][0] <= strs[1][1] <= ... <= strs[1][strs[1].length - 1]) ，依此类推）。

请返回 answer.length 的最小可能值 。

n == strs.length
1 <= n <= 100
1 <= strs[i].length <= 100
strs[i] 由小写英文字母组成

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `strs = ["babca","bbazb"]` | `3` |
| 2 | `strs = ["edcba"]` | `4` |

等价于在列下标上求最长“对所有行都非降”的子序列，删除数为 $n$ 减该长度。

## 03 · 先想一个直接做法

可删任意列，使留下的列对每一行都非降，求最少删除。

## 04 · 找到瓶颈

等价于在列下标上求最长“对所有行都非降”的子序列，删除数为 $n$ 减该长度。$f[i]$ 以第 $i$ 列结尾，枚举 $j<i$ 且所有行 $s[j]≤ s[i]$ 时转移。

## 05 · 推导算法

<details>
<summary>查看推导 · 动态规划</summary>

可删任意列，使留下的列对每一行都非降，求最少删除。等价于在列下标上求最长“对所有行都非降”的子序列，删除数为 $n$ 减该长度。 $f[i]$ 以第 $i$ 列结尾，枚举 $j<i$ 且所有行 $s[j]≤ s[i]$ 时转移。

**对照 Java 的关键语句**

1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `strs = ["babca","bbazb"]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `n = len(strs[0])` | `strs[0]="babca"` | `n=5` |
| `f = [1] * n` | `n=5` | `f=[1,1,1,1,1]` |
| 判断 `all((s[j] <= s[i] for s in strs))` | `j=0, i=1, strs=["babca","bbazb"]` | `False` |
| 判断 `all((s[j] <= s[i] for s in strs))` | `j=0, i=3, strs=["babca","bbazb"]` | `True` |
| `f[i] = max(f[i], f[j] + 1)` | `i=3, f[3]=1, f[0]=1` | `f[3]=2` |
| 取一项 | `n=5, strs=["babca","bbazb"]` | `i=4` |
| `f[i] = max(f[i], f[j] + 1)` | `i=4, f[4]=1, f[1]=1` | `f[4]=2` |
| 返回 `n - max(f)` | `strs=["babca","bbazb"], n=5, f=[1,1,1,2,2]` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

$f[i]$ 以第 $i$ 列结尾，枚举 $j<i$ 且所有行 $s[j]≤ s[i]$ 时转移。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **动态规划**。

写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. s、j、i 应满足哪种字符匹配条件？
2. 比较可行的状态转移，确定最优值，留意 f、i、j
3. 用 n、f 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs[0].length();
        int[] f = new int[n];
        Arrays.fill(f, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                boolean ok = true;
                for (String s : strs) {
                    if (/* TODO 1 · s、j、i 应满足哪种字符匹配条件？ */) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    f[i] = /* TODO 2 · 比较可行的状态转移，确定最优值，留意 f、i、j */;
                }
            }
        }
        return /* TODO 3 · 用 n、f 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 动态规划</summary>

```java
class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs[0].length();
        int[] f = new int[n];
        Arrays.fill(f, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                boolean ok = true;
                for (String s : strs) {
                    if (s.charAt(j) > s.charAt(i)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    f[i] = Math.max(f[i], f[j] + 1);
                }
            }
        }
        return n - Arrays.stream(f).max().getAsInt();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0960DeleteColumnsToMakeSortedIii`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.sequence`。题目入口 `minDeletionSize`。各语言的实现编号见第 11 节。

`python3 run.py --id 960 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 960 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `max(f[i], f[j] + 1)` 改为 `max(f[i], f[j])`，漏掉了一次偏移。本地样例 1 的参数为 `[["babca","bbazb"]]`，修改后得到 `4`，参考结果为 `3`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 动态规划 | 时间复杂度 O(n^2m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 strs 每个字符串的长度和数组的长度。 |
| Java 2 | 递归调用实现 | 时间复杂度：O(nm^2)，其中 n 是 strs 的长度，m 是 strs[i] 的长度。 空间复杂度：O(m)。 |

## 12 · 解法与取舍

先对照 **动态规划** 与 **递归调用实现**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>动态规划 · 补充实现</summary>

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

</details>

<details>
<summary>递归调用实现</summary>

考虑最多保留多少列。

如果 $n>1$ 呢？能不能用同样的套路（枚举选哪个）解决？学习一下 300 题，动手试一试吧！

定义 $f[i]$ 表示每个子序列都以 $i$ 列结尾时，最多保留的列数。

枚举子序列的倒数第二列是 $j$。如果对于每一行，$j$ 列的字母都不超过 $i$ 列的字母，那么和 300 题一样，用 $f[j] + 1$ 更新 $f[i]$ 的最大值。（代码先用 $f[j]$ 更新 $f[i]$ 的最大值，循环结束后再加一。）

注意 $i$ 列也可以单独形成一个长为 $1$ 的子序列。

答案为 $m - max(f)$。其中 $m$ 是 $strs[i]$ 的长度。

</details>

## 13 · 面试追问

**为什么很多字符串递推表要多留一行或一列？**

<details>
<summary>展开参考思路</summary>

下标 0 表示空前缀。它能自然处理删除完所有字符或从空串开始构造的情形，也统一了第一行和第一列的转移。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minDeletionSize` using the Python version. With `j=0, i=1, strs=["babca","bbazb"]`, the condition `all((s[j] <= s[i] for s in strs))` evaluates to `False`.

> I define a state for each smaller problem and start with the base cases. I choose the evaluation order so every dependency is ready before I use it.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [139 单词拆分](<LT_0139_动态规划_单词拆分.md>) | 同一专题。比较「单词拆分」的哈希表 + 动态规划与本题的动态规划各自维护什么状态。 |
| [140 单词拆分 II](<LT_0140_动态规划_单词拆分_II.md>) | 同一专题。比较「单词拆分 II」的回溯与本题的动态规划各自维护什么状态。 |
| [1048 最长字符串链](<LT_1048_动态规划_最长字符串链.md>) | 同一专题。比较「最长字符串链」的动态规划与本题的动态规划各自维护什么状态。 |
| [1639 通过给定词典构造目标字符串的方案数](<LT_1639_动态规划_通过给定词典构造目标字符串的方案数.md>) | 同一专题。比较「通过给定词典构造目标字符串的方案数」的预处理 + 记忆化搜索与本题的动态规划各自维护什么状态。 |
| [2707 字符串中的额外字符](<LT_2707_动态规划_字符串中的额外字符.md>) | 同一专题。比较「字符串中的额外字符」的哈希表 + 动态规划与本题的动态规划各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/) · [美国站](https://leetcode.com/problems/delete-columns-to-make-sorted-iii/) · [中文官方正文](https://leetcode.cn/problems/delete-columns-to-make-sorted-iii/solutions/shan-lie-zao-xu-iii-by-leetcode-solution-4id0/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0960.Delete%20Columns%20to%20Make%20Sorted%20III/README.md) · [Java2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/115/d/960.md)

公司样本命中 Google、Amazon。F 频率 5.93，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>
