# LT_0751_位运算_IP_到_CIDR

[Java（3 解）](<LT0751IpToCidr.java>) · [Python（2 解）](<lt0751_ip_to_cidr.py>) · [C++（2 解）](<LT0751IpToCidr.cpp>)

全局 **#1875 / 2000** · **19.34 分** · 中等 · 19_位运算 / 01_异或位掩码与统计

中国站 751 · 美国站 751 · IP to CIDR · 位运算、字符串

## 题意与边界

IP地址 是一个格式化的 32位 无符号整数，每组 8位 被打印为一个十进制数字和，点字符 '.' 起到了分组的作用。 

 
 例如，二进制数 00001111 10001000 11111111 01101011 ( 为清晰起见增加了空格)被格式化为IP地址将是 “15.136.255.107” 。 
 

 CIDR块 是一种用来表示一组特定IP地址的格式。字符串形式，由基础IP地址、斜杠和前缀长度 k 组成。它所覆盖的地址是所有IP地址的 前 k 位 与基础IP地址相同的IP地址。 

 
 例如， “123.45.67.89/20” 是一个前缀长度为 20 的 CIDR块 。任何二进制表示形式匹配 01111011 00101101 0100xxxx xxxxxxxx 的IP地址，其中 x 可以是 0 或 1 ，都在CIDR块覆盖的集合中。 
 

 给你一个起始IP地址 ip 和我们需要覆盖的IP地址数量 n 。你的目标是使用 尽可能少的CIDR块 来 覆盖范围 [ip, ip + n - 1] 内的所有IP地址 。不应该覆盖范围之外的其他IP地址。 

 返回 包含IP地址范围的 CIDR块 的 最短 列表。如果有多个答案，返回其中 任何 一个 。

7 <= ip.length <= 15 
 ip 是一个有效的 IPv4 ，形式为 "a.b.c.d" ，其中 a , b , c , d 是 [0, 255] 范围内的整数 
 1 <= n <= 1000 
 每个隐含地址 ip + x ( x < n ) 都是有效的 IPv4 地址

输入 `["255.0.0.7",10]` → `["255.0.0.7/32","255.0.0.8/29","255.0.0.16/32"]`

输入 `["117.145.102.62",8]` → `["117.145.102.62/31","117.145.102.64/30","117.145.102.68/31"]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀和、位运算 | 时间 O(log n)，空间 O(log n) |
| Java 2 | 前后缀 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Java 3 | 位掩码 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 2 · C++ 2 | 位运算 | 时间 O(n)，空间 O(1) |

### 前缀和、位运算

把前缀累计量保存在树状数组，查询和单点更新逐层跳转。

```python
class Solution:
  def ipToCIDR(self, ip: str, n: int) -> list[str]:
    ans = []
    num = self._getNum(ip.split('.'))

    while n > 0:
      lowbit = num & -num
      count = self._maxLow(n) if lowbit == 0 else self._firstFit(lowbit, n)
      ans.append(self._getCIDR(num, self._getPrefix(count)))
      n -= count
      num += count

    return ans

  def _getNum(self, x: list[str]) -> int:
    num = 0
    for i in range(4):
      num = num * 256 + int(x[i])
    return num

  def _maxLow(self, n: int) -> int | None:
    """Returns the maximum i s.t. 2^i < n."""
    for i in range(32):
      if 1 << i + 1 > n:
        return 1 << i

  def _firstFit(self, lowbit: int, n: int) -> int:
    while lowbit > n:
      lowbit >>= 1
    return lowbit

  def _getCIDR(self, num: int, prefix: int) -> str:
    d = num & 255
    num >>= 8
    c = num & 255
    num >>= 8
    b = num & 255
    num >>= 8
    a = num & 255
    return '.'.join([str(s) for s in [a, b, c, d]]) + '/' + str(prefix)

  def _getPrefix(self, count: int) -> int | None:
    """
    e.g. count = 8 = 2^3 . prefix = 32 - 3 = 29
         count = 1 = 2^0 . prefix = 32 - 0 = 32
    """
    for i in range(32):
      if count == 1 << i:
        return 32 - i
```

### 前后缀

完整实现位于本题的 Java 文件。返回处 `return ((x >> 24) & 255) + "."` 给出了这一版最终取值的位置。

### 位掩码

完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。

### 位运算

完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT0751IpToCidr`，包名 `com.shinnlove.springall.algorithm.leetcode.bit_19.mask`。题目入口 `ipToCIDR`。每种语言的编号与上表一致。

`python3 run.py --id 751 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [93 复原 IP 地址](<../../10_回溯/02_约束搜索与剪枝/LT_0093_回溯_复原_IP_地址.md>) | 题面列出的相似题。对照「复原 IP 地址」的DFS，观察输入条件与返回值的变化。 |
| [468 验证IP地址](<../../17_字符串专项/03_解析与编码/LT_0468_字符串专项_验证IP地址.md>) | 题面列出的相似题。对照「验证IP地址」的模拟，观察输入条件与返回值的变化。 |
| [389 找不同](<LT_0389_位运算_找不同.md>) | 同一专题。比较「找不同」的计数与本题的前缀和、位运算各自维护什么状态。 |
| [1404 将二进制表示减到 1 的步骤数](<LT_1404_位运算_将二进制表示减到_1_的步骤数.md>) | 同一专题。比较「将二进制表示减到 1 的步骤数」的模拟与本题的前缀和、位运算各自维护什么状态。 |
| [405 数字转换为十六进制数](<LT_0405_位运算_数字转换为十六进制数.md>) | 同一专题。比较「数字转换为十六进制数」的题解实现与本题的前缀和、位运算各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/ip-to-cidr/) · [美国站](https://leetcode.com/problems/ip-to-cidr/) · [官方正文未核实](https://leetcode.com/problems/ip-to-cidr/editorial/)

[C++1 / Java1 / Python1](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/751.%20IP%20to%20CIDR) · [Java2](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_751.java) · [Java3](https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/java/751_IP_to_CIDR.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/ip-to-cidr.cpp)

公司样本命中 Google、Meta。F 频率 2.74，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
