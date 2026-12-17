# LT_0355_堆与TopK_设计推特

[Java（1 解）](<java/LT0355DesignTwitter.java>) · [Python（2 解）](<python/lt0355_design_twitter.py>) · [C++（1 解）](<cpp/LT0355DesignTwitter.cpp>)

全局 **#0668 / 2000** · **36.22 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 355 · 美国站 355 · Design Twitter · 设计、哈希表、链表、堆（优先队列）

[中国站](https://leetcode.cn/problems/design-twitter/) · [美国站](https://leetcode.com/problems/design-twitter/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

设计一个简化版的推特(Twitter)，可以让用户实现发送推文，关注/取消关注其他用户，能够看见关注人（包括自己）的最近 10 条推文。

实现 Twitter 类：

Twitter() 初始化简易版推特对象
void postTweet(int userId, int tweetId) 根据给定的 tweetId 和 userId 创建一条新推文。每次调用此函数都会使用一个不同的 tweetId 。
List<Integer> getNewsFeed(int userId) 检索当前用户新闻推送中最近 10 条推文的 ID 。新闻推送中的每一项都必须是由用户关注的人或者是用户自己发布的推文。推文必须 按照时间顺序由最近到最远排序 。
void follow(int followerId, int followeeId) ID 为 followerId 的用户开始关注 ID 为 followeeId 的用户。
void unfollow(int followerId, int followeeId) ID 为 followerId 的用户不再关注 ID 为 followeeId 的用户。

1 <= userId, followerId, followeeId <= 500
0 <= tweetId <= 10^(4)
所有推特的 ID 都互不相同
postTweet 、 getNewsFeed 、 follow 和 unfollow 方法最多调用 3 * 10^(4) 次
用户不能关注自己

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["Twitter","postTweet","getNewsFeed","follow","postTweet","getNewsFeed","unfollow","getNewsFeed"]，参数 [[],[1,5],[1],[1,2],[2,6],[1],[1,2],[1]]` | `[null,null,[5],null,null,[6,5],null,[5]]` |

按调用顺序核对状态。第一个操作建立对象，后续操作共享同一个对象的内部数据。

## 03 · 先想一个直接做法

按题意先手算「设计推特」的最小样例。每次从全部来源中找出下一项，处理后重新遍历所有来源。

## 04 · 找到瓶颈

一次处理通常只改变少量候选，重新检查其余来源会浪费时间。

## 05 · 推导算法

<details>
<summary>查看推导 · 堆、哈希计数</summary>

**堆、哈希计数**

1. 向 followeeIds 写入本轮所需的元素，考虑 followeeId
2. 从 followeeIds 移除本轮不再需要的元素，考虑 followeeId
3. 更新 users 的键值映射，考虑 userId
4. users、userId 满足什么条件可立即得出结果？

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | `tweets={}, followees={}` | — |
| `postTweet(1, 5)` | `tweets={1:[(0,5)]}, followees={}` | — |
| `getNewsFeed(1)` | `tweets={1:[(0,5)]}, followees={1:set()}` | `[5]` |
| `follow(1, 2)` | `tweets={1:[(0,5)]}, followees={1:{2}}` | — |
| `postTweet(2, 6)` | `tweets={1:[(0,5)],2:[(-1,6)]}, followees={1:{2}}` | — |
| `getNewsFeed(1)` | `tweets={1:[(0,5)],2:[(-1,6)]}, followees={1:{2}}` | `[6,5]` |
| `unfollow(1, 2)` | `tweets={1:[(0,5)],2:[(-1,6)]}, followees={1:set()}` | — |
| `getNewsFeed(1)` | `tweets={1:[(0,5)],2:[(-1,6)]}, followees={1:set()}` | `[5]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **堆、哈希计数**。

区分已经有资格被选的候选和未来才到达的任务。只保留每条有序输入的首项是否足够？

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 followeeIds 写入本轮所需的元素，考虑 followeeId
2. 从 followeeIds 移除本轮不再需要的元素，考虑 followeeId
3. 更新 users 的键值映射，考虑 userId
4. users、userId 满足什么条件可立即得出结果？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Tweet {
  public int id;
  public int time;
  public Tweet next = null;
  public Tweet(int id, int time) {
    this.id = id;
    this.time = time;
  }
}

class User {
  private int id;
  public Set<Integer> followeeIds = new HashSet<>();
  public Tweet tweetHead = null;

  public User(int id) {
    this.id = id;
    follow(id);
  }

  public void follow(int followeeId) {
    /* TODO 1 · 向 followeeIds 写入本轮所需的元素，考虑 followeeId */;
  }

  public void unfollow(int followeeId) {
    /* TODO 2 · 从 followeeIds 移除本轮不再需要的元素，考虑 followeeId */;
  }

  public void post(int tweetId, int time) {
    final Tweet oldTweetHead = tweetHead;
    tweetHead = new Tweet(tweetId, time);
    tweetHead.next = oldTweetHead;
  }
}

class Twitter {
  public void postTweet(int userId, int tweetId) {
    /* TODO 3 · 更新 users 的键值映射，考虑 userId */;
    users.get(userId).post(tweetId, time++);
  }

  public List<Integer> getNewsFeed(int userId) {
    if (/* TODO 4 · users、userId 满足什么条件可立即得出结果？ */)
      return /* TODO 5 · 按方法返回类型构造结果 */;

    List<Integer> newsFeed = new ArrayList<>();
    Queue<Tweet> maxHeap =
        new PriorityQueue<>(Comparator.comparingInt((Tweet tweet) -> - tweet.time));
    for (final int followeeId : users.get(userId).followeeIds) {
      Tweet tweetHead = users.get(followeeId).tweetHead;
      if (tweetHead != null)
        maxHeap.offer(tweetHead);
    }
    int count = 0;
    while (/* TODO 6 · maxHeap、count 满足什么条件时还有元素可处理？ */) {
      Tweet tweet = maxHeap.poll();
      /* TODO 7 · 向 newsFeed 写入本轮所需的元素，考虑 tweet */;
      if (tweet.next != null)
        maxHeap.offer(tweet.next);
    }
    return newsFeed;
  }

  public void follow(int followerId, int followeeId) {
    if (followerId == followeeId)
      return;
    users.putIfAbsent(followerId, new User(followerId));
    users.putIfAbsent(followeeId, new User(followeeId));
    users.get(followerId).follow(followeeId);
  }

  public void unfollow(int followerId, int followeeId) {
    if (followerId == followeeId)
      return;
    if (/* TODO 8 · users、followerId、followeeId 对应的键或元素是否应已存在？ */)
      users.get(followerId).unfollow(followeeId);
  }

  private int time = 0;
  private Map<Integer, User> users = new HashMap<>();
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 堆、哈希计数</summary>

```java
class Tweet {
  public int id;
  public int time;
  public Tweet next = null;
  public Tweet(int id, int time) {
    this.id = id;
    this.time = time;
  }
}

class User {
  private int id;
  public Set<Integer> followeeIds = new HashSet<>();
  public Tweet tweetHead = null;

  public User(int id) {
    this.id = id;
    follow(id);
  }

  public void follow(int followeeId) {
    followeeIds.add(followeeId);
  }

  public void unfollow(int followeeId) {
    followeeIds.remove(followeeId);
  }

  public void post(int tweetId, int time) {
    final Tweet oldTweetHead = tweetHead;
    tweetHead = new Tweet(tweetId, time);
    tweetHead.next = oldTweetHead;
  }
}

class Twitter {
  public void postTweet(int userId, int tweetId) {
    users.putIfAbsent(userId, new User(userId));
    users.get(userId).post(tweetId, time++);
  }

  public List<Integer> getNewsFeed(int userId) {
    if (!users.containsKey(userId))
      return new ArrayList<>();

    List<Integer> newsFeed = new ArrayList<>();
    Queue<Tweet> maxHeap =
        new PriorityQueue<>(Comparator.comparingInt((Tweet tweet) -> - tweet.time));
    for (final int followeeId : users.get(userId).followeeIds) {
      Tweet tweetHead = users.get(followeeId).tweetHead;
      if (tweetHead != null)
        maxHeap.offer(tweetHead);
    }
    int count = 0;
    while (!maxHeap.isEmpty() && count++ < 10) {
      Tweet tweet = maxHeap.poll();
      newsFeed.add(tweet.id);
      if (tweet.next != null)
        maxHeap.offer(tweet.next);
    }
    return newsFeed;
  }

  public void follow(int followerId, int followeeId) {
    if (followerId == followeeId)
      return;
    users.putIfAbsent(followerId, new User(followerId));
    users.putIfAbsent(followeeId, new User(followeeId));
    users.get(followerId).follow(followeeId);
  }

  public void unfollow(int followerId, int followeeId) {
    if (followerId == followeeId)
      return;
    if (users.containsKey(followerId) && users.containsKey(followeeId))
      users.get(followerId).unfollow(followeeId);
  }

  private int time = 0;
  private Map<Integer, User> users = new HashMap<>();
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0355DesignTwitter`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `Twitter`。各语言的实现编号见第 11 节。

`python3 run.py --id 355 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 355 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 堆、哈希计数 | 时间 O(n + klog k), 其中 n = ／tweets／ and k = min(10, ／tweets／))，空间 O(n) |
| Python 2 | 哈希计数与哈希集合 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **堆、哈希计数** 与 **哈希计数与哈希集合**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>堆、哈希计数 · 补充实现</summary>

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

```python
class TwitterV1:
  def __init__(self):
    self.timer = itertools.count(step=-1)
    self.tweets = collections.defaultdict(deque)
    self.followees = collections.defaultdict(set)

  def postTweet(self, userId: int, tweetId: int) -> None:
    self.tweets[userId].appendleft((next(self.timer), tweetId))
    if len(self.tweets[userId]) > 10:
      self.tweets[userId].pop()

  def getNewsFeed(self, userId: int) -> list[int]:
    tweets = list(
        heapq.merge(
            *
            (self.tweets[followee]
             for followee in self.followees[userId] | {userId})))
    return [tweetId for _, tweetId in tweets[:10]]

  def follow(self, followerId: int, followeeId: int) -> None:
    self.followees[followerId].add(followeeId)

  def unfollow(self, followerId: int, followeeId: int) -> None:
    self.followees[followerId].discard(followeeId)
```

</details>

<details>
<summary>哈希计数与哈希集合</summary>

实现发推、关注与最近十条动态。动态来自自己与关注者，须按时间倒序。每次全库扫描过大。 每用户存推文列表与关注集合，全局时间戳标每条推文。取动态时收集相关用户各自最近十条，再选时间最大的十条。关注/取关改集合即可。

</details>

## 13 · 面试追问

**把条件换成「23 合并 K 个升序链表」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

推广到 K 路，堆或分治控制比较次数

</details>

## 14 · 英文回答

> I would trace `postTweet`, then `getNewsFeed`, then `follow` on one instance of `Twitter`. Which fields have to survive the call? The next operation must see the updated state.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [1424 对角线遍历 II](<LT_1424_堆与TopK_对角线遍历_II.md>) | 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/design-twitter/) · [美国站](https://leetcode.com/problems/design-twitter/) · [中文官方正文](https://leetcode.cn/problems/design-twitter/solutions/she-ji-tui-te-by-leetcode-solution/)

官方正文列出 方法一：哈希表 + 链表。

[C++1 / Java1 / Python1](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/355.%20Design%20Twitter) · [Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0355.Design%20Twitter/README.md)

公司样本命中 Google、Amazon。F 频率 13.62，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>
