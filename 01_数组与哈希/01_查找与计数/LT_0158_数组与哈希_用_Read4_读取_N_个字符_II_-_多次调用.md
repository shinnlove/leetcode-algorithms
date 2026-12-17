# LT_0158_数组与哈希_用_Read4_读取_N_个字符_II_-_多次调用

[Java（1 解）](<java/LT0158ReadNCharactersGivenRead4IiCallMultipleTimes.java>) · [Python（1 解）](<python/lt0158_read_n_characters_given_read4_ii_call_multiple_times.py>) · [C++（1 解）](<cpp/LT0158ReadNCharactersGivenRead4IiCallMultipleTimes.cpp>)

全局 **#1366 / 2000** · **24.10 分** · 困难 · 01_数组与哈希 / 01_查找与计数

中国站 158 · 美国站 158 · Read N Characters Given read4 II - Call Multiple Times · 数组、交互、模拟

[中国站](https://leetcode.cn/problems/read-n-characters-given-read4-ii-call-multiple-times/) · [美国站](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个文件 file ，并且该文件只能通过给定的 read4 方法来读取，请实现一个方法使其能够使 read 读取 n 个字符。 注意：你的 read 方法可能会被调用多次。

read4 的定义：

read4 API 从文件中读取 4 个连续的字符 ，然后将这些字符写入缓冲区数组 buf4 。

返回值是读取的实际字符数。

请注意， read4() 有其自己的文件指针，类似于 C 中的 FILE * fp 。

参数类型: char[] buf4
返回类型: int

注意: buf4[] 是目标缓存区不是源缓存区，read4 的返回结果将会复制到 buf4[] 当中。

下列是一些使用 read4 的例子：

File file("abcde"); // 文件名为 "abcde"， 初始文件指针 (fp) 指向 'a'
char[] buf4 = new char[4]; // 创建一个缓存区使其能容纳足够的字符
read4(buf4); // read4 返回 4。现在 buf4 = "abcd"，fp 指向 'e'
read4(buf4); // read4 返回 1。现在 buf4 = "e"，fp 指向文件末尾
read4(buf4); // read4 返回 0。现在 buf4 = ""，fp 指向文件末尾

read 方法：

通过使用 read4 方法，实现 read 方法。该方法可以从文件中读取 n 个字符并将其存储到缓存数组 buf 中。您 不能 直接操作 file 。

返回值为实际读取的字符。

read 的定义：

参数类型: char[] buf, int n
返回类型: int

注意: buf[] 是目标缓存区不是源缓存区，你需要将结果写入 buf[] 中。

注意：

1 <= file.length <= 500
file 由英语字母和数字组成
1 <= queries.length <= 10
1 <= queries[i] <= 500

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `file = "abc", queries = [1,2,1]` | `[1,2,0]` |
| 2 | `file = "abc", queries = [4,1]` | `[3,0]` |

多次调用之间文件指针只前进一次。

## 03 · 先想一个直接做法

与上一题不同， $read$ 会被多次调用，上次 $read4$ 多读的字符不能丢。

## 04 · 找到瓶颈

把 $4$ 格缓冲以及已用下标、实际长度做成实例状态：缓冲耗尽再调用 $read4$，否则先消费残留。

## 05 · 推导算法

<details>
<summary>查看推导 · 模拟</summary>

与上一题不同， $read$ 会被多次调用，上次 $read4$ 多读的字符不能丢。把 $4$ 格缓冲以及已用下标、实际长度做成实例状态：缓冲耗尽再调用 $read4$，否则先消费残留。多次调用之间文件指针只前进一次。

**对照 Java 的关键语句**

1. 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
2. 样例 1 中，观察本行执行后 size 的变化（节选）  3 → 0。

</details>

## 06 · 手动推演

每次调用的返回值只对应该次操作。按顺序收集结果，再和第 02 节核对。

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `file = "abc", queries = [1,2,1]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `self.buf4 = [None] * 4` | — | `self.buf4=[None,None,None,None]` |
| 判断 `self.i == self.size` | `self.i=0, self.size=0, buf=["","","",""]` | `True` |
| `buf[j] = self.buf4[self.i]` | `j=0, self.buf4[0]="a", self.i=0` | `buf[0]="a"` |
| `self.i += 1` | `self.i=0` | `self.i=1` |
| `buf[j] = self.buf4[self.i]` | `j=0, self.buf4[1]="b", self.i=1` | `buf[0]="b"` |
| `j += 1` | `j=1` | `j=2` |
| 判断 `self.size == 0` | `self.size=0, buf=["","","",""], n=1` | `True` |
| 返回 `j` | `buf=["","","",""], n=1, j=0` | `0` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

第一次只要 1 个字符，read4 却读了 4 个。第二次调用应该先从哪里取？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **模拟**。

边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. size 满足什么条件后可提前终止？
2. j、n、i 满足什么边界关系才继续循环？
3. 用 buf4、i 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution extends Reader4 {
    private char[] buf4 = new char[4];
    private int i;
    private int size;

    public int read(char[] buf, int n) {
        int j = 0;
        while (j < n) {
            if (i == size) {
                size = read4(buf4);
                i = 0;
                if (/* TODO 1 · size 满足什么条件后可提前终止？ */) {
                    break;
                }
            }
            while (/* TODO 2 · j、n、i 满足什么边界关系才继续循环？ */) {
                buf[j++] = /* TODO 3 · 用 buf4、i 选取正确的下标并计算本轮的值 */;
            }
        }
        return j;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 模拟</summary>

```java
class Solution extends Reader4 {
    private char[] buf4 = new char[4];
    private int i;
    private int size;

    public int read(char[] buf, int n) {
        int j = 0;
        while (j < n) {
            if (i == size) {
                size = read4(buf4);
                i = 0;
                if (size == 0) {
                    break;
                }
            }
            while (j < n && i < size) {
                buf[j++] = buf4[i++];
            }
        }
        return j;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0158ReadNCharactersGivenRead4IiCallMultipleTimes`，包名 `com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup`。题目入口 `read`。各语言的实现编号见第 11 节。

`python3 run.py --id 158 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 158 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `i == size`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　找两个不同下标时，用单个 3 凑 6 不应成功。若允许当前项匹配自己，先写表就会出错。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 读 n 个字符的调用耗时 O(n+1)，跨调用缓存最多 4 个字符，O(1) 辅助空间。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>模拟 · 补充实现</summary>

```python
class Solution:
    def __init__(self):
        self.buf4 = [None] * 4
        self.i = self.size = 0

    def read(self, buf: list[str], n: int) -> int:
        j = 0
        while j < n:
            if self.i == self.size:
                self.size = read4(self.buf4)
                self.i = 0
                if self.size == 0:
                    break
            while j < n and self.i < self.size:
                buf[j] = self.buf4[self.i]
                self.i += 1
                j += 1
        return j
```

</details>

## 13 · 面试追问

**把条件换成「157 用 Read4 读取 N 个字符」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「用 Read4 读取 N 个字符」的模拟，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `read` using the Python version. With `self.i=0, self.size=0, buf=["","","",""]`, the condition `self.i == self.size` evaluates to `True`.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [157 用 Read4 读取 N 个字符](<LT_0157_数组与哈希_用_Read4_读取_N_个字符.md>) | 题面列出的相似题。对照「用 Read4 读取 N 个字符」的模拟，观察输入条件与返回值的变化。 |
| [1929 数组串联](<LT_1929_数组与哈希_数组串联.md>) | 同一专题。比较「数组串联」的模拟与本题的模拟各自维护什么状态。 |
| [2352 相等行列对](<LT_2352_数组与哈希_相等行列对.md>) | 同一专题。比较「相等行列对」的模拟与本题的模拟各自维护什么状态。 |
| [1920 基于排列构建数组](<LT_1920_数组与哈希_基于排列构建数组.md>) | 同一专题。比较「基于排列构建数组」的模拟与本题的模拟各自维护什么状态。 |
| [2365 任务调度器 II](<LT_2365_数组与哈希_任务调度器_II.md>) | 同一专题。比较「任务调度器 II」的哈希表 + 模拟与本题的模拟各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/read-n-characters-given-read4-ii-call-multiple-times/) · [美国站](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/) · [官方正文未核实](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0158.Read%20N%20Characters%20Given%20read4%20II%20-%20Call%20Multiple%20Times/README.md)

公司样本命中 Google、Meta。F 频率 9.50，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>
