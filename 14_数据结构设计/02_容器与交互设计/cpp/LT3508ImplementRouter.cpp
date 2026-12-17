// LeetCode 3508 · 设计路由器 / Implement Router · Medium
// 配套笔记  ../LT_3508_数据结构设计_设计路由器.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1485
// https://leetcode.cn/problems/implement-router/
// 哈希表 + 队列 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3508.Implement%20Router/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 队列 + 二分查找
// 路由器需同时去重、按到达顺序淘汰最旧包，以及按目的地与时间窗口计数。源地址与目的地不超过 $2× 10^5$，时间戳不超过 $10^9$，三元组需要 $18+18+30$ 位，无法装进一个 $64$ 位整数，因此集合直接保存三元组。队列保存当前缓存，长度达到上限时弹出队首。 同一目的地的时间戳单调追加，转发只移动该目的地的左端指针，故 $getCount$ 可在未转发的后缀上二分。三者合用即可满足所有操作的复杂度要求。
// 对于 addPacket 方法，我们计算数据包的哈希值，如果已经存在于 vis 中，则返回 false；否则将其添加到 vis 中，并检查当前队列的大小是否超过内存限制，如果超过则调用 forwardPacket 方法移除最旧的数据包，然后将新数据包添加到队列中，并将时间戳添加到对应目标地址的时间戳列表中，最后返回 true。时间复杂度为 O(1)。 对于 forwardPacket 方法，如果队列为空则返回空数组；否则移除队列头部的数据包，并从 vis 中删除其哈希值，更新对应目标地址的已转发数据包数量，最后返回该数据包。时间复杂度为 O(1)。 对于 getCount 方法，我们获取对应目标地址的时间戳列表和已转发数据包数量，然后使用二分查找找到时间戳在指定范围内的数量，最后返回该数量。时间复杂度为 O(log n)，其中 n 是时间戳列表的长度。 空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3508.Implement%20Router/README.md
namespace method1 {
class Router {
private:
    int lim;
    unordered_set<string> vis;
    deque<array<int, 3>> q;
    unordered_map<int, int> idx;
    unordered_map<int, vector<int>> d;

    string f(int a, int b, int c) {
        return to_string(a) + "#" + to_string(b) + "#" + to_string(c);
    }

public:
    Router(int memoryLimit) {
        lim = memoryLimit;
    }

    bool addPacket(int source, int destination, int timestamp) {
        string x = f(source, destination, timestamp);
        if (vis.count(x)) {
            return false;
        }
        vis.insert(x);
        if ((int) q.size() >= lim) {
            forwardPacket();
        }
        q.push_back({source, destination, timestamp});
        d[destination].push_back(timestamp);
        return true;
    }

    vector<int> forwardPacket() {
        if (q.empty()) {
            return {};
        }
        auto packet = q.front();
        q.pop_front();
        int s = packet[0], d_ = packet[1], t = packet[2];
        vis.erase(f(s, d_, t));
        idx[d_]++;
        return {s, d_, t};
    }

    int getCount(int destination, int startTime, int endTime) {
        auto& ls = d[destination];
        int k = idx[destination];
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        auto i = lower_bound(ls.begin() + k, ls.end(), startTime);
        // 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
        auto j = lower_bound(ls.begin() + k, ls.end(), endTime + 1);
        return j - i;
    }
};

/**
 * Your Router object will be instantiated and called as such:
 * Router* obj = new Router(memoryLimit);
 * bool param_1 = obj->addPacket(source,destination,timestamp);
 * vector<int> param_2 = obj->forwardPacket();
 * int param_3 = obj->getCount(destination,startTime,endTime);
 */
}

// 解法 2 · 广度优先搜索、二分查找、哈希计数
// 时间 Constructor: O(1) addPacket(source: int, destination: int, timestamp: int): O(1) forwardPacket(): O(1) getCount(destination: int, startTime: int, endTime: int): O(log n)，空间 O(／addPacket(source: int, destination: int, timestamp: int)／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3508.%20Implement%20Router
namespace method2 {
struct Packet {
  int source;
  int destination;
  int timestamp;

  bool operator<(const Packet& other) const {
    return source < other.source ||
           (source == other.source && destination < other.destination) ||
           (source == other.source && destination == other.destination &&
            timestamp < other.timestamp);
  }
};

class Router {
 public:
  Router(int memoryLimit) : memoryLimit(memoryLimit) {}

  bool addPacket(int source, int destination, int timestamp) {
    const Packet packet{source, destination, timestamp};
    if (uniquePackets.find(packet) != uniquePackets.end())
      return false;
    if (packetQueue.size() == memoryLimit)
      forwardPacket();
    packetQueue.push(packet);
    uniquePackets.insert(packet);
    destinationTimestamps[destination].push_back(timestamp);
    return true;
  }

  vector<int> forwardPacket() {
    if (packetQueue.empty())
      return {};
    const Packet nextPacket = packetQueue.front();
    packetQueue.pop();
    uniquePackets.erase(nextPacket);
    ++processedPacketIndex[nextPacket.destination];
    return {nextPacket.source, nextPacket.destination, nextPacket.timestamp};
  }

  int getCount(int destination, int startTime, int endTime) {
    if (destinationTimestamps.find(destination) == destinationTimestamps.end())
      return 0;
    const vector<int>& timestamps = destinationTimestamps[destination];
    const int startIndex = processedPacketIndex[destination];
    // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    const auto lowerBound = lower_bound(timestamps.begin() + startIndex,
                                        timestamps.end(), startTime);
    const auto upperBound =
        // 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
        upper_bound(timestamps.begin() + startIndex, timestamps.end(), endTime);
    return upperBound - lowerBound;
  }

 private:
  const int memoryLimit;
  set<Packet> uniquePackets;
  queue<Packet> packetQueue;
  map<int, vector<int>> destinationTimestamps;
  map<int, int> processedPacketIndex;
};
}

using Router = method1::Router;
