# LT_0535_数据结构设计_TinyURL_的加密与解密

[Java（2 解）](<java/LT0535EncodeAndDecodeTinyurl.java>) · [Python（2 解）](<python/lt0535_encode_and_decode_tinyurl.py>) · [C++（2 解）](<cpp/LT0535EncodeAndDecodeTinyurl.cpp>)

全局 **#0618 / 2000** · **37.69 分** · 中等 · 14_数据结构设计 / 02_容器与交互设计

中国站 535 · 美国站 535 · Encode and Decode TinyURL · 设计、哈希表、字符串、哈希函数

[中国站](https://leetcode.cn/problems/encode-and-decode-tinyurl/) · [美国站](https://leetcode.com/problems/encode-and-decode-tinyurl/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

TinyURL 是一种 URL 简化服务， 比如：当你输入一个 URL https://leetcode.com/problems/design-tinyurl 时，它将返回一个简化的URL http://tinyurl.com/4e9iAk 。请你设计一个类来加密与解密 TinyURL 。

加密和解密算法如何设计和运作是没有限制的，你只需要保证一个 URL 可以被加密成一个 TinyURL ，并且这个 TinyURL 可以用解密方法恢复成原本的 URL 。

实现 Solution 类：

Solution() 初始化 TinyURL 系统对象。
String encode(String longUrl) 返回 longUrl 对应的 TinyURL 。
String decode(String shortUrl) 返回 shortUrl 原本的 URL 。题目数据保证给定的 shortUrl 是由同一个系统对象加密的。

1 <= url.length <= 10^(4)
题目数据保证 url 是一个有效的 URL

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `参数列表 ["https://leetcode.com/problems/design-tinyurl"]` | `"https://leetcode.com/problems/design-tinyurl"` |

本题不要求短码不可预测，递增整数即可。

## 03 · 先想一个直接做法

需要可逆的短链：编码后能解码回原 URL。

## 04 · 找到瓶颈

哈希到固定短串可能碰撞，也要处理冲突表。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表</summary>

需要可逆的短链：编码后能解码回原 URL。哈希到固定短串可能碰撞，也要处理冲突表。 本题不要求短码不可预测，递增整数即可。哈希表保存 `id -> 长链`，短链是域名加上该 id；解码时取最后一段当键。编码、解码都是常数时间。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `"https://leetcode.com/problems/design-tinyurl"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `self.m = defaultdict()` | — | `self.m={}` |
| `self.idx = 0` | — | `self.idx=0` |
| `self.domain = 'https://tinyurl.com/'` | — | `self.domain="https://tinyurl.com/"` |
| `self.idx += 1` | `self.idx=0` | `self.idx=1` |
| `encode` 返回 | `self.domain="https://tinyurl.com/", self.idx=1` | `"https://tinyurl.com/1"` |
| `idx = shortUrl.split('/')[-1]` | `shortUrl="https://tinyurl.com/1"` | `idx="1"` |
| `decode` 返回 | `shortUrl="https://tinyurl.com/1", idx="1"` | `"https://leetcode.com/problems/design-tinyurl"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

短码到原始URL的映射：编码时分配未使用的短码并记录原URL，解码执行反向查询。面试需要明确去重、码空间、持久化和多节点冲突与本算法题单实例模型的区别。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表**。

编码、解码都是常数时间。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新 m 的键值映射，考虑 v、longUrl
2. 选取所需子串，注意右端点不计入结果

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Codec {
    private Map<String, String> m = new HashMap<>();
    private int idx = 0;
    private String domain = "https://tinyurl.com/";

    public String encode(String longUrl) {
        String v = String.valueOf(++idx);
        /* TODO 1 · 更新 m 的键值映射，考虑 v、longUrl */;
        return domain + v;
    }

    public String decode(String shortUrl) {
        int i = shortUrl.lastIndexOf('/') + 1;
        return /* TODO 2 · 选取所需子串，注意右端点不计入结果 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表</summary>

```java
class Codec {
    private Map<String, String> m = new HashMap<>();
    private int idx = 0;
    private String domain = "https://tinyurl.com/";

    public String encode(String longUrl) {
        String v = String.valueOf(++idx);
        m.put(v, longUrl);
        return domain + v;
    }

    public String decode(String shortUrl) {
        int i = shortUrl.lastIndexOf('/') + 1;
        return m.get(shortUrl.substring(i));
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0535EncodeAndDecodeTinyurl`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `Codec.encode / decode`。各语言的实现编号见第 11 节。

`python3 run.py --id 535 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 535 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 短码到原始URL的映射：编码时分配未使用的短码并记录原URL，解码执行反向查询。面试需要明确去重、码空间、持久化和多节点冲突与本算法题单实例模型的区别。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | 哈希索引在正常散列下每次查找、插入期望 O(1) 次桶访问，字符串读写另计字符数。存储随已编码 URL 的总长度增长。 |
| Java 2 · Python 2 · C++ 2 | List | 时间: O(1) for encode() and decode(). 空间: O(n * m) |

## 12 · 解法与取舍

先对照 **哈希表** 与 **List**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 · 补充实现</summary>

```python
class CodecV1:
    def __init__(self):
        self.m = defaultdict()
        self.idx = 0
        self.domain = 'https://tinyurl.com/'

    def encode(self, longUrl: str) -> str:
        """Encodes a URL to a shortened URL."""
        self.idx += 1
        self.m[str(self.idx)] = longUrl
        return f'{self.domain}{self.idx}'

    def decode(self, shortUrl: str) -> str:
        """Decodes a shortened URL to its original URL."""
        idx = shortUrl.split('/')[-1]
        return self.m[idx]

# Your CodecV1 object will be instantiated and called as such:
# codec = CodecV1()
# codec.decode(codec.encode(url))
```

</details>

<details>
<summary>List</summary>

The simplest way to create a URL shortener is to assign each long URL a unique integer ID based on its position in a list. The short URL is just the base URL plus this index. When decoding, we extract the index from the short URL and retrieve the original URL from the list. This approach is straightforward but the short URL length grows with the number of stored URLs.

</details>

## 13 · 面试追问

**为什么要测试一连串操作，不能只把每个接口单测一次？**

<details>
<summary>展开参考思路</summary>

一次删除可能留下过期索引，直到下次读取或重新插入同一个键才会暴露。可用慢速列表作为对照逐步检查。

</details>

## 14 · 英文回答

> I would start with a short sequence of calls to `Codec.encode / decode` and check the state after each call.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2013 检测正方形](<LT_2013_数据结构设计_检测正方形.md>) | 哈希表：总调用 \le 5000，坐标在 [0,1000]。每次 count 若枚举全部三点组合，最坏偏慢且实现繁琐。轴对齐正方形由一条水平边唯一确定另外两点。   用 cnt[x][y] 记录重点 |
| [1865 找出和为指定值的下标对](<LT_1865_数据结构设计_找出和为指定值的下标对.md>) | 哈希表：要支持修改 nums2 的一个元素，并查询 nums1[i]+nums2[j]=tot 的对数。 nums2 很长，每次查询双层枚举不可行。   nums1 长度不超过 10^3，对其枚举即可 |
| [353 贪吃蛇](<LT_0353_数据结构设计_贪吃蛇.md>) | 双端队列模拟：模拟贪吃蛇：越界或咬身结束，吃到食物变长。身体是队列，头尾变动频繁。   双端队列存身体（头在队首），集合判碰撞。先算新头：出界则 -1；吃到则加分且不丢尾，否则弹出尾并移出集合。再判新头是否在身上，最后入队。尾先移除才能正确处理「紧随旧尾」的格子 |
| [2043 简易银行系统](<LT_2043_数据结构设计_简易银行系统.md>) | 模拟：账户数与单次金额范围大，但每笔操作只改一两个余额。用数组按下标存余额，编号从 1 起故访问 account-1。   转账、取款先判编号合法且余额足够；存款只判编号。各操作 O(1) |
| [2296 设计一个文本编辑器](<LT_2296_数据结构设计_设计一个文本编辑器.md>) | 左右栈：文本编辑器要在光标处插入、删除，并左右移动，总操作量 2\times 10^4，单次文本长 40。若用字符串每次拼接，移动光标会反复复制。光标把文本分成左右两段，栈（或数组）在两端摊还 O(1) 增删 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/encode-and-decode-tinyurl/) · [美国站](https://leetcode.com/problems/encode-and-decode-tinyurl/) · [中文官方正文](https://leetcode.cn/problems/encode-and-decode-tinyurl/solutions/tinyurl-de-jia-mi-yu-jie-mi-by-leetcode-ty5yp/)

官方正文列出 方法一：自增、方法二：哈希生成、方法三：随机生成。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0535.Encode%20and%20Decode%20TinyURL/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/encode-and-decode-tinyurl.md)

公司样本命中 Google、Amazon、Meta。F 频率 14.79，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

</details>
