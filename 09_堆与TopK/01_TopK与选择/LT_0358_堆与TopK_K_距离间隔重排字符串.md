# LT_0358_堆与TopK_K_距离间隔重排字符串

[Java（3 解）](<java/LT0358RearrangeStringKDistanceApart.java>) · [Python（3 解）](<python/lt0358_rearrange_string_k_distance_apart.py>) · [C++（3 解）](<cpp/LT0358RearrangeStringKDistanceApart.cpp>)

全局 **#1356 / 2000** · **24.31 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 358 · 美国站 358 · Rearrange String k Distance Apart · 贪心、哈希表、字符串、计数、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/rearrange-string-k-distance-apart/) · [美国站](https://leetcode.com/problems/rearrange-string-k-distance-apart/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个非空的字符串 s 和一个整数 k ，你要将这个字符串 s 中的字母进行重新排列，使得重排后的字符串中相同字母的位置间隔距离 至少 为 k 。如果无法做到，请返回一个空字符串 "" 。

1 <= s.length <= 3 * 10^(5)
s 仅由小写英文字母组成
0 <= k <= s.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "aabbcc", k = 3` | `"abcabc"` |
| 2 | `s = "aaabc", k = 3` | `""` |

应优先消耗频次高的字母，并用冷却队列保证间距。

## 03 · 先想一个直接做法

重排使相同字母间距至少为 $k$。若间隔不够则无解。 小规模时可以枚举决策顺序，把最优结果留作对照。

## 04 · 找到瓶颈

若堆空而字符串未写完，说明冷却无法排开，返回空串。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 哈希表 + 优先队列（大根堆）</summary>

重排使相同字母间距至少为 $k$。若间隔不够则无解。应优先消耗频次高的字母，并用冷却队列保证间距。 大根堆按剩余次数取字母，写入后再放入长度为 $k$ 的冷却队列；队满则把仍有剩余的字母压回堆。若堆空而字符串未写完，说明冷却无法排开，返回空串。

**对照 Java 的关键语句**

1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
2. p 以 0 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
3. 样例 1 中，观察本行执行后 p 的变化（节选）  [1,0] → [1,2] → [1,1] → [0,0]。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `s = "aabbcc", k = 3`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pq = [(-v, c) for c, v in cnt.items()]` | `cnt={"a":2,"b":2,"c":2}` | `pq=[(-2,"a"),(-2,"b"),(-2,"c")]` |
| `heapify(pq)` | `pq=[(-2,"a"),(-2,"b"),(-2,"c")]` | `pq=[(-2,"a"),(-2,"b"),(-2,"c")]` |
| `ans.append(c)` | `c="a", ans=[]` | `ans=["a"]` |
| `q.append((v + 1, c))` | `v=-2, c="b", q=[(-1,"a")]` | `q=[(-1,"a"),(-1,"b")]` |
| `heappush(pq, e)` | `pq=[], e=(-1,"a")` | `pq=[(-1,"a")]` |
| `ans.append(c)` | `c="b", ans=["a","b","c","a"]` | `ans=["a","b","c","a","b"]` |
| `ans.append(c)` | `c="c", ans=["a","b","c","a","b"]` | `ans=["a","b","c","a","b","c"]` |
| 返回 `'' if len(ans) < len(s) else ''.join(ans)` | `s="aabbcc", k=3, ans=["a","b","c","a","b","c"]` | `"abcabc"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

大根堆按剩余次数取字母，写入后再放入长度为 $k$ 的冷却队列；队满则把仍有剩余的字母压回堆。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 哈希表 + 优先队列（大根堆）**。

cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新 cnt[c - 'a']，判断该处应增加还是减少
2. 向 ans 追加本轮生成的内容，检查 p
3. 用 q 推导 p 的取值
4. p 如何比较？注意等号归哪一侧

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String rearrangeString(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            /* TODO 1 · 更新 cnt[c - 'a']，判断该处应增加还是减少 */;
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < cnt.length; ++i) {
            if (cnt[i] > 0) {
                pq.offer(new int[] {cnt[i], i});
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        while (!pq.isEmpty()) {
            var p = pq.poll();
            p[0] -= 1;
            /* TODO 2 · 向 ans 追加本轮生成的内容，检查 p */;
            q.offerLast(p);
            if (q.size() >= k) {
                p = /* TODO 3 · 用 q 推导 p 的取值 */;
                if (/* TODO 4 · p 如何比较？注意等号归哪一侧 */) {
                    pq.offer(p);
                }
            }
        }
        return /* TODO 5 · 区分两种返回情况，检查 ans、s */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 哈希表 + 优先队列（大根堆）</summary>

```java
class Solution {
    public String rearrangeString(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < cnt.length; ++i) {
            if (cnt[i] > 0) {
                pq.offer(new int[] {cnt[i], i});
            }
        }
        Deque<int[]> q = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        while (!pq.isEmpty()) {
            var p = pq.poll();
            p[0] -= 1;
            ans.append((char) ('a' + p[1]));
            q.offerLast(p);
            if (q.size() >= k) {
                p = q.pollFirst();
                if (p[0] > 0) {
                    pq.offer(p);
                }
            }
        }
        return ans.length() < s.length() ? "" : ans.toString();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0358RearrangeStringKDistanceApart`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `rearrangeString`。各语言的实现编号见第 11 节。

`python3 run.py --id 358 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 358 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `len(ans) < len(s)` 改为 `len(ans) <= len(s)`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `["aabbcc",3]`，修改后得到 `""`，参考结果为 `"abcabc"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 哈希表 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。 |
| Java 2 · Python 2 · C++ 2 | 贪心 | 时间: O(N) 空间: O(K) |
| Java 3 · Python 3 · C++ 3 | 哈希计数 | 时间 O(26n) = O(n)，空间 O(26) = O(1) |

## 12 · 解法与取舍

先对照 **贪心 + 哈希表 + 优先队列（大根堆）** 与 **贪心**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 哈希表 + 优先队列（大根堆） · 补充实现</summary>

```python
class Solution:
    def rearrangeString(self, s: str, k: int) -> str:
        cnt = Counter(s)
        pq = [(-v, c) for c, v in cnt.items()]
        heapify(pq)
        q = deque()
        ans = []
        while pq:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            v, c = heappop(pq)
            ans.append(c)
            q.append((v + 1, c))
            if len(q) >= k:
                # 从队首取出待扩展状态；新发现的状态从队尾加入。
                e = q.popleft()
                if e[0]:
                    heappush(pq, e)
        return "" if len(ans) < len(s) else "".join(ans)
```

</details>

<details>
<summary>贪心</summary>

Instead of simulating character placement one by one, we can think of the problem in terms of segments. If the maximum frequency of any character is `maxFreq`, we need at least `maxFreq` segments. Characters with the highest frequency must appear in every segment, while those with lower frequencies can be distributed across fewer segments.

The idea is to first place all high-frequency characters (those appearing `maxFreq` or `maxFreq - 1` times) into their respective segments, ensuring they are spaced apart.

</details>

<details>
<summary>哈希计数</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「621 任务调度器」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「任务调度器」的贪心 + 构造，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `rearrangeString` using the Python version. With `s="aabbcc", k=3, ans=["a","b","c","a","b","c"]`, the expression `'' if len(ans) < len(s) else ''.join(ans)` returns `"abcabc"`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [621 任务调度器](<../02_多路归并与调度/LT_0621_堆与TopK_任务调度器.md>) | 题面列出的相似题。对照「任务调度器」的贪心 + 构造，观察输入条件与返回值的变化。 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 题面列出的相似题。对照「重构字符串」的哈希表，观察输入条件与返回值的变化。 |
| [2182 构造限制重复的字符串](<../../15_贪心/01_局部选择与证明/LT_2182_贪心_构造限制重复的字符串.md>) | 题面列出的相似题。对照「构造限制重复的字符串」的贪心，观察输入条件与返回值的变化。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/rearrange-string-k-distance-apart/) · [美国站](https://leetcode.com/problems/rearrange-string-k-distance-apart/) · [官方正文未核实](https://leetcode.com/problems/rearrange-string-k-distance-apart/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0358.Rearrange%20String%20k%20Distance%20Apart/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-string-k-distance-apart.md) · [C++3 / Java3 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/358.%20Rearrange%20String%20k%20Distance%20Apart)

公司样本命中 Google、Amazon。F 频率 6.71，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>
