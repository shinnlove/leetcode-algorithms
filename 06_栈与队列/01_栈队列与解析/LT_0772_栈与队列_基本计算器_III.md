# LT_0772_栈与队列_基本计算器_III

[Java（3 解）](<java/LT0772BasicCalculatorIII.java>) · [Python（3 解）](<python/lt0772_basic_calculator_iii.py>) · [C++（3 解）](<cpp/LT0772BasicCalculatorIII.cpp>)

全局 **#0492 / 2000** · **41.58 分** · 困难 · 06_栈与队列 / 01_栈队列与解析

中国站 772 · 美国站 772 · Basic Calculator III · 栈、递归、数学、字符串

[中国站](https://leetcode.cn/problems/basic-calculator-iii/) · [美国站](https://leetcode.com/problems/basic-calculator-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

实现一个基本的计算器来计算简单的表达式字符串。

表达式字符串只包含非负整数，算符 + 、 - 、 * 、 / ，左括号 ( 和右括号 ) 。整数除法需要 向下截断 。

你可以假定给定的表达式总是有效的。所有的中间结果的范围均满足 [-2^(31), 2^(31) - 1] 。

注意： 你不能使用任何将字符串作为表达式求值的内置函数，比如 eval() 。

1 <= s <= 10^(4)
s 由整数、 '+' 、 '-' 、 '*' 、 '/' 、 '(' 和 ')' 组成
s 是一个 有效的 表达式

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "1+1"` | `2` |
| 2 | `s = "6-4/2"` | `4` |

乘除应立即与栈顶结合，加减只把带符号的数入栈，最后求和。

## 03 · 先想一个直接做法

表达式含加减乘除与括号，长度 $10^4$，需要按优先级求值。

## 04 · 找到瓶颈

队列顺序消费字符，避免反复切片。

## 05 · 推导算法

<details>
<summary>查看推导 · 按优先级解析括号表达式</summary>

表达式含加减乘除与括号，长度 $10^4$，需要按优先级求值。乘除应立即与栈顶结合，加减只把带符号的数入栈，最后求和。 括号相当于子表达式：遇到 `(` 递归算完到 `)`，返回值当作当前数字。队列顺序消费字符，避免反复切片。 $sign$ 记下上一个运算符，在运算符或结束时把 $num$ 按该运算压栈。整数除法向零取整。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,+] → [1,+,1]。
2. num 中已有的十进制数字先左移一位，再把读到的新数字放进个位。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `s = "1+1"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `c = q.popleft()` | `q=["1","+","1"]` | `c="1"` |
| `num = num * 10 + int(c)` | `num=0, c="1"` | `num=1` |
| 判断 `c in '+-*/)' or not q` | `c="+", q=["1"]` | `True` |
| `num, sign = (0, c)` | `c="+"` | `num=0, sign="+"` |
| 判断 `c.isdigit()` | `c="1", q=[]` | `True` |
| `stk.append(num)` | `num=1, stk=[1]` | `stk=[1,1]` |
| `dfs` 返回 | `q=[], stk=[1,1]` | `2` |
| 返回 `dfs(deque(s))` | `s="1+1"` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

同时有括号和乘除，可递归下降或双栈。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **按优先级解析括号表达式**。

样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,+] → [1,+,1]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 q 放入下一个候选，考虑 c
2. 调用 dfs，如何确定首个子问题的参数？
3. c 满足什么条件才执行下面的操作？
4. 补全递归参数和返回值，考虑 q

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int calculate(String s) {
        Deque<Character> q = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            /* TODO 1 · 向 q 放入下一个候选，考虑 c */;
        }
        return /* TODO 2 · 调用 dfs，如何确定首个子问题的参数？ */;
    }

    private int dfs(Deque<Character> q) {
        long num = 0;
        char sign = '+';
        List<Long> stk = new ArrayList<>();
        while (!q.isEmpty()) {
            char c = q.poll();
            if (/* TODO 3 · c 满足什么条件才执行下面的操作？ */) {
                num = num * 10 + (c - '0');
            }
            if (c == '(') {
                num = /* TODO 4 · 补全递归参数和返回值，考虑 q */;
            }
            if (/* TODO 5 · c、q 还要检查容器的什么状态？ */) {
                if (sign == '+') {
                    /* TODO 6 · 向 stk 写入本轮所需的元素，考虑 num */;
                } else if (sign == '-') {
                    stk.add(-num);
                } else if (sign == '*') {
                    stk.set(stk.size() - 1, stk.get(stk.size() - 1) * num);
                } else {
                    stk.set(stk.size() - 1, stk.get(stk.size() - 1) / num);
                }
                num = 0;
                sign = c;
            }
            if (c == ')') {
                break;
            }
        }
        long ans = 0;
        for (long x : stk) {
            ans += x;
        }
        return /* TODO 7 · 推导 dfs 的返回值，考虑 ans */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 按优先级解析括号表达式</summary>

```java
class Solution {
    public int calculate(String s) {
        Deque<Character> q = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            q.offer(c);
        }
        return dfs(q);
    }

    private int dfs(Deque<Character> q) {
        long num = 0;
        char sign = '+';
        List<Long> stk = new ArrayList<>();
        while (!q.isEmpty()) {
            char c = q.poll();
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            if (c == '(') {
                num = dfs(q);
            }
            if ("+-*/)".indexOf(c) >= 0 || q.isEmpty()) {
                if (sign == '+') {
                    stk.add(num);
                } else if (sign == '-') {
                    stk.add(-num);
                } else if (sign == '*') {
                    stk.set(stk.size() - 1, stk.get(stk.size() - 1) * num);
                } else {
                    stk.set(stk.size() - 1, stk.get(stk.size() - 1) / num);
                }
                num = 0;
                sign = c;
            }
            if (c == ')') {
                break;
            }
        }
        long ans = 0;
        for (long x : stk) {
            ans += x;
        }
        return (int) ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0772BasicCalculatorIII`，包名 `com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing`。题目入口 `calculate`。各语言的实现编号见第 11 节。

`python3 run.py --id 772 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 772 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 同时有括号和乘除，可递归下降或双栈。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 按优先级解析括号表达式 | 每个字符参与常数次词法或括号处理。时间 O(n)，操作数与调用栈最坏 O(n)。 |
| Java 2 · Python 2 · C++ 2 | 栈 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | Solve Isolated Expressions With 递归 | 时间: O(n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **按优先级解析括号表达式** 与 **栈**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>按优先级解析括号表达式 · 补充实现</summary>

```python
class Solution:
    def calculate(self, s: str) -> int:
        def dfs(q):
            num, sign, stk = 0, "+", []
            while q:
                # 从队首取出待扩展状态；新发现的状态从队尾加入。
                c = q.popleft()
                if c.isdigit():
                    num = num * 10 + int(c)
                if c == "(":
                    num = dfs(q)
                if c in "+-*/)" or not q:
                    match sign:
                        case "+":
                            stk.append(num)
                        case "-":
                            stk.append(-num)
                        case "*":
                            stk.append(stk.pop() * num)
                        case "/":
                            stk.append(int(stk.pop() / num))
                    num, sign = 0, c
                if c == ")":
                    break
            return sum(stk)

        return dfs(deque(s))
```

</details>

<details>
<summary>栈</summary>

This problem adds parentheses to the basic calculator, which introduces nested sub-expressions. We handle this by using a stack that can hold both numbers and operators. When we see an opening parenthesis, we save the current operator and reset our state. When we see a closing parenthesis, we evaluate everything inside, then retrieve the saved operator to continue. The stack essentially lets us pause the outer expression, fully evaluate the inner one, and resume.

</details>

<details>
<summary>Solve Isolated Expressions With 递归</summary>

Parentheses naturally suggest recursion. When we encounter an opening parenthesis, we can recursively evaluate everything inside it and treat the result as a single number. This makes the problem cleaner since each recursive call handles one level of nesting. The base case is a simple expression without parentheses, which we evaluate using the same logic as Basic Calculator II.

</details>

## 13 · 面试追问

**把条件换成「227 基本计算器 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

无括号但有乘除，先消化高优先级

</details>

## 14 · 英文回答

> I’ll walk through one step of `calculate` using the Python version. With `c="+", q=["1"]`, the condition `c in '+-*/)' or not q` evaluates to `True`.

> I use a queue to keep track of the next states to visit. I check when a state is first discovered to avoid unnecessary work.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [227 基本计算器 II](<LT_0227_栈与队列_基本计算器_II.md>) | 无括号但有乘除，先消化高优先级 |
| [394 字符串解码](<LT_0394_栈与队列_字符串解码.md>) | 数字不是操作数，而是后续括号片段的重复次数 |
| [682 棒球比赛](<LT_0682_栈与队列_棒球比赛.md>) | 栈保存有效回合得分 |
| [1910 删除一个字符串中所有出现的给定子字符串](<LT_1910_栈与队列_删除一个字符串中所有出现的给定子字符串.md>) | 暴力替换：s 与 part 长度分别不超过 10^3，反复寻找并删除一次出现的代价可接受，不必先构造自动机。   每次用库函数替换最左侧的 part，直到不再出现。删除后可能拼出新的 part，因此必须循环而非只扫一遍 |
| [224 基本计算器](<LT_0224_栈与队列_基本计算器.md>) | 支持括号和加减，保存符号上下文 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/basic-calculator-iii/) · [美国站](https://leetcode.com/problems/basic-calculator-iii/) · [官方正文未核实](https://leetcode.com/problems/basic-calculator-iii/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0772.Basic%20Calculator%20III/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/basic-calculator-iii.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 18.13，B 覆盖 12.45，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

</details>
