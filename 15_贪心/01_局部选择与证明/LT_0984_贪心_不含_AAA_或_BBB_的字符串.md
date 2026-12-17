# LT_0984_贪心_不含_AAA_或_BBB_的字符串

[Java（1 解）](<java/LT0984StringWithoutAaaOrBbb.java>) · [Python（1 解）](<python/lt0984_string_without_aaa_or_bbb.py>) · [C++（1 解）](<cpp/LT0984StringWithoutAaaOrBbb.cpp>)

全局 **#1702 / 2000** · **20.76 分** · 中等 · 15_贪心 / 01_局部选择与证明

中国站 984 · 美国站 984 · String Without AAA or BBB · 贪心、字符串

[中国站](https://leetcode.cn/problems/string-without-aaa-or-bbb/) · [美国站](https://leetcode.com/problems/string-without-aaa-or-bbb/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定两个整数 a 和 b ，返回 任意 字符串 s ，要求满足：

s 的长度为 a + b ，且正好包含 a 个 'a' 字母与 b 个 'b' 字母；
子串 'aaa' 没有出现在 s 中；
子串 'bbb' 没有出现在 s 中。

0 <= a, b <= 100
对于给定的 a 和 b ，保证存在满足要求的 s

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `a = 1, b = 2` | `"abb"` |
| 2 | `a = 4, b = 1` | `"aabaa"` |

$a>b$ 时放 `aab`， $b>a$ 时放 `bba`，相等放 `ab`，最后把剩余单字母接上。

## 03 · 先想一个直接做法

用 $a$ 个 `'a'` 与 $b$ 个 `'b'` 构造不含 `aaa`/`bbb` 的串。

## 04 · 找到瓶颈

较多的字母应优先成对输出并夹一个较少的，以免局部堆积。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 构造</summary>

用 $a$ 个 `'a'` 与 $b$ 个 `'b'` 构造不含 `aaa`/`bbb` 的串。较多的字母应优先成对输出并夹一个较少的，以免局部堆积。 $a>b$ 时放 `aab`， $b>a$ 时放 `bba`，相等放 `ab`，最后把剩余单字母接上。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `a = 1, b = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = []` | — | `ans=[]` |
| 判断 `a > b` | `a=1, b=2` | `False` |
| 判断 `a < b` | `a=1, b=2` | `True` |
| `ans.append('bba')` | `ans=[]` | `ans=["bba"]` |
| `a, b = (a - 1, b - 2)` | `a=1, b=2` | `a=0, b=0` |
| 返回 `''.join(ans)` | `a=0, b=0, ans=["bba"]` | `"bba"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

若 a 比 b 多很多，想用 b 隔开连续的 a，每个空隙最多放几个 a？什么时候必须换一个字母？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 构造**。

$a>b$ 时放 `aab`， $b>a$ 时放 `bba`，相等放 `ab`，最后把剩余单字母接上。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. a、b 满足什么边界关系才继续循环？
2. 向 ans 追加本轮生成的内容
3. a、b 如何比较？注意等号归哪一侧
4. 向 ans 追加本轮生成的内容，检查 a

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String strWithout3a3b(int a, int b) {
        StringBuilder ans = new StringBuilder();
        while (/* TODO 1 · a、b 满足什么边界关系才继续循环？ */) {
            if (a > b) {
                /* TODO 2 · 向 ans 追加本轮生成的内容 */;
                a -= 2;
                b -= 1;
            } else if (/* TODO 3 · a、b 如何比较？注意等号归哪一侧 */) {
                ans.append("bba");
                a -= 1;
                b -= 2;
            } else {
                ans.append("ab");
                --a;
                --b;
            }
        }
        if (a > 0) {
            /* TODO 4 · 向 ans 追加本轮生成的内容，检查 a */;
        }
        if (b > 0) {
            /* TODO 5 · 向 ans 追加本轮生成的内容，检查 b */;
        }
        return ans.toString();
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 构造</summary>

```java
class Solution {
    public String strWithout3a3b(int a, int b) {
        StringBuilder ans = new StringBuilder();
        while (a > 0 && b > 0) {
            if (a > b) {
                ans.append("aab");
                a -= 2;
                b -= 1;
            } else if (a < b) {
                ans.append("bba");
                a -= 1;
                b -= 2;
            } else {
                ans.append("ab");
                --a;
                --b;
            }
        }
        if (a > 0) {
            ans.append("a".repeat(a));
        }
        if (b > 0) {
            ans.append("b".repeat(b));
        }
        return ans.toString();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0984StringWithoutAaaOrBbb`，包名 `com.shinnlove.springall.algorithm.leetcode.greedy_15.choice`。题目入口 `strWithout3a3b`。各语言的实现编号见第 11 节。

`python3 run.py --id 984 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 984 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `a > b`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　硬币面值为 1、3、4 时凑 6，先拿 4 要再拿两枚 1，而两枚 3 更好。看起来有利的局部规则也需要证明。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 构造 | 时间复杂度 O(a+b)。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>贪心 + 构造 · 补充实现</summary>

```python
class Solution:
    def strWithout3a3b(self, a: int, b: int) -> str:
        ans = []
        while a and b:
            if a > b:
                ans.append('aab')
                a, b = a - 2, b - 1
            elif a < b:
                ans.append('bba')
                a, b = a - 1, b - 2
            else:
                ans.append('ab')
                a, b = a - 1, b - 1
        if a:
            ans.append('a' * a)
        if b:
            ans.append('b' * b)
        return ''.join(ans)
```

</details>

## 13 · 面试追问

**如果找不到交换证明，还有哪些办法检查这个规则？**

<details>
<summary>展开参考思路</summary>

可以比较每一步后能到达的最远位置或剩余资源，证明当前策略始终不落后。小规模穷举对拍能找反例，但不能替代证明。

</details>

## 14 · 英文回答

> I’ll walk through one step of `strWithout3a3b` using the Python version. With `a=1, b=2`, the condition `a > b` evaluates to `False`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [678 有效的括号字符串](<LT_0678_贪心_有效的括号字符串.md>) | 同一专题。比较「有效的括号字符串」的动态规划与本题的贪心 + 构造各自维护什么状态。 |
| [763 划分字母区间](<LT_0763_贪心_划分字母区间.md>) | 同一专题。比较「划分字母区间」的贪心与本题的贪心 + 构造各自维护什么状态。 |
| [1903 字符串中的最大奇数](<LT_1903_贪心_字符串中的最大奇数.md>) | 同一专题。比较「字符串中的最大奇数」的逆序遍历与本题的贪心 + 构造各自维护什么状态。 |
| [3014 输入单词需要的最少按键次数 I](<LT_3014_贪心_输入单词需要的最少按键次数_I.md>) | 同一专题。比较「输入单词需要的最少按键次数 I」的贪心与本题的贪心 + 构造各自维护什么状态。 |
| [3228 将 1 移动到末尾的最大操作次数](<LT_3228_贪心_将_1_移动到末尾的最大操作次数.md>) | 同一专题。比较「将 1 移动到末尾的最大操作次数」的贪心与本题的贪心 + 构造各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/string-without-aaa-or-bbb/) · [美国站](https://leetcode.com/problems/string-without-aaa-or-bbb/) · [中文官方正文](https://leetcode.cn/problems/string-without-aaa-or-bbb/solutions/bu-han-aaa-huo-bbb-de-zi-fu-chuan-by-leetcode/)

官方正文列出 方法：贪心。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0984.String%20Without%20AAA%20or%20BBB/README.md)

公司样本命中 Google、Amazon。F 频率 4.16，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
