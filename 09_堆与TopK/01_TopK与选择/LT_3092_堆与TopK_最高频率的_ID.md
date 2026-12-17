# LT_3092_堆与TopK_最高频率的_ID

[Java（2 解）](<java/LT3092MostFrequentIds.java>) · [Python（3 解）](<python/lt3092_most_frequent_ids.py>) · [C++（3 解）](<cpp/LT3092MostFrequentIds.cpp>)

全局 **#1631 / 2000** · **21.32 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3092 · 美国站 3092 · Most Frequent IDs · 数组、哈希表、有序集合、堆（优先队列）

[中国站](https://leetcode.cn/problems/most-frequent-ids/) · [美国站](https://leetcode.com/problems/most-frequent-ids/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

你需要在一个集合里动态记录 ID 的出现频率。给你两个长度都为 n 的整数数组 nums 和 freq ， nums 中每一个元素表示一个 ID ，对应的 freq 中的元素表示这个 ID 在集合中此次操作后需要增加或者减少的数目。

增加 ID 的数目： 如果 freq[i] 是正数，那么 freq[i] 个 ID 为 nums[i] 的元素在第 i 步操作后会添加到集合中。
减少 ID 的数目： 如果 freq[i] 是负数，那么 -freq[i] 个 ID 为 nums[i] 的元素在第 i 步操作后会从集合中删除。

请你返回一个长度为 n 的数组 ans ，其中 ans[i] 表示第 i 步操作后出现频率最高的 ID 数目 ，如果在某次操作后集合为空，那么 ans[i] 为 0 。

1 <= nums.length == freq.length <= 10^(5)
1 <= nums[i] <= 10^(5)
-10^(5) <= freq[i] <= 10^(5)
freq[i] != 0
输入保证任何操作后，集合中的元素出现次数不会为负数。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [2,3,2,1], freq = [3,2,-3,1]` | `[3,3,2,2]` |
| 2 | `nums = [5,5,3], freq = [2,-2,1]` | `[2,0,1]` |

次数可增可减，堆无法直接改旧值。

## 03 · 先想一个直接做法

动态维护每个 ID 的次数，每次操作后输出当前最大次数。

## 04 · 找到瓶颈

$n ≤ 10^5$，不能每次扫描。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表 + 优先队列（大根堆）</summary>

动态维护每个 ID 的次数，每次操作后输出当前最大次数。 $n ≤ 10^5$，不能每次扫描。 次数可增可减，堆无法直接改旧值。把过期次数记入懒删除表，堆顶若已过期则弹出。 哈希表存真实次数，另一表记某次次数被作废的个数；每次把新次数压入大根堆并清理堆顶。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 lazy 的变化（节选）  {0:1} → {0:2} → {0:2,3:1} → {0:3,3:0}。
2. 查 lazy 时，键 pq.peek() 不存在就按 0 处理。仅读取默认值不会向表里插入新键。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [2,3,2,1], freq = [3,2,-3,1]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = []` | — | `ans=[]` |
| `cnt[x] += f` | `x=2, f=3` | `cnt[2]=3` |
| `ans.append(0 if not pq else -pq[0])` | `pq=[-3], pq[0]=-3, ans=[]` | `ans=[3]` |
| `ans.append(0 if not pq else -pq[0])` | `pq=[-3,-2], pq[0]=-3, ans=[3]` | `ans=[3,3]` |
| `lazy[cnt[x]] += 1` | `cnt[2]=3, x=2` | `lazy[3]=1` |
| `heappush(pq, -cnt[x])` | `pq=[-3,-2], cnt[2]=0, x=2` | `pq=[-3,-2,0]` |
| `ans.append(0 if not pq else -pq[0])` | `pq=[-2,0], pq[0]=-2, ans=[3,3]` | `ans=[3,3,2]` |
| 返回 `ans` | `nums=[2,3,2,1], freq=[3,2,-3,1], ans=[3,3,2,2]` | `[3,3,2,2]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

把过期次数记入懒删除表，堆顶若已过期则弹出。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表 + 优先队列（大根堆）**。

样例 1 中，观察本行执行后 lazy 的变化（节选）  {0:1} → {0:2} → {0:2,3:1} → {0:3,3:0}。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新 lazy 的键值映射，考虑 cnt、x
2. pq、lazy 满足什么条件时还有元素可处理？
3. 更新 lazy 的键值映射，考虑 pq
4. 从 pq 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        Map<Integer, Long> cnt = new HashMap<>();
        Map<Long, Integer> lazy = new HashMap<>();
        int n = nums.length;
        long[] ans = new long[n];
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; ++i) {
            int x = nums[i], f = freq[i];
            /* TODO 1 · 更新 lazy 的键值映射，考虑 cnt、x */;
            cnt.merge(x, (long) f, Long::sum);
            pq.add(cnt.get(x));
            while (/* TODO 2 · pq、lazy 满足什么条件时还有元素可处理？ */) {
                /* TODO 3 · 更新 lazy 的键值映射，考虑 pq */;
            }
            ans[i] = /* TODO 4 · 从 pq 获取候选，判断是否同时移除 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表 + 优先队列（大根堆）</summary>

```java
class Solution {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        Map<Integer, Long> cnt = new HashMap<>();
        Map<Long, Integer> lazy = new HashMap<>();
        int n = nums.length;
        long[] ans = new long[n];
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; ++i) {
            int x = nums[i], f = freq[i];
            lazy.merge(cnt.getOrDefault(x, 0L), 1, Integer::sum);
            cnt.merge(x, (long) f, Long::sum);
            pq.add(cnt.get(x));
            while (!pq.isEmpty() && lazy.getOrDefault(pq.peek(), 0) > 0) {
                lazy.merge(pq.poll(), -1, Integer::sum);
            }
            ans[i] = pq.isEmpty() ? 0 : pq.peek();
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3092MostFrequentIds`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `mostFrequentIDs`。各语言的实现编号见第 11 节。

`python3 run.py --id 3092 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3092 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `lazy[cnt[x]] += 1` 改为 `lazy[cnt[x]] -= 1`，该位置的更新方向反了。本地样例 2 的参数为 `[[5,5,3],[2,-2,1]]`，修改后得到 `[2,2,2]`，参考结果为 `[2,0,1]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 哈希计数、有序集合 | 时间 O(nlog n)，空间 O(n) |
| Python 3 | 堆 | 时间 O(nlogn)，空间 O(n) |
| C++ 3 | 哈希表 + 有序集合 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **哈希表 + 优先队列（大根堆）** 与 **哈希计数、有序集合**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 + 优先队列（大根堆） · 补充实现</summary>

```python
class Solution:
    def mostFrequentIDs(self, nums: list[int], freq: list[int]) -> list[int]:
        cnt = Counter()
        lazy = Counter()
        ans = []
        pq = []
        for x, f in zip(nums, freq):
            lazy[cnt[x]] += 1
            cnt[x] += f
            heappush(pq, -cnt[x])
            while pq and lazy[-pq[0]] > 0:
                lazy[-pq[0]] -= 1
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappop(pq)
            ans.append(0 if not pq else -pq[0])
        return ans
```

</details>

<details>
<summary>哈希计数、有序集合</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

<details>
<summary>堆</summary>

代码使用有序索引。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

<details>
<summary>哈希表 + 有序集合</summary>

做法类似 2671. 频率跟踪器：

- 用哈希表 $cnt$ 记录 $x=nums[i]$ 的出现次数 $cnt[x]$（用 $freq$ 更新出现次数）。
- 用有序集合记录 $cnt[x]$ 的出现次数，从而可以 $O(log n)$ 知道最大的 $cnt[x]$ 是多少。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `mostFrequentIDs` using the Python version. With `nums=[2,3,2,1], freq=[3,2,-3,1], ans=[3,3,2,2]`, the expression `ans` returns `[3,3,2,2]`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的哈希表 + 优先队列（大根堆）各自维护什么状态。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的哈希表 + 优先队列（大根堆）各自维护什么状态。 |
| [2099 找到和最大的长度为 K 的子序列](<LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 同一专题。比较「找到和最大的长度为 K 的子序列」的排序与本题的哈希表 + 优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的哈希表 + 优先队列（大根堆）各自维护什么状态。 |
| [1942 最小未被占据椅子的编号](<LT_1942_堆与TopK_最小未被占据椅子的编号.md>) | 同一专题。比较「最小未被占据椅子的编号」的优先队列（小根堆）与本题的哈希表 + 优先队列（大根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/most-frequent-ids/) · [美国站](https://leetcode.com/problems/most-frequent-ids/) · [官方正文未核实](https://leetcode.com/problems/most-frequent-ids/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs) · [Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/most-frequent-ids.cpp) · [C++3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/c/README.md)

公司样本命中 Amazon。F 频率 5.02，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>
