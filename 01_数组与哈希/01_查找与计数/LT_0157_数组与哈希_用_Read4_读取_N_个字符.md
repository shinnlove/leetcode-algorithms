# LT_0157_数组与哈希_用_Read4_读取_N_个字符

[Java（1 解）](<java/LT0157ReadNCharactersGivenRead4.java>) · [Python（1 解）](<python/lt0157_read_n_characters_given_read4.py>) · [C++（1 解）](<cpp/LT0157ReadNCharactersGivenRead4.cpp>)

全局 **#1394 / 2000** · **23.63 分** · 简单 · 01_数组与哈希 / 01_查找与计数

中国站 157 · 美国站 157 · Read N Characters Given Read4 · 数组、交互、模拟

[中国站](https://leetcode.cn/problems/read-n-characters-given-read4/) · [美国站](https://leetcode.com/problems/read-n-characters-given-read4/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个文件，并且该文件只能通过给定的 read4 方法来读取，请实现一个方法使其能够读取 n 个字符。

read4 方法：

API read4 可以从文件中读取 4 个连续的字符，并且将它们写入缓存数组 buf 中。

返回值为实际读取的字符个数。

注意 read4() 自身拥有文件指针，很类似于 C 语言中的 FILE *fp 。

read4 的定义：

参数类型: char[] buf4
返回类型: int

注意: buf4[] 是目标缓存区不是源缓存区，read4 的返回结果将会复制到 buf4[] 当中。

下列是一些使用 read4 的例子：

File file("abcde"); // 文件名为 "abcde"， 初始文件指针 (fp) 指向 'a'
char[] buf4 = new char[4]; // 创建一个缓存区使其能容纳足够的字符
read4(buf4); // read4 返回 4。现在 buf4 = "abcd"，fp 指向 'e'
read4(buf4); // read4 返回 1。现在 buf4 = "e"，fp 指向文件末尾
read4(buf4); // read4 返回 0。现在 buf = ""，fp 指向文件末尾

read 方法：

通过使用 read4 方法，实现 read 方法。该方法可以从文件中读取 n 个字符并将其存储到缓存数组 buf 中。您 不能 直接操作文件。

返回值为实际读取的字符。

read 的定义：

参数类型: char[] buf, int n
返回类型: int

注意: buf[] 是目标缓存区不是源缓存区，你需要将结果写入 buf[] 中。

你 不能 直接操作该文件，文件只能通过 read4 获取而 不能 通过 read 。
read 函数只在每个测试用例调用一次。
你可以假定目标缓存数组 buf 保证有足够的空间存下 n 个字符。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `file = "abc", n = 4` | `3` |
| 2 | `file = "abcde", n = 5` | `5` |

循环调用 $read4$ 写入临时缓冲，再拷到目标，凑满 $n$ 或读到文件末尾即停。

## 03 · 先想一个直接做法

只能通过 $read4$ 读文件，且本题 $read$ 只调用一次。

## 04 · 找到瓶颈

需要的字符数可能不是 $4$ 的倍数，最后一次还可能不足 $4$ 个。

## 05 · 推导算法

<details>
<summary>查看推导 · 模拟</summary>

只能通过 $read4$ 读文件，且本题 $read$ 只调用一次。需要的字符数可能不是 $4$ 的倍数，最后一次还可能不足 $4$ 个。循环调用 $read4$ 写入临时缓冲，再拷到目标，凑满 $n$ 或读到文件末尾即停。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `file = "abc", n = 4`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `buf4 = [0] * 4` | — | `buf4=[0,0,0,0]` |
| `v = 5` | — | `v=5` |
| `v = read4(buf4)` | `buf4=[0,0,0,0]` | `v=3` |
| `buf[i] = buf4[j]` | `i=0, buf4[0]="a", j=0` | `buf[0]="a"` |
| `i += 1` | `i=0` | `i=1` |
| `i += 1` | `i=1` | `i=2` |
| `buf[i] = buf4[j]` | `i=2, buf4[2]="c", j=2` | `buf[2]="c"` |
| 返回 `i` | `buf=["a","b","c",""], n=4, i=3` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

只想读 6 个字符，第二次调用却又读到 4 个，这次该往目标数组里复制几个？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **模拟**。

循环调用 $read4$ 写入临时缓冲，再拷到目标，凑满 $n$ 或读到文件末尾即停。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. v 满足什么边界关系才继续循环？
2. 用 buf4、j 选取正确的下标并计算本轮的值
3. i、n 满足什么条件可立即得出结果？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution extends Reader4 {
    public int read(char[] buf, int n) {
        char[] buf4 = new char[4];
        int i = 0, v = 5;
        while (/* TODO 1 · v 满足什么边界关系才继续循环？ */) {
            v = read4(buf4);
            for (int j = 0; j < v; ++j) {
                buf[i++] = /* TODO 2 · 用 buf4、j 选取正确的下标并计算本轮的值 */;
                if (/* TODO 3 · i、n 满足什么条件可立即得出结果？ */) {
                    return n;
                }
            }
        }
        return i;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 模拟</summary>

```java
class Solution extends Reader4 {
    public int read(char[] buf, int n) {
        char[] buf4 = new char[4];
        int i = 0, v = 5;
        while (v >= 4) {
            v = read4(buf4);
            for (int j = 0; j < v; ++j) {
                buf[i++] = buf4[j];
                if (i >= n) {
                    return n;
                }
            }
        }
        return i;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0157ReadNCharactersGivenRead4`，包名 `com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup`。题目入口 `read`。各语言的实现编号见第 11 节。

`python3 run.py --id 157 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

```sh
python3 run.py --id 157 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `i >= n`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　找两个不同下标时，用单个 3 凑 6 不应成功。若允许当前项匹配自己，先写表就会出错。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 时间复杂度 O(n)。其中 n 为要读取的字符数目。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>模拟 · 补充实现</summary>

```python
"""
The read4 API is already defined for you.

    @param buf4, a list of characters
    @return an integer
    def read4(buf4):

# Below is an example of how the read4 API can be called.
file = File("abcdefghijk") # File is "abcdefghijk", initially file pointer (fp) points to 'a'
buf4 = [' '] * 4 # Create buffer with enough space to store characters
read4(buf4) # read4 returns 4. Now buf = ['a','b','c','d'], fp points to 'e'
read4(buf4) # read4 returns 4. Now buf = ['e','f','g','h'], fp points to 'i'
read4(buf4) # read4 returns 3. Now buf = ['i','j','k',...], fp points to end of file
"""

class Solution:
    def read(self, buf, n):
        """
        :type buf: Destination buffer (list[str])
        :type n: Number of characters to read (int)
        :rtype: The number of actual characters read (int)
        """
        i = 0
        buf4 = [0] * 4
        v = 5
        while v >= 4:
            v = read4(buf4)
            for j in range(v):
                buf[i] = buf4[j]
                i += 1
                if i >= n:
                    return n
        return i
```

</details>

## 13 · 面试追问

**把条件换成「158 用 Read4 读取 N 个字符 II - 多次调用」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「用 Read4 读取 N 个字符 II - 多次调用」的模拟，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `read` using the Python version. With `buf=["a","b","c",""], n=4, i=3`, the expression `i` returns `3`.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [158 用 Read4 读取 N 个字符 II - 多次调用](<LT_0158_数组与哈希_用_Read4_读取_N_个字符_II_-_多次调用.md>) | 题面列出的相似题。对照「用 Read4 读取 N 个字符 II - 多次调用」的模拟，观察输入条件与返回值的变化。 |
| [1929 数组串联](<LT_1929_数组与哈希_数组串联.md>) | 同一专题。比较「数组串联」的模拟与本题的模拟各自维护什么状态。 |
| [2352 相等行列对](<LT_2352_数组与哈希_相等行列对.md>) | 同一专题。比较「相等行列对」的模拟与本题的模拟各自维护什么状态。 |
| [1920 基于排列构建数组](<LT_1920_数组与哈希_基于排列构建数组.md>) | 同一专题。比较「基于排列构建数组」的模拟与本题的模拟各自维护什么状态。 |
| [2365 任务调度器 II](<LT_2365_数组与哈希_任务调度器_II.md>) | 同一专题。比较「任务调度器 II」的哈希表 + 模拟与本题的模拟各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/read-n-characters-given-read4/) · [美国站](https://leetcode.com/problems/read-n-characters-given-read4/) · [官方正文未核实](https://leetcode.com/problems/read-n-characters-given-read4/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0157.Read%20N%20Characters%20Given%20Read4/README.md)

公司样本命中 Google、Meta。F 频率 6.03，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 5。

</details>
