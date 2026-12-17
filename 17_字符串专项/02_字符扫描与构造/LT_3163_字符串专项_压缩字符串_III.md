# LT_3163_字符串专项_压缩字符串_III

[Java（2 解）](<java/LT3163StringCompressionIII.java>) · [Python（2 解）](<python/lt3163_string_compression_iii.py>) · [C++（2 解）](<cpp/LT3163StringCompressionIII.cpp>)

全局 **#0942 / 2000** · **31.20 分** · 中等 · 17_字符串专项 / 02_字符扫描与构造

中国站 3163 · 美国站 3163 · String Compression III · 字符串

[中国站](https://leetcode.cn/problems/string-compression-iii/) · [美国站](https://leetcode.com/problems/string-compression-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个字符串 word ，请你使用以下算法进行压缩：

从空字符串 comp 开始。当 word 不为空 时，执行以下操作：

移除 word 的最长单字符前缀，该前缀由单一字符 c 重复多次组成，且该前缀长度 最多 为 9 。
将前缀的长度和字符 c 追加到 comp 。

返回字符串 comp 。

1 <= word.length <= 2 * 10^(5)
word 仅由小写英文字母组成。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `word = "abcde"` | `"1a1b1c1d1e"` |
| 2 | `word = "aaaaaaaaaaaaaabb"` | `"9a5a2b"` |

手写下标容易在跨 $9$ 时出错。

## 03 · 先想一个直接做法

压缩规则是把连续相同字符写成次数（至多 $9$）加字符。

## 04 · 找到瓶颈

对每段 $k$ 反复取 $x=min(9,k)$ 追加 `str(x)+c`。

## 05 · 推导算法

<details>
<summary>查看推导 · 双指针</summary>

压缩规则是把连续相同字符写成次数（至多 $9$）加字符。手写下标容易在跨 $9$ 时出错。
`groupby` 已按字符分段，每段长度再按 $9$ 切开即可。
对每段 $k$ 反复取 $x=min(9,k)$ 追加 `str(x)+c`。一遍线性拼接。

我们可以利用双指针，统计每个字符的连续出现次数。假如当前字符 $c$ 连续出现了 $k$ 次，然后我们将 $k$ 划分成若干个 $x$，每个 $x$ 最大为 $9$，然后将 $x$ 和 $c$ 拼接起来，将每个 $x$ 和 $c$ 拼接起来到结果中。

最后返回结果即可。

**对照 Java 的关键语句**

1. 压缩规则是把连续相同字符写成次数（至多 9）加字符。手写下标容易在跨 9 时出错。 groupby 已按字符分段，每段长度再按 9 切开即可。 对每段 k 反复取 x=\min(9,k) 追加 str(x)+c。一遍线性拼接。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `word = "abcde"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = []` | — | `ans=[]` |
| `x = min(9, k)` | `k=1` | `x=1` |
| `ans.append(str(x) + c)` | `x=1, c="a", ans=[]` | `ans=["1a"]` |
| `ans.append(str(x) + c)` | `x=1, c="b", ans=["1a"]` | `ans=["1a","1b"]` |
| `ans.append(str(x) + c)` | `x=1, c="c", ans=["1a","1b"]` | `ans=["1a","1b","1c"]` |
| `k -= x` | `k=1, x=1` | `k=0` |
| `ans.append(str(x) + c)` | `x=1, c="e", ans=["1a","1b","1c","1d"]` | `ans=["1a","1b","1c","1d","1e"]` |
| 返回 `''.join(ans)` | `word="abcde", ans=["1a","1b","1c","1d","1e"]` | `"1a1b1c1d1e"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

一口气读到 11 个连续的 a，若每组最多只能写一个数字，应该在哪儿结束第一组，剩余几个留给下一组？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **双指针**。

压缩规则是把连续相同字符写成次数（至多 9）加字符。手写下标容易在跨 9 时出错。 groupby 已按字符分段，每段长度再按 9 切开即可。 对每段 k 反复取 x=\min(9,k) 追加 str(x)+c。一遍线性拼接。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. j、n、word 满足什么边界关系才继续循环？
2. k 满足什么边界关系才继续循环？
3. 从 k 构造候选并选取所需极值
4. 向 ans.append(x) 追加本轮生成的内容，检查 ans、x、word

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String compressedString(String word) {
        StringBuilder ans = new StringBuilder();
        int n = word.length();
        for (int i = 0; i < n;) {
            int j = i + 1;
            while (/* TODO 1 · j、n、word 满足什么边界关系才继续循环？ */) {
                ++j;
            }
            int k = j - i;
            while (/* TODO 2 · k 满足什么边界关系才继续循环？ */) {
                int x = /* TODO 3 · 从 k 构造候选并选取所需极值 */;
                /* TODO 4 · 向 ans.append(x) 追加本轮生成的内容，检查 ans、x、word */;
                k -= x;
            }
            i = j;
        }
        return ans.toString();
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 双指针</summary>

```java
class Solution {
    public String compressedString(String word) {
        StringBuilder ans = new StringBuilder();
        int n = word.length();
        for (int i = 0; i < n;) {
            int j = i + 1;
            while (j < n && word.charAt(j) == word.charAt(i)) {
                ++j;
            }
            int k = j - i;
            while (k > 0) {
                int x = Math.min(9, k);
                ans.append(x).append(word.charAt(i));
                k -= x;
            }
            i = j;
        }
        return ans.toString();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3163StringCompressionIII`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.parsing`。题目入口 `compressedString`。各语言的实现编号见第 11 节。

`python3 run.py --id 3163 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3163 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 双指针：压缩规则是把连续相同字符写成次数（至多 9）加字符。手写下标容易在跨 9 时出错。   `groupby` 已按字符分段，每段长度再按 9 切开即可。   对每段 k 反复取 x=\min(9,k) 追加 `str(x)+c`。一遍线性拼接。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 双指针 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 word 的长度。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间 O(n)，空间 O(n) |

## 12 · 解法与取舍

先对照 **双指针** 与 **逐项维护状态**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>双指针 · 补充实现</summary>

```python
class Solution:
    def compressedString(self, word: str) -> str:
        g = groupby(word)
        ans = []
        for c, v in g:
            k = len(list(v))
            while k:
                x = min(9, k)
                ans.append(str(x) + c)
                k -= x
        return "".join(ans)
```

</details>

<details>
<summary>逐项维护状态</summary>

完整实现位于本题的 Python 文件。返回处 `return ''.join(ans)` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「443 压缩字符串」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

读写分离，对连续段写字符与计数

</details>

## 14 · 英文回答

> I’ll walk through one step of `compressedString` using the Python version. With `word="abcde", ans=["1a","1b","1c","1d","1e"]`, the expression `''.join(ans)` returns `"1a1b1c1d1e"`.

> I keep two indices and use the current comparison to decide which one moves. I check where they stop, especially on very short inputs.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [443 压缩字符串](<../../02_双指针/01_相向与同向指针/LT_0443_双指针_压缩字符串.md>) | 读写分离，对连续段写字符与计数 |
| [1408 数组中的字符串匹配](<../04_模式匹配/LT_1408_字符串专项_数组中的字符串匹配.md>) | 暴力枚举：n\le 100 且每个词长度不超过 30，对每个词检查它是否出现在其余某个词中，时间约为 O(n^2L^2)，约束下可以接受。   不必构造字典树或 KMP：词互不相同，直接双重枚举并用子串判定即可收集答案 |
| [1545 找出第 N 个二进制字符串中的第 K 位](<LT_1545_字符串专项_找出第_N_个二进制字符串中的第_K_位.md>) | 分类讨论 + 递归：S_n 由 S_{n-1}+「 1」 +反转取反的 S_{n-1} 构成，长度 2^n-1。 n\le 20，整串长达百万，不必真正构造。   第 k 位若为 1 则必是中点（ k 为 2 的幂）；若在左半，等于 S_{n-1} 的第 k 位； |
| [1461 检查一个字符串是否包含所有长度为 K 的二进制子串](<../04_模式匹配/LT_1461_字符串专项_检查一个字符串是否包含所有长度为_K_的二进制子串.md>) | 哈希表：长度为 k 的二进制串共 2^k 种， k\le 20。若 s 的 k 子串个数不足 2^k，直接失败；否则把所有子串放入集合，看是否凑满 |
| [3614 用特殊操作处理字符串 II](<LT_3614_字符串专项_用特殊操作处理字符串_II.md>) | 倒推：与上一题不同，这里只需结果串的第 k 个字符，而 `#` 会使长度倍增，物化整串不可行。   先正演一遍只维护长度 m：字母加一，`*` 减一（下界 0），`#` 左移一位。若 k\ge m 则越界，返回 `'.'`。   再倒序把 k 映射回源字符 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/string-compression-iii/) · [美国站](https://leetcode.com/problems/string-compression-iii/) · [中文官方正文](https://leetcode.com/problems/string-compression-iii/editorial/)

官方正文列出 Approach: String Manipulation。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3163.String%20Compression%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3163.%20String%20Compression%20III)

公司样本命中 Google、Amazon、Meta。F 频率 8.30，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

</details>
