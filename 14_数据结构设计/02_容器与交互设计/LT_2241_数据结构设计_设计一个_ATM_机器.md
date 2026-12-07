# LT_2241_数据结构设计_设计一个_ATM_机器

[Java（1 解）](<LT2241DesignAnAtmMachine.java>) · [Python（1 解）](<lt2241_design_an_atm_machine.py>) · [C++（1 解）](<LT2241DesignAnAtmMachine.cpp>)

全局 **#1594 / 2000** · **21.67 分** · 中等 · 14_数据结构设计 / 02_容器与交互设计

中国站 2241 · 美国站 2241 · Design an ATM Machine · 贪心、设计、数组

## 题意与边界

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

输入 `[["ATM","deposit","withdraw","deposit","withdraw","withdraw"],[[],[[0,0,1,2,1]],[600],[[0,1,0,1,1]],[600],[550]]]` → `[null,null,[0,0,1,0,1],null,[-1],[0,1,0,0,1]]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 对于 deposit 操作，我们只需要将对应面额的钞票数量加上即可。时间复杂度 O(1)。 对于 withdraw 操作，我们从大到小枚举每种面额的钞票，取出尽可能多且不超过 amount 的钞票，然后将 amount 减去取出的钞票面额之和，如果最后 amount 仍大于 0，说明无法取出 amount 的钞票，返回 -1 即可。否则，返回取出的钞票数量即可。时间复杂度 O(1)。 |

### 模拟

面额只有五种，存取调用合计 $5000$ 次，金额可达 $10^9$。按张模拟每一种组合不可行，题目要求尽量用大面额，这正是贪心取整。 用长度为 $5$ 的数组记下库存。存款按位累加。取款从 $500$ 到 $20$ 依次取 $min(⌊ amount/d_i ⌋, cnt[i])$ 张；若最后仍有余额则整笔失败且不改库存，否则再扣减。面额数是常数，单次 $O(1)$。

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

## 三语源码与本地验证

Java 类 `LT2241DesignAnAtmMachine`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `ATM`。每种语言的编号与上表一致。

`python3 run.py --id 2241 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2043 简易银行系统](<LT_2043_数据结构设计_简易银行系统.md>) | 题面列出的相似题。对照「简易银行系统」的模拟，观察输入条件与返回值的变化。 |
| [380 O(1) 时间插入、删除和获取随机元素](<LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素」的稠密数组与位置哈希，交换末项删除与本题的模拟各自维护什么状态。 |
| [348 设计井字棋](<LT_0348_数据结构设计_设计井字棋.md>) | 同一专题。比较「设计井字棋」的计数与本题的模拟各自维护什么状态。 |
| [622 设计循环队列](<LT_0622_数据结构设计_设计循环队列.md>) | 同一专题。比较「设计循环队列」的数组模拟与本题的模拟各自维护什么状态。 |
| [381 O(1) 时间插入、删除和获取随机元素 - 允许重复](<LT_0381_数据结构设计_O(1)_时间插入、删除和获取随机元素_-_允许重复.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素 - 允许重复」的哈希计数与本题的模拟各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/design-an-atm-machine/) · [美国站](https://leetcode.com/problems/design-an-atm-machine/) · [中文官方正文](https://leetcode.cn/problems/design-an-atm-machine/solutions/she-ji-yi-ge-atm-ji-qi-by-leetcode-solut-etxe/)

官方正文列出 方法一：维护每种钞票的剩余数目、模拟尝试取出钞票的过程。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2241.Design%20an%20ATM%20Machine/README.md)

公司样本命中 Google、Amazon。F 频率 5.07，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
