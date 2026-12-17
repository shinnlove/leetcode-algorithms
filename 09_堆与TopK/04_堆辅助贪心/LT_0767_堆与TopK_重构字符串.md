# LT_0767_堆与TopK_重构字符串

[Java（3 解）](<java/LT0767ReorganizeString.java>) · [Python（3 解）](<python/lt0767_reorganize_string.py>) · [C++（3 解）](<cpp/LT0767ReorganizeString.cpp>)

全局 **#0371 / 2000** · **47.32 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 767 · 美国站 767 · Reorganize String · 贪心、哈希表、字符串、计数、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/reorganize-string/) · [美国站](https://leetcode.com/problems/reorganize-string/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个字符串 s ，检查是否能重新排布其中的字母，使得任意两个相邻字符不相同。

返回 s 的任意可能的重新排列。若不可行，返回空字符串 "" 。

1 <= s.length <= 500
s 只包含小写字母

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "aab"` | `"aba"` |
| 2 | `s = "aaab"` | `""` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

重排使相邻字符不同。若某字符超过 $⌈ n/2⌉$ 次则不可能。

## 04 · 找到瓶颈

长度有限，先判断再隔位填充。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表</summary>

重排使相邻字符不同。若某字符超过 $⌈ n/2⌉$ 次则不可能。长度有限，先判断再隔位填充。
出现最多的字符先放在偶数下标，放满后从下标 $1$ 继续。这样最高频字符被尽量隔开。
按频次从大到小写入答案数组，越界则改到奇数位。

利用哈希表 cnt 统计字符串 s 中每个字符出现的次数。

若最大的出现次数 mx 大于 `(n + 1) / 2`，说明一定会存在两个相同字符相邻，直接返回 ''。

否则，按字符出现频率从大到小遍历，依次间隔 1 个位置填充字符。若位置大于等于 n，则重置为 1 继续填充。

Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。

**对照 Java 的关键语句**

1. 重排使相邻字符不同。若某字符超过 \lceil n/2\rceil 次则不可能。长度有限，先判断再隔位填充。 出现最多的字符先放在偶数下标，放满后从下标 1 继续。这样最高频字符被尽量隔开。 按频次从大到小写入答案数组，越界则改到奇数位。
2. cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `s = "aab"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `mx = max(cnt.values())` | `cnt={"a":2,"b":1}` | `mx=2` |
| `ans = [None] * n` | `n=3` | `ans=[None,None,None]` |
| `ans[i] = k` | `i=0, k="a"` | `ans[0]="a"` |
| `v -= 1` | `v=2` | `v=1` |
| `i += 2` | `i=0` | `i=2` |
| `ans[i] = k` | `i=2, k="a"` | `ans[2]="a"` |
| 判断 `i >= n` | `i=4, n=3, s="aab"` | `True` |
| 返回 `''.join(ans)` | `s="aab", ans=["a","b","a"]` | `"aba"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

当前最高频字符不能与上一个相同，用堆或隔位填充。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表**。

重排使相邻字符不同。若某字符超过 \lceil n/2\rceil 次则不可能。长度有限，先判断再隔位填充。 出现最多的字符先放在偶数下标，放满后从下标 1 继续。这样最高频字符被尽量隔开。 按频次从大到小写入答案数组，越界则改到奇数位。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新 cnt[t]，判断该处应增加还是减少
2. 从 mx、cnt、t 构造候选并选取所需极值
3. mx、n 满足什么条件可立即得出结果？
4. cnt、i 如何比较？注意等号归哪一侧

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String reorganizeString(String s) {
        int[] cnt = new int[26];
        int mx = 0;
        for (char c : s.toCharArray()) {
            int t = c - 'a';
            /* TODO 1 · 更新 cnt[t]，判断该处应增加还是减少 */;
            mx = /* TODO 2 · 从 mx、cnt、t 构造候选并选取所需极值 */;
        }
        int n = s.length();
        if (/* TODO 3 · mx、n 满足什么条件可立即得出结果？ */) {
            return "";
        }
        int k = 0;
        for (int v : cnt) {
            if (v > 0) {
                ++k;
            }
        }
        int[][] m = new int[k][2];
        k = 0;
        for (int i = 0; i < 26; ++i) {
            if (/* TODO 4 · cnt、i 如何比较？注意等号归哪一侧 */) {
                m[k++] = /* TODO 5 · 用 cnt、i 选取正确的下标并计算本轮的值 */;
            }
        }

        /* TODO 6 · 为 m 选择排序键和方向，考虑相等情况 */;
        k = 0;
        StringBuilder ans = new StringBuilder(s);
        for (int[] e : m) {
            int v = e[0], i = e[1];
            while (/* TODO 7 · v 满足什么边界关系才继续循环？ */) {
                ans.setCharAt(k, (char) ('a' + i));
                k += 2;
                if (/* TODO 8 · k、n 如何比较？注意等号归哪一侧 */) {
                    k = 1;
                }
            }
        }
        return ans.toString();
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表</summary>

```java
class Solution {
    public String reorganizeString(String s) {
        int[] cnt = new int[26];
        int mx = 0;
        for (char c : s.toCharArray()) {
            int t = c - 'a';
            ++cnt[t];
            mx = Math.max(mx, cnt[t]);
        }
        int n = s.length();
        if (mx > (n + 1) / 2) {
            return "";
        }
        int k = 0;
        for (int v : cnt) {
            if (v > 0) {
                ++k;
            }
        }
        int[][] m = new int[k][2];
        k = 0;
        for (int i = 0; i < 26; ++i) {
            if (cnt[i] > 0) {
                m[k++] = new int[] {cnt[i], i};
            }
        }

        Arrays.sort(m, (a, b) -> b[0] - a[0]);
        k = 0;
        StringBuilder ans = new StringBuilder(s);
        for (int[] e : m) {
            int v = e[0], i = e[1];
            while (v-- > 0) {
                ans.setCharAt(k, (char) ('a' + i));
                k += 2;
                if (k >= n) {
                    k = 1;
                }
            }
        }
        return ans.toString();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0767ReorganizeString`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `reorganizeString`。各语言的实现编号见第 11 节。

`python3 run.py --id 767 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 767 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 当前最高频字符不能与上一个相同，用堆或隔位填充。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

**改错一处会怎样？** 在 Python 解法 1 中，把 `mx > (n + 1) // 2` 改为 `mx >= (n + 1) // 2`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `["aab"]`，修改后得到 `""`，参考结果为 `"aba"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | Java 时间 O(n+Σ log Σ)，辅助空间 O(n+Σ)，含构造用字符数组；Σ=26。 ／ Python 时间复杂度 O(n log n)。其中 n 是字符串 s 的长度。 ／ C++ 时间 O(n+Σ log Σ)，辅助空间 O(n+Σ)，含构造用字符数组；Σ=26。 |
| Java 2 · Python 2 · C++ 2 | 贪心 + 哈希表 + 优先队列（大根堆） | 时间复杂度 O(n log n)。其中 n 是字符串 s 的长度。 |
| Java 3 · Python 3 · C++ 3 | Frequency Count | 时间: O(n) 空间: |

## 12 · 解法与取舍

先对照 **哈希表** 与 **贪心 + 哈希表 + 优先队列（大根堆）**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 · 补充实现</summary>

```python
class Solution:
    def reorganizeString(self, s: str) -> str:
        n = len(s)
        cnt = Counter(s)
        mx = max(cnt.values())
        if mx > (n + 1) // 2:
            return ''
        i = 0
        ans = [None] * n
        for k, v in cnt.most_common():
            while v:
                ans[i] = k
                v -= 1
                i += 2
                if i >= n:
                    i = 1
        return ''.join(ans)
```

</details>

<details>
<summary>贪心 + 哈希表 + 优先队列（大根堆）</summary>

隔位填充依赖「最多隔一个」这一特解。写成与「间隔 $k$」相同的堆+冷却队列，可复用到 $k=2$。
每次取当前剩余最多的字符，用过后进入长度为 $k$ 的队列，出队后再回堆。拼不出全长则失败。

先用哈希表 `cnt` 统计每个字母出现的次数，然后构建一个大根堆 `pq`，其中每个元素是一个 `(v, c)` 的元组，其中 `c` 是字母，`v` 是字母出现的次数。

重排字符串时，我们每次从堆顶弹出一个元素 `(v, c)`，将 `c` 添加到结果字符串中，并将 `(v-1, c)` 放入队列 `q` 中。当队列 `q` 的长度达到 $k$ （本题中 $k$ 为 2）及以上时，弹出队首元素，若此时 `v` 大于 0，则将队首元素放入堆中。循环，直至堆为空。

最后判断结果字符串的长度，若与 `s` 长度相等，则返回结果字符串，否则返回空串。

相似题目：

- 358. K 距离间隔重排字符串
- 1054. 距离相等的条形码

Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。

</details>

<details>
<summary>Frequency Count</summary>

To avoid adjacent duplicates, we should always place the most frequent remaining character, then the second most frequent. This greedy approach works because alternating between the two most common characters maximizes our ability to separate identical characters. If any character appears more than `(n + 1) / 2`, reorganization is impossible.

</details>

## 13 · 面试追问

**把条件换成「2542 最大子序列的分数」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

固定当前最小第二分量，再维护第一分量的最大 K 个和

</details>

## 14 · 英文回答

> I’ll walk through one step of `reorganizeString` using the Python version. With `i=4, n=3, s="aab"`, the condition `i >= n` evaluates to `True`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 固定当前最小第二分量，再维护第一分量的最大 K 个和 |
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [1405 最长快乐字符串](<LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |
| [632 最小区间](<../02_多路归并与调度/LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/reorganize-string/) · [美国站](https://leetcode.com/problems/reorganize-string/) · [中文官方正文](https://leetcode.cn/problems/reorganize-string/solutions/zhong-gou-zi-fu-chuan-by-leetcode-solution/)

官方正文列出 方法一：基于最大堆的贪心、方法二：基于计数的贪心。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md) · [C++3 / Java3 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorganize-string.md)

公司样本命中 Google、Amazon、Meta。F 频率 21.42，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
