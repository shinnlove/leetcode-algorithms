# LT_0355_堆与TopK_设计推特

[Java（1 解）](<LT0355DesignTwitter.java>) · [Python（2 解）](<lt0355_design_twitter.py>) · [C++（1 解）](<LT0355DesignTwitter.cpp>)

全局 **#0668 / 2000** · **36.22 分** · 中等 · 09_堆与TopK / 02_多路归并与调度

中国站 355 · 美国站 355 · Design Twitter · 设计、哈希表、链表、堆（优先队列）

## 题意与边界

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

输入 `[["Twitter","postTweet","getNewsFeed","follow","postTweet","getNewsFeed","unfollow","getNewsFeed"],[[],[1,5],[1],[1,2],[2,6],[1],[1,2],[1]]]` → `[null,null,[5],null,null,[6,5],null,[5]]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 堆、哈希计数 | 时间 O(n + klog k), 其中 n = ／tweets／ and k = min(10, ／tweets／))，空间 O(n) |
| Python 2 | 哈希计数与哈希集合 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 堆、哈希计数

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

### 哈希计数与哈希集合

实现发推、关注与最近十条动态。动态来自自己与关注者，须按时间倒序。每次全库扫描过大。 每用户存推文列表与关注集合，全局时间戳标每条推文。取动态时收集相关用户各自最近十条，再选时间最大的十条。关注/取关改集合即可。

## 手写时容易漏掉

- 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10。

## 三语源码与本地验证

Java 类 `LT0355DesignTwitter`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `Twitter`。每种语言的编号与上表一致。

`python3 run.py --id 355 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [23 合并 K 个升序链表](<LT_0023_堆与TopK_合并_K_个升序链表.md>) | 推广到 K 路，堆或分治控制比较次数 |
| [1424 对角线遍历 II](<LT_1424_堆与TopK_对角线遍历_II.md>) | 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序 |
| [632 最小区间](<LT_0632_堆与TopK_最小区间.md>) | 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/design-twitter/) · [美国站](https://leetcode.com/problems/design-twitter/) · [中文官方正文](https://leetcode.cn/problems/design-twitter/solutions/she-ji-tui-te-by-leetcode-solution/)

官方正文列出 方法一：哈希表 + 链表。

[C++1 / Java1 / Python1](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/355.%20Design%20Twitter) · [Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0355.Design%20Twitter/README.md)

公司样本命中 Google、Amazon。F 频率 13.62，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。
