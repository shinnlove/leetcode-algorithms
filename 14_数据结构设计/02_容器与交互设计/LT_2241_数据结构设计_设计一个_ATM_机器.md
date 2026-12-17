# LT_2241_数据结构设计_设计一个_ATM_机器

[Java（1 解）](<java/LT2241DesignAnAtmMachine.java>) · [Python（1 解）](<python/lt2241_design_an_atm_machine.py>) · [C++（1 解）](<cpp/LT2241DesignAnAtmMachine.cpp>)

全局 **#1594 / 2000** · **21.67 分** · 中等 · 14_数据结构设计 / 02_容器与交互设计

中国站 2241 · 美国站 2241 · Design an ATM Machine · 贪心、设计、数组

[中国站](https://leetcode.cn/problems/design-an-atm-machine/) · [美国站](https://leetcode.com/problems/design-an-atm-machine/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

一个 ATM 机器，存有 5 种面值的钞票： 20 ， 50 ， 100 ， 200 和 500 美元。初始时，ATM 机是空的。用户可以用它存或者取任意数目的钱。

取款时，机器会优先取 较大 数额的钱。

比方说，你想取 $300 ，并且机器里有 2 张 $50 的钞票， 1 张 $100 的钞票和 1 张 $200 的钞票，那么机器会取出 $100 和 $200 的钞票。
但是，如果你想取 $600 ，机器里有 3 张 $200 的钞票和 1 张 $500 的钞票，那么取款请求会被拒绝，因为机器会先取出 $500 的钞票，然后无法取出剩余的 $100 。注意，因为有 $500 钞票的存在，机器 不能 取 $200 的钞票。

请你实现 ATM 类：

ATM() 初始化 ATM 对象。
void deposit(int[] banknotesCount) 分别存入 $20 ， $50 ， $100 ， $200 和 $500 钞票的数目。
int[] withdraw(int amount) 返回一个长度为 5 的数组，分别表示 $20 ， $50 ， $100 ， $200 和 $500 钞票的数目，并且更新 ATM 机里取款后钞票的剩余数量。如果无法取出指定数额的钱，请返回 [-1] （这种情况下 不 取出任何钞票）。

banknotesCount.length == 5
0 <= banknotesCount[i] <= 10^(9)
1 <= amount <= 10^(9)
总共 最多有 5000 次 withdraw 和 deposit 的调用。
函数 withdraw 和 deposit 至少各有 一次 调用。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["ATM","deposit","withdraw","deposit","withdraw","withdraw"]，参数 [[],[[0,0,1,2,1]],[600],[[0,1,0,1,1]],[600],[550]]` | `[null,null,[0,0,1,0,1],null,[-1],[0,1,0,0,1]]` |

用长度为 $5$ 的数组记下库存。

## 03 · 先想一个直接做法

面额只有五种，存取调用合计 $5000$ 次，金额可达 $10^9$。

## 04 · 找到瓶颈

按张模拟每一种组合不可行，题目要求尽量用大面额，这正是贪心取整。

## 05 · 推导算法

<details>
<summary>查看推导 · 模拟</summary>

面额只有五种，存取调用合计 $5000$ 次，金额可达 $10^9$。按张模拟每一种组合不可行，题目要求尽量用大面额，这正是贪心取整。 用长度为 $5$ 的数组记下库存。存款按位累加。取款从 $500$ 到 $20$ 依次取 $min(⌊ amount/d_i ⌋, cnt[i])$ 张；若最后仍有余额则整笔失败且不改库存，否则再扣减。面额数是常数，单次 $O(1)$。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 amount 的变化（节选）  100 → 100 → 0 → 0。
2. 边界自测  令 amount 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | `d=[20,50,100,200,500], m=5, cnt=[0,0,0,0,0]` | — |
| `deposit([0,0,1,2,1])` | `d=[20,50,100,200,500], m=5, cnt=[0,0,1,2,1]` | — |
| `withdraw(600)` | `d=[20,50,100,200,500], m=5, cnt=[0,0,0,2,0]` | `[0,0,1,0,1]` |
| `deposit([0,1,0,1,1])` | `d=[20,50,100,200,500], m=5, cnt=[0,1,0,3,1]` | — |
| `withdraw(600)` | `d=[20,50,100,200,500], m=5, cnt=[0,1,0,3,1]` | `[-1]` |
| `withdraw(550)` | `d=[20,50,100,200,500], m=5, cnt=[0,0,0,3,0]` | `[0,1,0,0,1]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

取款从 $500$ 到 $20$ 依次取 $min(⌊ amount/d_i ⌋, cnt[i])$ 张；若最后仍有余额则整笔失败且不改库存，否则再扣减。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **模拟**。

样例 1 中，观察本行执行后 amount 的变化（节选）  100 → 100 → 0 → 0。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 banknotesCount、i 计算这一轮的贡献
2. 从 amount、d、i、cnt 构造候选并选取所需极值
3. 用 ans、i 计算这一轮的贡献

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class ATM {
    private int[] d = {20, 50, 100, 200, 500};
    private int m = d.length;
    private long[] cnt = new long[5];

    public ATM() {
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < banknotesCount.length; ++i) {
            cnt[i] += /* TODO 1 · 用 banknotesCount、i 计算这一轮的贡献 */;
        }
    }

    public int[] withdraw(int amount) {
        int[] ans = new int[m];
        for (int i = m - 1; i >= 0; --i) {
            ans[i] = /* TODO 2 · 从 amount、d、i、cnt 构造候选并选取所需极值 */;
            amount -= ans[i] * d[i];
        }
        if (amount > 0) {
            return new int[] {-1};
        }
        for (int i = 0; i < m; ++i) {
            cnt[i] -= /* TODO 3 · 用 ans、i 计算这一轮的贡献 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 模拟</summary>

```java
class ATM {
    private int[] d = {20, 50, 100, 200, 500};
    private int m = d.length;
    private long[] cnt = new long[5];

    public ATM() {
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < banknotesCount.length; ++i) {
            cnt[i] += banknotesCount[i];
        }
    }

    public int[] withdraw(int amount) {
        int[] ans = new int[m];
        for (int i = m - 1; i >= 0; --i) {
            ans[i] = (int) Math.min(amount / d[i], cnt[i]);
            amount -= ans[i] * d[i];
        }
        if (amount > 0) {
            return new int[] {-1};
        }
        for (int i = 0; i < m; ++i) {
            cnt[i] -= ans[i];
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2241DesignAnAtmMachine`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `ATM`。各语言的实现编号见第 11 节。

`python3 run.py --id 2241 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 2241 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `amount > 0`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　数组删除中间元素后，后面的下标会改变。若用末尾元素补位，记得同步更新被移动元素的位置记录。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 对于 deposit 操作，我们只需要将对应面额的钞票数量加上即可。时间复杂度 O(1)。 对于 withdraw 操作，我们从大到小枚举每种面额的钞票，取出尽可能多且不超过 amount 的钞票，然后将 amount 减去取出的钞票面额之和，如果最后 amount 仍大于 0，说明无法取出 amount 的钞票，返回 -1 即可。否则，返回取出的钞票数量即可。时间复杂度 O(1)。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>模拟 · 补充实现</summary>

```python
class ATMV1:
    def __init__(self):
        self.d = [20, 50, 100, 200, 500]
        self.m = len(self.d)
        self.cnt = [0] * self.m

    def deposit(self, banknotesCount: list[int]) -> None:
        for i, x in enumerate(banknotesCount):
            self.cnt[i] += x

    def withdraw(self, amount: int) -> list[int]:
        ans = [0] * self.m
        for i in reversed(range(self.m)):
            ans[i] = min(amount // self.d[i], self.cnt[i])
            amount -= ans[i] * self.d[i]
        if amount > 0:
            return [-1]
        for i, x in enumerate(ans):
            self.cnt[i] -= x
        return ans

# Your ATMV1 object will be instantiated and called as such:
# obj = ATMV1()
# obj.deposit(banknotesCount)
# param_2 = obj.withdraw(amount)
```

</details>

## 13 · 面试追问

**把条件换成「2043 简易银行系统」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「简易银行系统」的模拟，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I would trace `deposit`, then `withdraw` on one instance of `ATM`. Which fields have to survive the call? The next operation must see the updated state.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2043 简易银行系统](<LT_2043_数据结构设计_简易银行系统.md>) | 题面列出的相似题。对照「简易银行系统」的模拟，观察输入条件与返回值的变化。 |
| [380 O(1) 时间插入、删除和获取随机元素](<LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素」的稠密数组与位置哈希，交换末项删除与本题的模拟各自维护什么状态。 |
| [348 设计井字棋](<LT_0348_数据结构设计_设计井字棋.md>) | 同一专题。比较「设计井字棋」的计数与本题的模拟各自维护什么状态。 |
| [622 设计循环队列](<LT_0622_数据结构设计_设计循环队列.md>) | 同一专题。比较「设计循环队列」的数组模拟与本题的模拟各自维护什么状态。 |
| [381 O(1) 时间插入、删除和获取随机元素 - 允许重复](<LT_0381_数据结构设计_O(1)_时间插入、删除和获取随机元素_-_允许重复.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素 - 允许重复」的哈希计数与本题的模拟各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/design-an-atm-machine/) · [美国站](https://leetcode.com/problems/design-an-atm-machine/) · [中文官方正文](https://leetcode.cn/problems/design-an-atm-machine/solutions/she-ji-yi-ge-atm-ji-qi-by-leetcode-solut-etxe/)

官方正文列出 方法一：维护每种钞票的剩余数目、模拟尝试取出钞票的过程。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2241.Design%20an%20ATM%20Machine/README.md)

公司样本命中 Google、Amazon。F 频率 5.07，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
