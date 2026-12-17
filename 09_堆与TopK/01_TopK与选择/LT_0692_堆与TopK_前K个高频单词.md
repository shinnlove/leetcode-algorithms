# LT_0692_堆与TopK_前K个高频单词

[Java（3 解）](<java/LT0692TopKFrequentWords.java>) · [Python（3 解）](<python/lt0692_top_k_frequent_words.py>) · [C++（3 解）](<cpp/LT0692TopKFrequentWords.cpp>)

全局 **#0383 / 2000** · **46.78 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 692 · 美国站 692 · Top K Frequent Words · 字典树、数组、哈希表、字符串、桶排序、计数、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/top-k-frequent-words/) · [美国站](https://leetcode.com/problems/top-k-frequent-words/)

## 01 · 读懂题目

旅行网站想在首页展示搜索次数最多的 k 个目的地。每次搜索留下一个小写单词。同一城市反复出现，用来增加次数，但只能占榜单的一个位置。先按次数从多到少排，同频按单词字典序从小到大排，最后返回前 k 个**不同**的单词。题目保证 k 至少为 1，且不超过不同单词的数量。

把目的地换回单词就是原题。熟悉 SQL 的话，可以先写出需求。

```sql
SELECT destination, COUNT(*) AS frequency
FROM search_history
GROUP BY destination
ORDER BY frequency DESC, destination ASC
LIMIT 3;
```

## 02 · 样例拆解

```java
String[] words = {"tokyo", "shanghai", "paris", "tokyo",
                  "london", "paris", "tokyo", "shanghai"};
int k = 3;
```

| 名次 | 单词 | 次数 | 理由 |
|---:|---|---:|---|
| 1 | tokyo | 3 | 次数最多 |
| 2 | paris | 2 | 同为 2 次，p 在 s 前 |
| 3 | shanghai | 2 | 进入前三，排在 paris 后 |
| 4 | london | 1 | 字典序靠前也不能越过更高频的词 |

答案为 `["tokyo","paris","shanghai"]`。把 k 改成 2，答案变成 `["tokyo","paris"]`。这次字典序直接决定谁能入选。

| 原题输入 | k | 输出 |
|---|---:|---|
| `["i","love","leetcode","i","love","coding"]` | 2 | `["i","love"]` |
| `["the","day","is","sunny","the","the","the","sunny","is","is"]` | 4 | `["the","is","sunny","day"]` |

第二组中 the 出现 4 次，is 为 3 次，sunny 为 2 次，day 为 1 次。

## 03 · 先写出直接方案

对每个不同单词重新遍历输入计算频率，再按排行榜顺序排序。每次扫描都在重复做相同的统计。若一共 n 条记录、U 个不同单词，光统计就需要 O(nU) 次匹配。

换成 `HashMap<String,Integer>`，一次遍历即可统计完所有词。把键复制到 `ArrayList`，按次数降序、同频按字典序升序排序，最后取 `subList(0, k)`。

## 04 · 找到瓶颈

如果有 100 万个不同目的地，只展示前 10 名，给第 11 名到第 100 万名排序有什么用？尝试只保留暂时领先的 10 个。挑战者到来时，先想清楚该把它跟榜上的哪一名比较。

## 05 · 推导算法

<details>
<summary>为什么取最大的 k 个，却用小顶堆？</summary>

暂时领先的城市有东京 100 次、上海 80 次、巴黎 60 次。伦敦有 90 次，应当替换巴黎。接下来北京有 70 次，只和新的最后一名上海比较，就能决定不录取。

因此要让**最先该被淘汰的词**处于堆顶。先完成所有计数，再把每个不同词依次放进堆。如果堆的大小达到 k+1，弹出最弱的那个，可能弹出的正是新加入的词。

处理完前 j 个不同词后，堆保留其中最好的 min(j,k) 个。此前落选的词至少已被 k 个词超过，计数固定后它们不可能再上榜。下一轮只需在原榜单和新候选之间做一次淘汰。

| 规则 | 排行榜展示优先 | 小顶堆淘汰优先 |
|---|---|---|
| 频率不同 | 高的排前，`Integer.compare(countB, countA)` | 低的先出，`Integer.compare(countA, countB)` |
| 频率相同 | 字典序小的排前，`a.compareTo(b)` | 字典序大的先出，`b.compareTo(a)` |

</details>

## 06 · 手动推演

<details>
<summary>看 paris 如何在同频时挤进前两名</summary>

设 k = 2。为方便演示，选定一种遍历顺序。表中将保留者按展示顺序列出，堆内部只保证堆顶优先。

| 新词 | 刚加入后需淘汰谁 | 保留者 | 此时堆顶 |
|---|---|---|---|
| shanghai × 2 | 暂无 | shanghai | shanghai |
| tokyo × 3 | 暂无 | tokyo、shanghai | shanghai |
| paris × 2 | shanghai，字典序较大 | tokyo、paris | paris |
| london × 1 | london，频率最低 | tokyo、paris | paris |

连续 `poll()` 先得到 paris，后得到 tokyo。翻转后才是展示顺序。换一种 `HashMap` 遍历顺序，比较器仍然会留下相同的两个词。

</details>

## 07 · 分级提示

<details>
<summary>提示 1 · 从计数开始</summary>

`getOrDefault` 需要两个参数，传单词和缺省计数 0。完成统计后，遍历 `frequency.keySet()`，每个词只入堆一次。

</details>

<details>
<summary>提示 2 · 同频时谁应先出堆？</summary>

把 a 设为 shanghai，b 设为 paris。如果要让 shanghai 先出，比较器应该返回负数。试着代入两个方向的 `compareTo`。

</details>

<details>
<summary>提示 3 · 列表为什么要翻转？</summary>

堆顶是最后一名。重复取堆顶会按名次倒序写入列表。先在原列表上调用 `Collections.reverse`，再返回同一个列表。

</details>

## 08 · Java 练习骨架

<details>
<summary>补上 6 个 TODO。需要导入 java.util.*</summary>

```java
public List<String> topKFrequent(String[] words, int k) {
    Map<String, Integer> frequency = new HashMap<>();
    for (String word : words) {
        // TODO 1 累加词频
    }
    PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
        int countA = frequency.get(a);
        int countB = frequency.get(b);
        if (countA == countB) {
            // TODO 2 同频时谁更应该被淘汰？
        }
        // TODO 3 不同频时谁先出堆？
    });
    for (String word : frequency.keySet()) {
        // TODO 4 入堆，超过 k 时淘汰一人
    }
    List<String> result = new ArrayList<>();
    while (!heap.isEmpty()) {
        // TODO 5 取堆顶并写入结果
    }
    // TODO 6 调整展示顺序
    return result;
}
```

</details>

## 09 · 完整实现

<details>
<summary>先核对全量排序版，Java 8 可用</summary>

```java
import java.util.*;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> frequency = new HashMap<>();
        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }
        List<String> unique = new ArrayList<>(frequency.keySet());
        unique.sort((a, b) -> {
            int countA = frequency.get(a), countB = frequency.get(b);
            return countA == countB
                    ? a.compareTo(b)
                    : Integer.compare(countB, countA);
        });
        return new ArrayList<>(unique.subList(0, k));
    }
}
```

`subList` 取半开区间并返回原列表的视图。这里复制出结果，使它不再持有完整榜单。源码 Java Method1 排序的是原始输入，再跳过连续重复项，代价见第 12 节。

</details>

<details>
<summary>再核对大小为 k 的小顶堆，Java 8 可用</summary>

```java
import java.util.*;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> frequency = new HashMap<>();
        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        // 低频的先走，同频时字典序大的先走。
        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            int countA = frequency.get(a);
            int countB = frequency.get(b);
            if (countA == countB) {
                return b.compareTo(a);
            }
            return Integer.compare(countA, countB);
        });

        for (String word : frequency.keySet()) {
            heap.offer(word);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        List<String> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            result.add(heap.poll());
        }
        Collections.reverse(result);
        return result;
    }
}
```

源码 Java Method2 用局部 `record T` 携带词频，需新版 JDK。此处直接存单词，用统计完的 Map 查询次数。元素入堆后不要改变比较依据，否则队列不会自动重排。

</details>

## 10 · 用反例排查错误

| 现象 | 原因 | 自查 |
|---|---|---|
| `["b","a","b","a"]` 取 1 个却返回 b | 同频的淘汰方向写反 | 手算 `"a".compareTo("b")` 的符号 |
| 输出包含多个 tokyo | 入堆时重复遍历原始输入 | 只遍历去重后的键 |
| 直接复制堆后翻转，输出仍然乱序 | 迭代器没有排序保证 | 连续调用 `poll()` |
| `return Collections.reverse(result)` 编译失败 | 方法返回 `void`，在原列表上操作 | 调用后另写 `return result` |
| 全是同一个词却找不到结果 | 分桶方案漏扫下标 n | 用 `["shanghai","shanghai"]`、k = 1 检查 |

**Java 方法速查**　整数用静态方法 `Integer.compare(x, y)`，字符串用实例方法 `x.compareTo(y)`。变量 `countB` 区分大小写，`heap.poll()` 的括号不能省略。反转现有顺序用 `Collections.reverse(list)`，创建逆序比较器才用 `Collections.reverseOrder()`。

## 11 · 复杂度分析

n 是总词数，U 是不同词数。计数用平均 O(n) 时间。每个不同词至多进堆一次，最多执行 U 次出堆，包含最后的提取。总时间为平均 O(n + U log(k + 1))，含计数表和结果的空间为 O(U + k)。这里只看单词级操作，若最大词长 L 不受限，哈希或字典序比较还可能花 O(L) 时间。

## 12 · 三语实现的取舍

| 位置 | 实际算法 | 平均时间 | 额外空间含结果 |
|---|---|---|---|
| Java 1 | 统计后排序原始 n 个词，再去重，修改输入顺序 | O(n log n) | O(n) |
| Python 1、C++ 1、上面的全量排序版 | 只排序 U 个不同词 | O(n + U log U) | O(U) |
| 三语 2 | 哈希表 + 小顶堆 | O(n + U log(k + 1)) | O(U + k) |
| Java 3 | 哈希表 + TreeSet，保存全部不同词 | O(n + U log U) | O(U) |
| Python 3、C++ 3 | 频次分桶 + 候选排序 | O(n + B log B) | O(n) |

B 是包括边界同频词在内的全部候选数。若所有词只出现一次，即使仅取第一名，最后一桶也有 U 个候选。因此不能把这份分桶实现一概写成线性时间。

## 13 · 面试追问

**每台机器只上报本地前 k，能找到全局前 k 吗？** 如果同一词的记录会分散在多台机器上，就可能漏掉全局冠军。令 k = 1。第一台记录 a 6 次、x 5 次，第二台记录 b 6 次、x 5 次。两台都漏报了共 10 次的 x。

先按单词分组归并完整频率，让每个词只在一个分区参加排名。各分区使用相同的比较规则选前 k，再合并这些候选。分区里没入选的词已经被至少 k 个完整计数的词超过，无法进入全局前 k。

## 14 · 英文回答

> **Why do you use a min-heap to find the most frequent words?**
>
> I need quick access to the weakest candidate. The word with the lowest count comes out first. For a tie, I remove the word that comes later alphabetically. After each insertion, I remove the root if the heap has more than k entries. Polling gives me the winners in reverse order, so I reverse the list before returning it.

## 15 · 关联练习

先做 703，练习只维护入选门槛。再做 973，把保留目标换成距离最小，重新推导比较器。

| 对照题 | 复习时对照什么 |
|---|---|
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 从保留最大频率改为保留最小距离，堆顶要放哪一个点？ |
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 利用两个数组的有序性，每轮只扩展刚被选中的候选。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 先算相邻元素之和，再分别选最大和最小的若干条分界。 |
| [703 数据流中的第 K 大元素](<LT_0703_堆与TopK_数据流中的第_K_大元素.md>) | 只求第 k 大，无需输出整张榜单。找到堆顶就可以停下。 |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 需要同时维护中位数两侧的边界，试着分成两个方向相反的堆。 |

### 运行与导出

Java 包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`，类名 `LT0692TopKFrequentWords`。在仓库根目录执行以下命令。将 `--lang java` 替换为 `--lang python` 或 `--lang cpp` 可验证其他语言。

```shell
python3 run.py --id 692 --lang java
python3 run.py --id 692 --lang java --method 2 --export
python3 tests/test_guided_examples.py
```

最后一行会运行三道酒店场景题的 Python 边界用例。

### 题解与数据来源

[中国站](https://leetcode.cn/problems/top-k-frequent-words/) · [美国站](https://leetcode.com/problems/top-k-frequent-words/) · [中文官方正文](https://leetcode.cn/problems/top-k-frequent-words/solutions/qian-kge-gao-pin-dan-ci-by-leetcode-solu-3qk0/)

官方正文列出 方法一：哈希表 + 排序、方法二：优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0692_top_k_frequent_words/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/top-k-frequent-words.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 20.88，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
